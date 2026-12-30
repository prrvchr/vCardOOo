/*
╔════════════════════════════════════════════════════════════════════════════════════╗
║                                                                                    ║
║   Copyright (c) 2020-26 https://prrvchr.github.io                                  ║
║                                                                                    ║
║   This Source Code Form is subject to the terms of the Mozilla Public              ║
║   License, v. 2.0. If a copy of the MPL was not distributed with this              ║
║   file, You can obtain one at https://mozilla.org/MPL/2.0/.                        ║
║                                                                                    ║
╚════════════════════════════════════════════════════════════════════════════════════╝
*/
package io.github.prrvchr.carddav.scribe;


import com.github.mangstadt.vinnie.io.VObjectPropertyValues.SemiStructuredValueBuilder;
import com.github.mangstadt.vinnie.io.VObjectPropertyValues.SemiStructuredValueIterator;
import com.github.mangstadt.vinnie.io.VObjectPropertyValues.StructuredValueBuilder;
import com.github.mangstadt.vinnie.io.VObjectPropertyValues.StructuredValueIterator;

import ezvcard.VCardDataType;
import ezvcard.VCardVersion;
import ezvcard.io.ParseContext;
import ezvcard.io.scribe.VCardPropertyScribe;
import ezvcard.io.text.WriteContext;
import ezvcard.parameter.VCardParameters;
import static ezvcard.util.StringUtils.join;
import io.github.prrvchr.carddav.property.StructuredName;


public final class StructuredNameScribe extends VCardPropertyScribe<StructuredName> {

    public StructuredNameScribe() {
        super(StructuredName.class, "N");
    }

    @Override
    protected VCardDataType _defaultDataType(VCardVersion version) {
        return VCardDataType.TEXT;
    }

    @Override
    protected StructuredName _parseText(String value, VCardDataType dataType,
                                        VCardParameters parameters, ParseContext context) {
        StructuredName property = new StructuredName();

        if (context.getVersion() == VCardVersion.V2_1) {
            /*
             * 2.1 does not recognize multi-valued components.
             */
            SemiStructuredValueIterator it = new SemiStructuredValueIterator(value);
            property.setFamily(it.next());
            property.setGiven(it.next());

            String next = it.next();
            if (next != null) {
                property.getAdditionalNames().add(next);
            }

            next = it.next();
            if (next != null) {
                property.getPrefixes().add(next);
            }

            next = it.next();
            if (next != null) {
                property.getSuffixes().add(next);
            }
        } else {
            StructuredValueIterator it = new StructuredValueIterator(value);
            property.setFamily(it.nextValue());
            property.setGiven(it.nextValue());
            property.getAdditionalNames().addAll(it.nextComponent());
            property.getPrefixes().addAll(it.nextComponent());
            property.getSuffixes().addAll(it.nextComponent());
        }

        return property;
    }

    @Override
    protected String _writeText(StructuredName property, WriteContext context) {
        String card;
        /*
         * StructuredValueBuilder cannot be used with 2.1 because it escapes
         * comma characters. For example, if someone's last name is "Foo,bar",
         * the comma character must NOT be escaped when written to a 2.1 vCard.
         * 
         * The reason commas are not escaped in 2.1 is because 2.1 does not
         * allow multi-valued components like 3.0 and 4.0 do (for example,
         * multiple suffixes).
         * 
         * If a StructuredName object has multi-valued components, and it is
         * being written to a 2.1 vCard, then ez-vcard will comma-delimit them
         * to prevent data loss. But this is not part of the 2.1 syntax.
         */
        if (context.getVersion() == VCardVersion.V2_1) {
            SemiStructuredValueBuilder builder = new SemiStructuredValueBuilder();
            builder.append(property.getFamily());
            builder.append(property.getGiven());
            builder.append(join(property.getAdditionalNames(), ","));
            builder.append(join(property.getPrefixes(), ","));
            builder.append(join(property.getSuffixes(), ","));
            card = builder.build(false, context.isIncludeTrailingSemicolons());
        } else {
            StructuredValueBuilder builder = new StructuredValueBuilder();
            builder.append(property.getFamily());
            builder.append(property.getGiven());
            builder.append(property.getAdditionalNames());
            builder.append(property.getPrefixes());
            builder.append(property.getSuffixes());
            card = builder.build(context.isIncludeTrailingSemicolons());
        }
        return card;
    }

}
