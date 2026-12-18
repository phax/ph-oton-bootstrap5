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

/**
 * Utility class to build border classes.
 *
 * @author Philip Helger
 * @deprecated Use {@link BootstrapBorderSpec} instead
 */
@NotThreadSafe
@Deprecated (forRemoval = true, since = "1.1.0")
public class BootstrapBorderBuilder extends BootstrapBorderSpec
{
  public BootstrapBorderBuilder ()
  {}

  @Override
  @NonNull
  public BootstrapBorderBuilder type (@NonNull final EBootstrapBorderType eType)
  {
    super.type (eType);
    return this;
  }

  @Override
  @NonNull
  public BootstrapBorderBuilder color (@Nullable final EBootstrapBorderColorType eColor)
  {
    super.color (eColor);
    return this;
  }

  @Override
  @NonNull
  public BootstrapBorderBuilder radius (@NonNull final EBootstrapBorderRadiusType eRadius)
  {
    super.radius (eRadius);
    return this;
  }
}
