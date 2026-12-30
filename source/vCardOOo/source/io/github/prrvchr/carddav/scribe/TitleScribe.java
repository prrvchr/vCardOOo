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

import ezvcard.io.scribe.StringPropertyScribe;
import io.github.prrvchr.carddav.property.Title;


public final class TitleScribe extends StringPropertyScribe<Title> {

    public TitleScribe() {
        super(Title.class, "TITLE");
    }

    @Override
    protected Title _parseValue(String value) {
        return new Title(value);
    }

}
