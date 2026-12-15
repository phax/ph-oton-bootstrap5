/*
 * Copyright (C) 2025-2026 Philip Helger (www.helger.com)
 * philip[at]helger[dot]com
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *         http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.helger.photon.bootstrap5.demo.app.ui;

import com.helger.annotation.concurrent.Immutable;
import com.helger.photon.bootstrap5.pages.BootstrapPagesHelp;
import com.helger.photon.bootstrap5.pages.BootstrapWebPageHelpRenderer;
import com.helger.photon.security.login.LoggedInUserManager;
import com.helger.photon.security.mgr.PhotonSecurityManager;
import com.helger.photon.security.usersettings.UserSettingsHelper;
import com.helger.photon.uicore.page.help.WebPageHelpSettings;

/**
 * Configures the page help of the demo application. The help box is always shown on pages with
 * help; the "extended help" decides whether it is initially expanded or collapsed.
 *
 * @author Philip Helger
 */
@Immutable
public final class AppHelpUI
{
  /** The key of the per-user setting for the extended help */
  public static final String USER_SETTING_EXTENDED_HELP = "demo.ui.extendedhelp.enabled";
  /** By default the help is collapsed */
  public static final boolean DEFAULT_EXTENDED_HELP_ENABLED = false;

  private AppHelpUI ()
  {}

  /**
   * @return <code>true</code> if the help texts should be shown expanded for the current user.
   */
  public static boolean isExtendedHelpEnabled ()
  {
    return UserSettingsHelper.getEffectiveValueAsBoolean (USER_SETTING_EXTENDED_HELP,
                                                          LoggedInUserManager.getInstance (),
                                                          DEFAULT_EXTENDED_HELP_ENABLED);
  }

  /**
   * Enable or disable the extended help for the logged in user. If no user is logged in, nothing
   * happens.
   *
   * @param bExtendedHelpEnabled
   *        <code>true</code> to show the help texts expanded, <code>false</code> to show them
   *        collapsed.
   */
  public static void setExtendedHelpEnabled (final boolean bExtendedHelpEnabled)
  {
    final String sUserID = LoggedInUserManager.getInstance ().getCurrentUserID ();
    if (sUserID != null)
      PhotonSecurityManager.getUserSettingsMgr ()
                           .setUserSetting (sUserID, USER_SETTING_EXTENDED_HELP, Boolean.toString (bExtendedHelpEnabled));
  }

  /**
   * Register the help provider and the help renderer.
   */
  public static void init ()
  {
    WebPageHelpSettings.setHelpProvider (BootstrapPagesHelp.getHelpProvider ());
    WebPageHelpSettings.setHelpRenderer (new BootstrapWebPageHelpRenderer ().setExpandedPredicate (x -> isExtendedHelpEnabled ()));
  }
}
