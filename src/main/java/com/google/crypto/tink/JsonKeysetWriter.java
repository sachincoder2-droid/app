package com.google.crypto.tink;

import com.google.crypto.tink.proto.EncryptedKeyset;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.Keyset;
import com.google.crypto.tink.proto.KeysetInfo;
import com.google.crypto.tink.subtle.Base64;
import defpackage.C8664wE0;
import defpackage.EE0;
import defpackage.FE0;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.nio.file.Path;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class JsonKeysetWriter implements KeysetWriter {
    private static final Charset UTF_8 = Charset.forName("UTF-8");
    private final OutputStream outputStream;

    private JsonKeysetWriter(OutputStream outputStream) {
        this.outputStream = outputStream;
    }

    private EE0 toJson(Keyset keyset) {
        EE0 ee0 = new EE0();
        ee0.n("primaryKeyId", Long.valueOf(toUnsignedLong(keyset.getPrimaryKeyId())));
        C8664wE0 c8664wE0 = new C8664wE0();
        Iterator<Keyset.Key> it = keyset.getKeyList().iterator();
        while (it.hasNext()) {
            c8664wE0.m(toJson(it.next()));
        }
        ee0.m("key", c8664wE0);
        return ee0;
    }

    private long toUnsignedLong(int i) {
        return ((long) i) & 4294967295L;
    }

    @Deprecated
    public static KeysetWriter withFile(File file) {
        return withOutputStream(new FileOutputStream(file));
    }

    public static KeysetWriter withOutputStream(OutputStream outputStream) {
        return new JsonKeysetWriter(outputStream);
    }

    @Deprecated
    public static KeysetWriter withPath(String str) {
        return withOutputStream(new FileOutputStream(new File(str)));
    }

    @Override // com.google.crypto.tink.KeysetWriter
    public void write(Keyset keyset) throws IOException {
        try {
            try {
                OutputStream outputStream = this.outputStream;
                String string = toJson(keyset).toString();
                Charset charset = UTF_8;
                outputStream.write(string.getBytes(charset));
                this.outputStream.write(System.lineSeparator().getBytes(charset));
                this.outputStream.close();
            } catch (FE0 e) {
                throw new IOException(e);
            }
        } catch (Throwable th) {
            this.outputStream.close();
            throw th;
        }
    }

    @Deprecated
    public static KeysetWriter withPath(Path path) {
        return withOutputStream(new FileOutputStream(path.toFile()));
    }

    private EE0 toJson(Keyset.Key key) {
        EE0 ee0 = new EE0();
        ee0.m("keyData", toJson(key.getKeyData()));
        ee0.o("status", key.getStatus().name());
        ee0.n("keyId", Long.valueOf(toUnsignedLong(key.getKeyId())));
        ee0.o("outputPrefixType", key.getOutputPrefixType().name());
        return ee0;
    }

    @Override // com.google.crypto.tink.KeysetWriter
    public void write(EncryptedKeyset encryptedKeyset) throws IOException {
        OutputStream outputStream = this.outputStream;
        String string = toJson(encryptedKeyset).toString();
        Charset charset = UTF_8;
        outputStream.write(string.getBytes(charset));
        this.outputStream.write(System.lineSeparator().getBytes(charset));
        this.outputStream.close();
    }

    private EE0 toJson(KeyData keyData) {
        EE0 ee0 = new EE0();
        ee0.o("typeUrl", keyData.getTypeUrl());
        ee0.o("value", Base64.encode(keyData.getValue().toByteArray()));
        ee0.o("keyMaterialType", keyData.getKeyMaterialType().name());
        return ee0;
    }

    private EE0 toJson(EncryptedKeyset encryptedKeyset) {
        EE0 ee0 = new EE0();
        ee0.o("encryptedKeyset", Base64.encode(encryptedKeyset.getEncryptedKeyset().toByteArray()));
        ee0.m("keysetInfo", toJson(encryptedKeyset.getKeysetInfo()));
        return ee0;
    }

    private EE0 toJson(KeysetInfo keysetInfo) {
        EE0 ee0 = new EE0();
        ee0.n("primaryKeyId", Long.valueOf(toUnsignedLong(keysetInfo.getPrimaryKeyId())));
        C8664wE0 c8664wE0 = new C8664wE0();
        Iterator<KeysetInfo.KeyInfo> it = keysetInfo.getKeyInfoList().iterator();
        while (it.hasNext()) {
            c8664wE0.m(toJson(it.next()));
        }
        ee0.m("keyInfo", c8664wE0);
        return ee0;
    }

    private EE0 toJson(KeysetInfo.KeyInfo keyInfo) {
        EE0 ee0 = new EE0();
        ee0.o("typeUrl", keyInfo.getTypeUrl());
        ee0.o("status", keyInfo.getStatus().name());
        ee0.n("keyId", Long.valueOf(toUnsignedLong(keyInfo.getKeyId())));
        ee0.o("outputPrefixType", keyInfo.getOutputPrefixType().name());
        return ee0;
    }
}
