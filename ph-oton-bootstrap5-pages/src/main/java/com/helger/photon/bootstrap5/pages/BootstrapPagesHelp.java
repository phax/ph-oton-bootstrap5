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
package com.helger.photon.bootstrap5.pages;

import org.jspecify.annotations.NonNull;

import com.helger.annotation.concurrent.Immutable;
import com.helger.photon.uicore.page.help.IWebPageHelpProvider;
import com.helger.photon.uicore.page.help.MarkdownClassPathWebPageHelpProvider;
import com.helger.photon.uicore.page.help.WebPageHelpProviderList;
import com.helger.photon.uicore.page.help.WebPageHelpSettings;

/**
 * Holder for the help texts of the admin pages created by {@link BootstrapPagesMenuConfigurator}.
 * The help texts are Markdown files in the class path at
 * <code>{@value #HELP_BASE_PATH}{language}/{helpID}.md</code>, where the help ID is the value of
 * the respective <code>MENU_ADMIN_*</code> constant. English and German texts are provided; other
 * languages fall back to English.<br>
 * To use them together with application specific help texts, register a combined provider with the
 * application provider first, so that the application can override single pages:
 *
 * <pre>
 * WebPageHelpSettings.setHelpProvider (new WebPageHelpProviderList (aAppHelpProvider,
 *                                                                   BootstrapPagesHelp.getHelpProvider ()));
 * </pre>
 *
 * @author Philip Helger
 * @see WebPageHelpSettings
 * @see WebPageHelpProviderList
 * @since 1.0.6
 */
@Immutable
public final class BootstrapPagesHelp
{
  /** The class path base path of the help texts */
  public static final String HELP_BASE_PATH = "photon/bootstrap5/help/";

  private static final IWebPageHelpProvider HELP_PROVIDER = new MarkdownClassPathWebPageHelpProvider (HELP_BASE_PATH,
                                                                                                      BootstrapPagesHelp.class.getClassLoader (),
                                                                                                      MarkdownClassPathWebPageHelpProvider.DEFAULT_FALLBACK_LANGUAGE);

  private BootstrapPagesHelp ()
  {}

  /**
   * @return The help provider for the admin pages of this library. Never <code>null</code>.
   */
  @NonNull
  public static IWebPageHelpProvider getHelpProvider ()
  {
    return HELP_PROVIDER;
  }
}
