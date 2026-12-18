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
package com.helger.photon.bootstrap5.uictrls.datetimepicker;

import java.util.Iterator;

import org.jspecify.annotations.NonNull;

import com.helger.annotation.concurrent.Immutable;
import com.helger.annotation.style.ReturnsMutableCopy;
import com.helger.collection.commons.CommonsArrayList;
import com.helger.collection.commons.ICommonsList;
import com.helger.html.hc.IHCNode;
import com.helger.html.hc.html.script.HCScriptInline;
import com.helger.html.hc.special.IHCSpecialNodeListModifier;
import com.helger.html.js.CollectingJSCodeProvider;
import com.helger.html.jscode.JSAnonymousFunction;
import com.helger.html.jscode.JSArray;
import com.helger.html.jscode.JSAssocArray;
import com.helger.html.jscode.JSParam;
import com.helger.html.jscode.html.JSHtml;

@Immutable
public final class Bootstrap5DateTimePickerSpecialNodeListModifier implements IHCSpecialNodeListModifier
{
  @NonNull
  @ReturnsMutableCopy
  public ICommonsList <? extends IHCNode> modifySpecialNodes (@NonNull final ICommonsList <? extends IHCNode> aNodes)
  {
    // Find all DateTimePickerJS objects
    final ICommonsList <IHCNode> ret = new CommonsArrayList <> ();
    final ICommonsList <Bootstrap5DateTimePickerJS> aDTPs = new CommonsArrayList <> ();
    int nFirstIndex = -1;
    int nIndex = 0;
    for (final IHCNode aNode : aNodes)
    {
      if (aNode instanceof final Bootstrap5DateTimePickerJS aJS)
      {
        aDTPs.add (aJS);
        if (nFirstIndex < 0)
          nFirstIndex = nIndex;
      }
      else
        ret.add (aNode);
      nIndex++;
    }

    if (aDTPs.size () <= 1)
    {
      // Nothing to merge
      return aNodes;
    }

    final String sScriptNonce = aDTPs.getFirstOrNull ().getNonce ();
    final CollectingJSCodeProvider aMergedJS = new CollectingJSCodeProvider ();
    final ICommonsList <Bootstrap5DateTimePickerJS> aRest = aDTPs.getClone ();
    while (aRest.isNotEmpty ())
    {
      final Bootstrap5DateTimePickerJS aCurrent = aRest.removeFirstOrNull ();
      final JSAssocArray aCurrentJSOptions = aCurrent.getDateTimePicker ().getJSOptions ();

      // Find all other date time pickers with the same options
      final ICommonsList <Bootstrap5DateTimePickerJS> aSameOptions = new CommonsArrayList <> ();
      final Iterator <Bootstrap5DateTimePickerJS> itRest = aRest.iterator ();
      while (itRest.hasNext ())
      {
        final Bootstrap5DateTimePickerJS aCurrentRest = itRest.next ();
        if (aCurrentRest.getDateTimePicker ().getJSOptions ().equals (aCurrentJSOptions))
        {
          aSameOptions.add (aCurrentRest);
          itRest.remove ();
        }
      }

      if (aSameOptions.isEmpty ())
      {
        // No other object has the same options
        aMergedJS.append (aCurrent.getJSCodeProvider ());
      }
      else
      {
        // We have multiple objects with the same options.
        // Tempus Dominus needs one instance per element, so loop over all IDs
        final JSArray aIDs = new JSArray ();
        aIDs.add (aCurrent.getDateTimePicker ().getID ());
        for (final Bootstrap5DateTimePickerJS aSameOption : aSameOptions)
          aIDs.add (aSameOption.getDateTimePicker ().getID ());

        final JSAnonymousFunction aFn = new JSAnonymousFunction ();
        final JSParam aParam = aFn.param ("sID");
        aFn.body ().add (BootstrapDateTimePicker.invoke (JSHtml.documentGetElementById (aParam), aCurrentJSOptions));
        aMergedJS.append (aIDs.invoke ("forEach").arg (aFn));
      }
    }

    // Add at the first index, where it was in the source list
    ret.add (nFirstIndex, new HCScriptInline (aMergedJS).setNonce (sScriptNonce));
    return ret;
  }
}
