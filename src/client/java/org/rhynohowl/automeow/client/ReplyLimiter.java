package org.rhynohowl.automeow.client;

import java.util.ArrayDeque;
import java.util.EnumMap;
import java.util.Map;

public final class ReplyLimiter {
    private static final long PUBLIC_GAP_MS = 30_000L;
    private static final int PUBLIC_MAX_IN_WINDOW = 4;
    private static final long PUBLIC_WINDOW_MS = 300_000L;
    private static final long GUILD_GAP_MS = 10_000L;

    private static final Map<HpChannel, ArrayDeque<Long>> SENT = new EnumMap<>(HpChannel.class);

    private static long minGap(HpChannel ch) {
        return switch (ch) {
            case ALL -> PUBLIC_GAP_MS;
            case GUILD, COOP, OFFICER, PM -> GUILD_GAP_MS;
            default -> 0L;
        };
    }

    public static synchronized long waitLeft(HpChannel ch, long now) {
        ArrayDeque<Long> sent = SENT.get(ch);
        if (sent == null || sent.isEmpty()) return 0L;
        while (!sent.isEmpty() && now - sent.peekFirst() > PUBLIC_WINDOW_MS) sent.removeFirst();
        if (sent.isEmpty()) return 0L;

        long wait = sent.peekLast() + minGap(ch) - now;
        if (ch == HpChannel.ALL && sent.size() >= PUBLIC_MAX_IN_WINDOW) {
            wait = Math.max(wait, sent.peekFirst() + PUBLIC_WINDOW_MS - now);
        }
        return Math.max(wait, 0L);
    }

    public static synchronized void recordReply(HpChannel ch, long now) {
        SENT.computeIfAbsent(ch, _ -> new ArrayDeque<>()).addLast(now);
    }
}