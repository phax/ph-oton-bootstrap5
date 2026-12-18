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
package com.helger.photon.bootstrap5.utils;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import com.helger.annotation.concurrent.NotThreadSafe;
import com.helger.base.enforce.ValueEnforcer;
import com.helger.html.hc.IHCConversionSettingsToNode;
import com.helger.html.hc.IHCHasChildrenMutable;
import com.helger.html.hc.IHCNode;
import com.helger.photon.bootstrap5.CBootstrapCSS;
import com.helger.photon.bootstrap5.base.AbstractBootstrapDiv;

/**
 * Bootstrap responsive embed. See https://getbootstrap.com/docs/4.1/utilities/embed/
 *
 * @author Philip Helger
 */
@NotThreadSafe
public class BootstrapEmbed extends AbstractBootstrapDiv <BootstrapEmbed>
{
  private EBootstrapRatio m_eRatio;

  public BootstrapEmbed (@NonNull final EBootstrapRatio eAspectRatio)
  {
    setRatio (eAspectRatio);
  }

  @Nullable
  public EBootstrapRatio getRatio ()
  {
    return m_eRatio;
  }

  @NonNull
  public final BootstrapEmbed setRatio (@NonNull final EBootstrapRatio eRatio)
  {
    ValueEnforcer.notNull (eRatio, "Ratio");
    m_eRatio = eRatio;
    return this;
  }

  @Override
  protected void onFinalizeNodeState (@NonNull final IHCConversionSettingsToNode aConversionSettings,
                                      @NonNull final IHCHasChildrenMutable <?, ? super IHCNode> aTargetNode)
  {
    super.onFinalizeNodeState (aConversionSettings, aTargetNode);
    addClasses (CBootstrapCSS.RATIO, m_eRatio);
  }
}
