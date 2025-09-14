/*
 * Copyright (C) 2025 Guybrush aka Gabriele Labita
 * This program is free software: you can redistribute it and/or
 * modify it under the terms of the GNU General Public License as
 * published by the Free Software Foundation, either version 3 of the
 * License, or (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program. If not, see <http://www.gnu.org/licenses/>.
 */

package com.example.openhisense.core.remotes;

import androidx.databinding.BaseObservable;
import androidx.databinding.Bindable;
import androidx.databinding.library.baseAdapters.BR;

public class RemoteModel extends BaseObservable {
    private final int _id;
    private String _name = "";

    public RemoteModel(int id) {
        this._id = id;
    }

    @Bindable
    public String getName() {
        return _name;
    }

    public void setName(String name) {
        _name = name;
        notifyPropertyChanged(BR.name);
    }

    @Bindable
    public int getId() {
        return _id;
    }
}
