/*
 *
 *    Copyright 1996-2026 Traction Software, Inc.
 *
 *    Licensed under the Apache License, Version 2.0 (the "License");
 *    you may not use this file except in compliance with the License.
 *    You may obtain a copy of the License at
 *
 *        http://www.apache.org/licenses/LICENSE-2.0
 *
 *    Unless required by applicable law or agreed to in writing, software
 *    distributed under the License is distributed on an "AS IS" BASIS,
 *    WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *    See the License for the specific language governing permissions and
 *    limitations under the License.
 *
 */

// PLEASE DO NOT DELETE THIS LINE - make copyright depends on it.

package com.tractionsoftware.commons.io;

import com.google.common.collect.ForwardingObject;
import jakarta.annotation.Nonnull;
import org.jspecify.annotations.Nullable;

import java.net.URI;

/**
 * A base {@link FileMetadata} implementation for implementing the decorator pattern. The {@link #delegate()} method
 * returns the FileMetadata being decorated.
 *
 * @author Dave Shepperton
 */
public abstract class ForwardingFileMetadata extends ForwardingObject implements FileMetadata {

    @Nonnull
    @Override
    protected abstract FileMetadata delegate();

    @Nullable
    @Override
    public String getFilename() {
        return delegate().getFilename();
    }

    @Nullable
    @Override
    public URI getURI() {
        return delegate().getURI();
    }

    @Nullable
    @Override
    public String getDescription() {
        return delegate().getDescription();
    }

    @Nullable
    @Override
    public String getContentType() {
        return delegate().getContentType();
    }

    @Override
    public int getNumber() {
        return delegate().getNumber();
    }

    @Override
    public boolean isReferenceToPersistedFile() {
        return delegate().isReferenceToPersistedFile();
    }

    @Nullable
    @Override
    public String getContentId() {
        return delegate().getContentId();
    }

    @Nullable
    @Override
    public String getContentLocation() {
        return delegate().getContentLocation();
    }

    @Nullable
    @Override
    public String getContentBase() {
        return delegate().getContentBase();
    }

    @Nullable
    @Override
    public FileResourceType getResourceType() {
        return delegate().getResourceType();
    }

    @Nonnull
    @Override
    public FileMetadata toReadOnly() {
        return delegate().toReadOnly();
    }

    @Override
    public boolean hasError() {
        return delegate().hasError();
    }

    @Nullable
    @Override
    public String getErrorMessage() {
        return delegate().getErrorMessage();
    }

}
