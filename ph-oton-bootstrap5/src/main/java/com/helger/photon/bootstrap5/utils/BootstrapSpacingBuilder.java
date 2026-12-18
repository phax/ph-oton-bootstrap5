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

import com.helger.annotation.concurrent.NotThreadSafe;
import com.helger.annotation.style.ReturnsMutableCopy;
import com.helger.photon.bootstrap5.grid.EBootstrapBreakpoint;

/**
 * Utility class to build a generic spacing.
 *
 * @author Philip Helger
 * @deprecated Use {@link BootstrapSpacingSpec} instead
 */
@NotThreadSafe
@Deprecated (forRemoval = true, since = "1.1.0")
public class BootstrapSpacingBuilder extends BootstrapSpacingSpec
{
  public BootstrapSpacingBuilder ()
  {}

  @Override
  @NonNull
  public BootstrapSpacingBuilder property (@NonNull final EBootstrapSpacingPropertyType eProperty)
  {
    super.property (eProperty);
    return this;
  }

  @Override
  @NonNull
  public BootstrapSpacingBuilder side (@NonNull final EBootstrapSpacingSideType eSide)
  {
    super.side (eSide);
    return this;
  }

  @Override
  @NonNull
  public BootstrapSpacingBuilder grid (@NonNull final EBootstrapBreakpoint eGrid)
  {
    super.grid (eGrid);
    return this;
  }

  @Override
  @NonNull
  public BootstrapSpacingBuilder size (final int nSize)
  {
    super.size (nSize);
    return this;
  }

  @Override
  @NonNull
  public BootstrapSpacingBuilder sizeAuto ()
  {
    super.sizeAuto ();
    return this;
  }

  /**
   * @return A new spacing builder for margins.
   * @deprecated Use {@link BootstrapSpacingSpec#createMargin()} instead
   */
  @NonNull
  @ReturnsMutableCopy
  @Deprecated (forRemoval = true, since = "1.1.0")
  public static BootstrapSpacingBuilder createMarginBuilder ()
  {
    return new BootstrapSpacingBuilder ().property (EBootstrapSpacingPropertyType.MARGIN);
  }

  /**
   * @return A new spacing builder for paddings.
   * @deprecated Use {@link BootstrapSpacingSpec#createPadding()} instead
   */
  @NonNull
  @ReturnsMutableCopy
  @Deprecated (forRemoval = true, since = "1.1.0")
  public static BootstrapSpacingBuilder createPaddingBuilder ()
  {
    return new BootstrapSpacingBuilder ().property (EBootstrapSpacingPropertyType.PADDING);
  }
}
