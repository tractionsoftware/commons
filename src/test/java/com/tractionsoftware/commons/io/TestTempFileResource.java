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

import jakarta.annotation.Nonnull;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Date;

public final class TestTempFileResource extends AbstractTempFileResource {

    public static final TestTempFileResource createInstance(String fileName, long sizeLimit, boolean exists) {
        return new TestTempFileResource(SimpleMutableFileMetadata.createFromFileName(fileName), sizeLimit, exists);
    }

    private final boolean exists;

    private TestTempFileResource(MutableFileMetadata metadata, long sizeLimit, boolean exists) {
        super(metadata, sizeLimit);
        this.exists = exists;
    }

    @Override
    protected final InputStream createRawInputStream() throws IOException {
        throw new IOException("Nope");
    }

    @Override
    protected final OutputStream createRawOutputStream() throws IOException {
        throw new IOException("Nope");
    }

    @Override
    protected final void doSave() {
    }

    @Override
    protected final void doDelete() {
    }

    @Override
    protected final void doDeleteOnExit() {
    }

    @Override
    protected final void onRealOutputStreamClosed() {
    }

    @Override
    public final boolean exists() {
        return exists;
    }

    @Override
    public final boolean isValid() {
        return true;
    }

    @Override
    public final long getByteSize() {
        return 0;
    }

    @Nonnull
    @Override
    public final Date getLastModified() {
        return new Date();
    }

}
