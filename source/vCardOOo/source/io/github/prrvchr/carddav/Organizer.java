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

import java.util.HashMap;
import java.util.Map;

import org.json.JSONObject;

import com.sun.star.sdbc.SQLException;


public final class Organizer {

    private Map<String, CardProperty> mProperties = new HashMap<>();
    private Map<Integer, JSONObject> mGroups = new HashMap<>();

    public Organizer(DataBase database)
        throws SQLException {
        mProperties = database.getCardProperties();
        mGroups = database.getCardGroup();
    }

    public boolean supportProperty(String name) {
        return mProperties.containsKey(name);
    }

    public boolean supportField(String name) {
        return true;
    }

    public CardProperty getProperty(String name) {
        return mProperties.get(name);
    }

    public boolean isGroupProperty(String name) {
        return mProperties.containsKey(name) & mProperties.get(name).isGroup();
    }

    public boolean isTypedProperty(String name) {
        return mProperties.containsKey(name) & mProperties.get(name).isTyped();
    }

    public boolean hasGroup(Integer user, String name) {
        boolean has = false;
        if (mGroups.containsKey(user)) {
            has = mGroups.get(user).has(name);
        }
        return has;
    }

    public Integer getGroupId(Integer user, String name) {
        Integer groupid = -1;
        if (mGroups.containsKey(user) & mGroups.get(user).has(name)) {
            groupid = mGroups.get(user).getInt(name);
        }
        return groupid;
    }

}
