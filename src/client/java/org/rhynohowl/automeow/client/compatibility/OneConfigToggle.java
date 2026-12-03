package org.rhynohowl.automeow.client.compatibility;

import org.polyfrost.oneconfig.api.toggle.v1.ModToggle;
import org.rhynohowl.automeow.client.ModState;

public class OneConfigToggle implements ModToggle {
  @Override
  public boolean isEnabled() {
    return ModState.ENABLED.get();
  }

  @Override
  public void setEnabled(boolean enabled) {
    ModState.ENABLED.set(enabled);
  }
}
