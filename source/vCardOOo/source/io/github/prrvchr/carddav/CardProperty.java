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
package io.github.prrvchr.carddav;

import org.json.JSONObject;


public final class CardProperty {

    private final String mName;
    private final String mGetter;
    private final boolean mIsGroup;
    private final boolean mIsTyped;
    private final JSONObject mMethods;

    public CardProperty(String name,
                        String getter,
                        boolean isgroup,
                        boolean istyped,
                        JSONObject methods) {
        mName = name;
        mGetter = getter;
        mIsGroup = isgroup;
        mIsTyped = istyped;
        mMethods = methods;
    }

    public String getName() {
        return mName;
    }

    public String getGetter() {
        return mGetter;
    }

    public Boolean isGroup() {
        return mIsGroup;
    }

    public Boolean isTyped() {
        return mIsTyped;
    }

    public String[] getMethods() {
        return (String[]) mMethods.keySet().toArray();
    }

    public String getLabel(String name) {
        String label = null;
        if (mMethods.has(name)) {
            label = mMethods.getString(name);
        }
        return label;
    }

}
