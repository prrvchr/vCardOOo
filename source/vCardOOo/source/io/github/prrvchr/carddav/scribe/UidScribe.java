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

import ezvcard.io.scribe.UriPropertyScribe;
import io.github.prrvchr.carddav.property.Uid;


public final class UidScribe extends UriPropertyScribe<Uid> {

    public UidScribe() {
        super(Uid.class, "UID");
    }

    @Override
    protected Uid _parseValue(String value) {
        return new Uid(value);
    }

}
