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
package com.helger.photon.bootstrap5.uictrls.select2;

import org.jspecify.annotations.NonNull;

import com.helger.annotation.concurrent.NotThreadSafe;
import com.helger.html.hc.IHCConversionSettingsToNode;
import com.helger.html.jscode.JSAssocArray;
import com.helger.html.request.IHCRequestField;
import com.helger.html.request.IHCRequestFieldMultiValue;
import com.helger.photon.app.html.PhotonCSS;
import com.helger.photon.uictrls.EUICtrlsCSSPathProvider;
import com.helger.photon.uictrls.select2.HCSelect2;

/**
 * Bootstrap 5 version of Select2. Uses the Select2 Bootstrap 5 theme.
 *
 * @author Philip Helger
 */
@NotThreadSafe
public class BootstrapSelect2 extends HCSelect2
{
  public BootstrapSelect2 (@NonNull final IHCRequestField aRF)
  {
    super (aRF);
  }

  public BootstrapSelect2 (@NonNull final IHCRequestFieldMultiValue aRF)
  {
    super (aRF);
  }

  @Override
  protected JSAssocArray getSelect2InvocationOptions ()
  {
    JSAssocArray ret = super.getSelect2InvocationOptions ();
    if (ret == null)
      ret = new JSAssocArray ();
    // Select2 Bootstrap 5 theme name
    ret.add ("theme", "bootstrap-5");
    return ret;
  }

  @Override
  protected void onRegisterExternalResources (final IHCConversionSettingsToNode aConversionSettings,
                                              final boolean bForcedRegistration)
  {
    super.onRegisterExternalResources (aConversionSettings, bForcedRegistration);
    // Register Bootstrap 5 theme CSS for Select2
    PhotonCSS.registerCSSIncludeForThisRequest (EUICtrlsCSSPathProvider.SELECT2_BOOTSTRAP5);
    // Core Select2 CSS
    PhotonCSS.registerCSSIncludeForThisRequest (EUICtrlsCSSPathProvider.SELECT2);
  }
}
