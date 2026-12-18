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
package com.helger.photon.bootstrap5.uictrls.config;

import org.jspecify.annotations.Nullable;

import com.helger.annotation.concurrent.Immutable;
import com.helger.annotation.style.IsSPIImplementation;
import com.helger.base.thirdparty.ELicense;
import com.helger.base.thirdparty.IThirdPartyModule;
import com.helger.base.thirdparty.IThirdPartyModuleProviderSPI;
import com.helger.base.thirdparty.ThirdPartyModule;
import com.helger.base.version.Version;

/**
 * Implement this SPI interface if your JAR file contains external third party modules.
 *
 * @author Philip Helger
 */
@Immutable
@IsSPIImplementation
public final class ThirdPartyModuleProvider_ph_oton_bootstrap5_uictrls implements IThirdPartyModuleProviderSPI
{
  public static final IThirdPartyModule TEMPUS_DOMINUS = ThirdPartyModule.builder ()
                                                                         .displayName ("Tempus Dominus")
                                                                         .copyrightOwner ("Eonasdan")
                                                                         .license (ELicense.MIT)
                                                                         .version (new Version (6, 10, 4))
                                                                         .webSiteUrl ("https://getdatepicker.com/")
                                                                         .build ();

  public static final IThirdPartyModule POPPER = ThirdPartyModule.builder ()
                                                                 .displayName ("Popper")
                                                                 .copyrightOwner ("Federico Zivolo")
                                                                 .license (ELicense.MIT)
                                                                 .version (new Version (2, 11, 8))
                                                                 .webSiteUrl ("https://popper.js.org/")
                                                                 .build ();

  public static final IThirdPartyModule QUERCUS_JS = ThirdPartyModule.builder ()
                                                                     .displayName ("Quercus.js")
                                                                     .copyrightOwner ("Diware")
                                                                     .license (ELicense.MIT)
                                                                     .version (new Version (0, 3, 1))
                                                                     .webSiteUrl ("https://github.com/diware/quercus")
                                                                     .build ();

  @Nullable
  public IThirdPartyModule [] getAllThirdPartyModules ()
  {
    return new IThirdPartyModule [] { TEMPUS_DOMINUS, POPPER, QUERCUS_JS };
  }
}
