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

package com.openhisense.tests.core;

import static org.junit.Assert.assertEquals;

import androidx.databinding.Observable;

import com.openhisense.core.remote.RemoteModel;

import org.junit.Test;

public class RemoteModelUnitTest {
    @Test
    public void construction() {
        var model = new RemoteModel(1);
        assertEquals(1, model.getId());
        assertEquals("", model.getName());
    }

    @Test
    public void setRemoteName() {
        var model = new RemoteModel(1);
        model.setName("name");
        assertEquals("name", model.getName());
    }

    @Test
    public void setRemoteNameNotification() {
        var model = new RemoteModel(1);
        var callback = new Observable.OnPropertyChangedCallback() {
            public String nameReceived = "";

            @Override
            public void onPropertyChanged(Observable sender, int propertyId) {
                nameReceived = ((RemoteModel) sender).getName();
            }
        };
        model.addOnPropertyChangedCallback(callback);
        model.setName("name");
        assertEquals("name", callback.nameReceived);
        model.removeOnPropertyChangedCallback(callback);
    }

}
