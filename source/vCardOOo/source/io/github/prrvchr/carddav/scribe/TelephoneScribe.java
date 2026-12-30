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


import com.github.mangstadt.vinnie.io.VObjectPropertyValues;

import ezvcard.VCardDataType;
import ezvcard.VCardVersion;
import ezvcard.io.ParseContext;
import ezvcard.io.scribe.VCardPropertyScribe;
import ezvcard.io.text.WriteContext;
import ezvcard.parameter.VCardParameters;
import ezvcard.util.TelUri;
import io.github.prrvchr.carddav.property.Telephone;


public final class TelephoneScribe extends VCardPropertyScribe<Telephone> {
    public TelephoneScribe() {
        super(Telephone.class, "TEL");
    }

    @Override
    protected VCardDataType _defaultDataType(VCardVersion version) {
        return VCardDataType.TEXT;
    }

    @Override
    protected Telephone _parseText(String value, VCardDataType dataType,
                                   VCardParameters parameters, ParseContext context) {
        value = VObjectPropertyValues.unescape(value);
        return parse(value, dataType, context);
    }

    private Telephone parse(String value, VCardDataType dataType, ParseContext context) {
        Telephone tel;
        try {
            tel = new Telephone(TelUri.parse(value));
        } catch (IllegalArgumentException e) {
            if (dataType == VCardDataType.URI) {
                final int WARN = 18;
                context.addWarning(WARN);
            }
            tel = new Telephone(value);
        }
        return tel;
    }

    @Override
    protected String _writeText(Telephone property, WriteContext context) {
        String card = "";
        String text = property.getText();
        if (text != null) {
            card = escape(text, context);
        } else {
            TelUri uri = property.getUri();
            if (uri != null) {
                if (context.getVersion() == VCardVersion.V4_0) {
                    card = uri.toString();
                } else {
                    card = getCardNumber(uri, context);
                }
            }
        }
        return card;
    }

    private String getCardNumber(TelUri uri, WriteContext context) {
        String ext = uri.getExtension();
        String value;
        if (ext == null) {
            value = uri.getNumber();
        } else {
            value = uri.getNumber() + " x" + ext;
        }
        return escape(value, context);
    }

}
