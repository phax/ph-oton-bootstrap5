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
package com.helger.photon.bootstrap5.card;

import org.jspecify.annotations.NonNull;

import com.helger.annotation.concurrent.NotThreadSafe;
import com.helger.annotation.style.ReturnsMutableCopy;
import com.helger.html.hc.IHCConversionSettingsToNode;
import com.helger.html.hc.IHCHasChildrenMutable;
import com.helger.html.hc.IHCNode;
import com.helger.photon.bootstrap5.CBootstrapCSS;
import com.helger.photon.bootstrap5.base.AbstractBootstrapDiv;

/**
 * Bootstrap 5 card (replaces B3 panel, well and thumbnail).
 *
 * @author Philip Helger
 */
@NotThreadSafe
public class BootstrapCard extends AbstractBootstrapDiv <BootstrapCard>
{
  public BootstrapCard ()
  {}

  @NonNull
  @ReturnsMutableCopy
  public final BootstrapCardHeader createAndAddHeader ()
  {
    return addAndReturnChild (new BootstrapCardHeader ());
  }

  @NonNull
  @ReturnsMutableCopy
  public final BootstrapCardBody createAndAddBody ()
  {
    return addAndReturnChild (new BootstrapCardBody ());
  }

  @NonNull
  @ReturnsMutableCopy
  public final BootstrapCardFooter createAndAddFooter ()
  {
    return addAndReturnChild (new BootstrapCardFooter ());
  }

  @Override
  protected void onFinalizeNodeState (@NonNull final IHCConversionSettingsToNode aConversionSettings,
                                      @NonNull final IHCHasChildrenMutable <?, ? super IHCNode> aTargetNode)
  {
    super.onFinalizeNodeState (aConversionSettings, aTargetNode);
    addClass (CBootstrapCSS.CARD);
  }
}
