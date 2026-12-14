package com.google.crypto.tink;

import com.google.crypto.tink.internal.JsonParser;
import com.google.crypto.tink.proto.EncryptedKeyset;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.KeyStatusType;
import com.google.crypto.tink.proto.Keyset;
import com.google.crypto.tink.proto.KeysetInfo;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.subtle.Base64;
import defpackage.BE0;
import defpackage.C8664wE0;
import defpackage.EE0;
import defpackage.FE0;
import defpackage.YN0;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.file.Path;

/* JADX INFO: loaded from: classes2.dex */
public final class JsonKeysetReader implements KeysetReader {
    private static final long MAX_KEY_ID = 4294967295L;
    private static final long MIN_KEY_ID = -2147483648L;
    private static final Charset UTF_8 = Charset.forName("UTF-8");
    private final InputStream inputStream;
    private boolean urlSafeBase64 = false;

    private JsonKeysetReader(InputStream inputStream) {
        this.inputStream = inputStream;
    }

    private EncryptedKeyset encryptedKeysetFromJson(EE0 ee0) {
        validateEncryptedKeyset(ee0);
        byte[] bArrUrlSafeDecode = this.urlSafeBase64 ? Base64.urlSafeDecode(ee0.q("encryptedKeyset").l()) : Base64.decode(ee0.q("encryptedKeyset").l());
        return ee0.O.containsKey("keysetInfo") ? EncryptedKeyset.newBuilder().setEncryptedKeyset(ByteString.copyFrom(bArrUrlSafeDecode)).setKeysetInfo(keysetInfoFromJson((EE0) ee0.O.get("keysetInfo"))).build() : EncryptedKeyset.newBuilder().setEncryptedKeyset(ByteString.copyFrom(bArrUrlSafeDecode)).build();
    }

    private static int getKeyId(BE0 be0) throws IOException {
        try {
            long parsedNumberAsLongOrThrow = JsonParser.getParsedNumberAsLongOrThrow(be0);
            if (parsedNumberAsLongOrThrow > MAX_KEY_ID || parsedNumberAsLongOrThrow < MIN_KEY_ID) {
                throw new IOException("invalid key id");
            }
            return (int) be0.j();
        } catch (NumberFormatException e) {
            throw new IOException(e);
        }
    }

    private static KeyData.KeyMaterialType getKeyMaterialType(String str) {
        str.getClass();
        switch (str) {
            case "REMOTE":
                return KeyData.KeyMaterialType.REMOTE;
            case "SYMMETRIC":
                return KeyData.KeyMaterialType.SYMMETRIC;
            case "ASYMMETRIC_PRIVATE":
                return KeyData.KeyMaterialType.ASYMMETRIC_PRIVATE;
            case "ASYMMETRIC_PUBLIC":
                return KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC;
            default:
                throw new FE0("unknown key material type: ".concat(str));
        }
    }

    private static OutputPrefixType getOutputPrefixType(String str) {
        str.getClass();
        switch (str) {
            case "LEGACY":
                return OutputPrefixType.LEGACY;
            case "RAW":
                return OutputPrefixType.RAW;
            case "TINK":
                return OutputPrefixType.TINK;
            case "CRUNCHY":
                return OutputPrefixType.CRUNCHY;
            default:
                throw new FE0("unknown output prefix type: ".concat(str));
        }
    }

    private static KeyStatusType getStatus(String str) {
        str.getClass();
        switch (str) {
            case "ENABLED":
                return KeyStatusType.ENABLED;
            case "DESTROYED":
                return KeyStatusType.DESTROYED;
            case "DISABLED":
                return KeyStatusType.DISABLED;
            default:
                throw new FE0("unknown status: ".concat(str));
        }
    }

    private KeyData keyDataFromJson(EE0 ee0) {
        validateKeyData(ee0);
        return KeyData.newBuilder().setTypeUrl(ee0.q("typeUrl").l()).setValue(ByteString.copyFrom(this.urlSafeBase64 ? Base64.urlSafeDecode(ee0.q("value").l()) : Base64.decode(ee0.q("value").l()))).setKeyMaterialType(getKeyMaterialType(ee0.q("keyMaterialType").l())).build();
    }

    private Keyset.Key keyFromJson(EE0 ee0) {
        validateKey(ee0);
        return Keyset.Key.newBuilder().setStatus(getStatus(ee0.q("status").l())).setKeyId(getKeyId(ee0.q("keyId"))).setOutputPrefixType(getOutputPrefixType(ee0.q("outputPrefixType").l())).setKeyData(keyDataFromJson((EE0) ee0.O.get("keyData"))).build();
    }

    private static KeysetInfo.KeyInfo keyInfoFromJson(EE0 ee0) {
        return KeysetInfo.KeyInfo.newBuilder().setStatus(getStatus(ee0.q("status").l())).setKeyId(getKeyId(ee0.q("keyId"))).setOutputPrefixType(getOutputPrefixType(ee0.q("outputPrefixType").l())).setTypeUrl(ee0.q("typeUrl").l()).build();
    }

    private Keyset keysetFromJson(EE0 ee0) {
        validateKeyset(ee0);
        Keyset.Builder builderNewBuilder = Keyset.newBuilder();
        if (ee0.O.containsKey("primaryKeyId")) {
            builderNewBuilder.setPrimaryKeyId(getKeyId(ee0.q("primaryKeyId")));
        }
        C8664wE0 c8664wE0 = (C8664wE0) ee0.O.get("key");
        for (int i = 0; i < c8664wE0.O.size(); i++) {
            builderNewBuilder.addKey(keyFromJson(c8664wE0.o(i).h()));
        }
        return builderNewBuilder.build();
    }

    private static KeysetInfo keysetInfoFromJson(EE0 ee0) {
        KeysetInfo.Builder builderNewBuilder = KeysetInfo.newBuilder();
        if (ee0.O.containsKey("primaryKeyId")) {
            builderNewBuilder.setPrimaryKeyId(getKeyId(ee0.q("primaryKeyId")));
        }
        YN0 yn0 = ee0.O;
        if (yn0.containsKey("keyInfo")) {
            C8664wE0 c8664wE0 = (C8664wE0) yn0.get("keyInfo");
            for (int i = 0; i < c8664wE0.O.size(); i++) {
                builderNewBuilder.addKeyInfo(keyInfoFromJson(c8664wE0.o(i).h()));
            }
        }
        return builderNewBuilder.build();
    }

    private static void validateEncryptedKeyset(EE0 ee0) {
        if (!ee0.O.containsKey("encryptedKeyset")) {
            throw new FE0("invalid encrypted keyset");
        }
    }

    private static void validateKey(EE0 ee0) {
        if (ee0.O.containsKey("keyData")) {
            YN0 yn0 = ee0.O;
            if (yn0.containsKey("status") && yn0.containsKey("keyId") && yn0.containsKey("outputPrefixType")) {
                return;
            }
        }
        throw new FE0("invalid key");
    }

    private static void validateKeyData(EE0 ee0) {
        if (ee0.O.containsKey("typeUrl")) {
            YN0 yn0 = ee0.O;
            if (yn0.containsKey("value") && yn0.containsKey("keyMaterialType")) {
                return;
            }
        }
        throw new FE0("invalid keyData");
    }

    private static void validateKeyset(EE0 ee0) {
        if (!ee0.O.containsKey("key") || ((C8664wE0) ee0.O.get("key")).O.size() == 0) {
            throw new FE0("invalid keyset");
        }
    }

    public static JsonKeysetReader withBytes(byte[] bArr) {
        return new JsonKeysetReader(new ByteArrayInputStream(bArr));
    }

    @Deprecated
    public static JsonKeysetReader withFile(File file) {
        return withInputStream(new FileInputStream(file));
    }

    public static JsonKeysetReader withInputStream(InputStream inputStream) {
        return new JsonKeysetReader(inputStream);
    }

    @Deprecated
    public static JsonKeysetReader withJsonObject(Object obj) {
        return withString(obj.toString());
    }

    @Deprecated
    public static JsonKeysetReader withPath(String str) {
        return withInputStream(new FileInputStream(new File(str)));
    }

    public static JsonKeysetReader withString(String str) {
        return new JsonKeysetReader(new ByteArrayInputStream(str.getBytes(UTF_8)));
    }

    @Override // com.google.crypto.tink.KeysetReader
    public Keyset read() throws IOException {
        try {
            try {
                Keyset keysetKeysetFromJson = keysetFromJson(JsonParser.parse(new String(Util.readAll(this.inputStream), UTF_8)).h());
                InputStream inputStream = this.inputStream;
                if (inputStream != null) {
                    inputStream.close();
                }
                return keysetKeysetFromJson;
            } catch (FE0 | IllegalStateException e) {
                throw new IOException(e);
            }
        } catch (Throwable th) {
            InputStream inputStream2 = this.inputStream;
            if (inputStream2 != null) {
                inputStream2.close();
            }
            throw th;
        }
    }

    @Override // com.google.crypto.tink.KeysetReader
    public EncryptedKeyset readEncrypted() throws IOException {
        try {
            try {
                EncryptedKeyset encryptedKeysetEncryptedKeysetFromJson = encryptedKeysetFromJson(JsonParser.parse(new String(Util.readAll(this.inputStream), UTF_8)).h());
                InputStream inputStream = this.inputStream;
                if (inputStream != null) {
                    inputStream.close();
                }
                return encryptedKeysetEncryptedKeysetFromJson;
            } catch (FE0 | IllegalStateException e) {
                throw new IOException(e);
            }
        } catch (Throwable th) {
            InputStream inputStream2 = this.inputStream;
            if (inputStream2 != null) {
                inputStream2.close();
            }
            throw th;
        }
    }

    public JsonKeysetReader withUrlSafeBase64() {
        this.urlSafeBase64 = true;
        return this;
    }

    @Deprecated
    public static JsonKeysetReader withPath(Path path) {
        return withInputStream(new FileInputStream(path.toFile()));
    }
}
