package com.google.crypto.tink.jwt;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyStatus;
import com.google.crypto.tink.KeysetHandle;
import com.google.crypto.tink.internal.LegacyProtoKey;
import com.google.crypto.tink.internal.ProtoKeySerialization;
import com.google.crypto.tink.proto.JwtEcdsaAlgorithm;
import com.google.crypto.tink.proto.JwtEcdsaPublicKey;
import com.google.crypto.tink.proto.JwtRsaSsaPkcs1Algorithm;
import com.google.crypto.tink.proto.JwtRsaSsaPkcs1PublicKey;
import com.google.crypto.tink.proto.JwtRsaSsaPssAlgorithm;
import com.google.crypto.tink.proto.JwtRsaSsaPssPublicKey;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.subtle.Base64;
import com.google.crypto.tink.tinkkey.KeyAccess;
import defpackage.AbstractC1258Mc0;
import defpackage.AbstractC3543d63;
import defpackage.AbstractC3708dj;
import defpackage.AbstractC6079mb1;
import defpackage.BE0;
import defpackage.C8664wE0;
import defpackage.EE0;
import defpackage.FE0;
import defpackage.GE0;
import defpackage.HE0;
import defpackage.YN0;
import java.io.StringReader;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.Optional;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class JwkSetConverter {
    private static final String JWT_ECDSA_PUBLIC_KEY_URL = "type.googleapis.com/google.crypto.tink.JwtEcdsaPublicKey";
    private static final String JWT_RSA_SSA_PKCS1_PUBLIC_KEY_URL = "type.googleapis.com/google.crypto.tink.JwtRsaSsaPkcs1PublicKey";
    private static final String JWT_RSA_SSA_PSS_PUBLIC_KEY_URL = "type.googleapis.com/google.crypto.tink.JwtRsaSsaPssPublicKey";

    /* JADX INFO: renamed from: com.google.crypto.tink.jwt.JwkSetConverter$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$crypto$tink$proto$JwtEcdsaAlgorithm;
        static final /* synthetic */ int[] $SwitchMap$com$google$crypto$tink$proto$JwtRsaSsaPkcs1Algorithm;
        static final /* synthetic */ int[] $SwitchMap$com$google$crypto$tink$proto$JwtRsaSsaPssAlgorithm;

        static {
            int[] iArr = new int[JwtRsaSsaPssAlgorithm.values().length];
            $SwitchMap$com$google$crypto$tink$proto$JwtRsaSsaPssAlgorithm = iArr;
            try {
                iArr[JwtRsaSsaPssAlgorithm.PS256.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$JwtRsaSsaPssAlgorithm[JwtRsaSsaPssAlgorithm.PS384.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$JwtRsaSsaPssAlgorithm[JwtRsaSsaPssAlgorithm.PS512.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[JwtRsaSsaPkcs1Algorithm.values().length];
            $SwitchMap$com$google$crypto$tink$proto$JwtRsaSsaPkcs1Algorithm = iArr2;
            try {
                iArr2[JwtRsaSsaPkcs1Algorithm.RS256.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$JwtRsaSsaPkcs1Algorithm[JwtRsaSsaPkcs1Algorithm.RS384.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$JwtRsaSsaPkcs1Algorithm[JwtRsaSsaPkcs1Algorithm.RS512.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[JwtEcdsaAlgorithm.values().length];
            $SwitchMap$com$google$crypto$tink$proto$JwtEcdsaAlgorithm = iArr3;
            try {
                iArr3[JwtEcdsaAlgorithm.ES256.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$JwtEcdsaAlgorithm[JwtEcdsaAlgorithm.ES384.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$JwtEcdsaAlgorithm[JwtEcdsaAlgorithm.ES512.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    private JwkSetConverter() {
    }

    private static EE0 convertJwtEcdsaKey(ProtoKeySerialization protoKeySerialization) throws GeneralSecurityException {
        String str;
        String str2;
        try {
            JwtEcdsaPublicKey from = JwtEcdsaPublicKey.parseFrom(protoKeySerialization.getValue(), ExtensionRegistryLite.getEmptyRegistry());
            int i = AnonymousClass1.$SwitchMap$com$google$crypto$tink$proto$JwtEcdsaAlgorithm[from.getAlgorithm().ordinal()];
            if (i == 1) {
                str = "ES256";
                str2 = "P-256";
            } else if (i == 2) {
                str = "ES384";
                str2 = "P-384";
            } else {
                if (i != 3) {
                    throw new GeneralSecurityException("unknown algorithm");
                }
                str = "ES512";
                str2 = "P-521";
            }
            EE0 ee0 = new EE0();
            ee0.o("kty", "EC");
            ee0.o("crv", str2);
            ee0.o("x", Base64.urlSafeEncode(from.getX().toByteArray()));
            ee0.o("y", Base64.urlSafeEncode(from.getY().toByteArray()));
            ee0.o("use", "sig");
            ee0.o("alg", str);
            C8664wE0 c8664wE0 = new C8664wE0();
            c8664wE0.n("verify");
            ee0.m("key_ops", c8664wE0);
            Optional<String> kid = getKid(protoKeySerialization.getIdRequirementOrNull());
            if (kid.isPresent()) {
                ee0.o("kid", kid.get());
            } else if (from.hasCustomKid()) {
                ee0.o("kid", from.getCustomKid().getValue());
            }
            return ee0;
        } catch (InvalidProtocolBufferException e) {
            throw new GeneralSecurityException("failed to parse value as JwtEcdsaPublicKey proto", e);
        }
    }

    private static EE0 convertJwtRsaSsaPkcs1(ProtoKeySerialization protoKeySerialization) throws GeneralSecurityException {
        String str;
        try {
            JwtRsaSsaPkcs1PublicKey from = JwtRsaSsaPkcs1PublicKey.parseFrom(protoKeySerialization.getValue(), ExtensionRegistryLite.getEmptyRegistry());
            int i = AnonymousClass1.$SwitchMap$com$google$crypto$tink$proto$JwtRsaSsaPkcs1Algorithm[from.getAlgorithm().ordinal()];
            if (i == 1) {
                str = "RS256";
            } else if (i == 2) {
                str = "RS384";
            } else {
                if (i != 3) {
                    throw new GeneralSecurityException("unknown algorithm");
                }
                str = "RS512";
            }
            EE0 ee0 = new EE0();
            ee0.o("kty", "RSA");
            ee0.o("n", Base64.urlSafeEncode(from.getN().toByteArray()));
            ee0.o("e", Base64.urlSafeEncode(from.getE().toByteArray()));
            ee0.o("use", "sig");
            ee0.o("alg", str);
            C8664wE0 c8664wE0 = new C8664wE0();
            c8664wE0.n("verify");
            ee0.m("key_ops", c8664wE0);
            Optional<String> kid = getKid(protoKeySerialization.getIdRequirementOrNull());
            if (kid.isPresent()) {
                ee0.o("kid", kid.get());
            } else if (from.hasCustomKid()) {
                ee0.o("kid", from.getCustomKid().getValue());
            }
            return ee0;
        } catch (InvalidProtocolBufferException e) {
            throw new GeneralSecurityException("failed to parse value as JwtRsaSsaPkcs1PublicKey proto", e);
        }
    }

    private static EE0 convertJwtRsaSsaPss(ProtoKeySerialization protoKeySerialization) throws GeneralSecurityException {
        String str;
        try {
            JwtRsaSsaPssPublicKey from = JwtRsaSsaPssPublicKey.parseFrom(protoKeySerialization.getValue(), ExtensionRegistryLite.getEmptyRegistry());
            int i = AnonymousClass1.$SwitchMap$com$google$crypto$tink$proto$JwtRsaSsaPssAlgorithm[from.getAlgorithm().ordinal()];
            if (i == 1) {
                str = "PS256";
            } else if (i == 2) {
                str = "PS384";
            } else {
                if (i != 3) {
                    throw new GeneralSecurityException("unknown algorithm");
                }
                str = "PS512";
            }
            EE0 ee0 = new EE0();
            ee0.o("kty", "RSA");
            ee0.o("n", Base64.urlSafeEncode(from.getN().toByteArray()));
            ee0.o("e", Base64.urlSafeEncode(from.getE().toByteArray()));
            ee0.o("use", "sig");
            ee0.o("alg", str);
            C8664wE0 c8664wE0 = new C8664wE0();
            c8664wE0.n("verify");
            ee0.m("key_ops", c8664wE0);
            Optional<String> kid = getKid(protoKeySerialization.getIdRequirementOrNull());
            if (kid.isPresent()) {
                ee0.o("kid", kid.get());
            } else if (from.hasCustomKid()) {
                ee0.o("kid", from.getCustomKid().getValue());
            }
            return ee0;
        } catch (InvalidProtocolBufferException e) {
            throw new GeneralSecurityException("failed to parse value as JwtRsaSsaPssPublicKey proto", e);
        }
    }

    private static ProtoKeySerialization convertToEcdsaKey(EE0 ee0) throws GeneralSecurityException {
        JwtEcdsaAlgorithm jwtEcdsaAlgorithm;
        String stringItem = getStringItem(ee0, "alg");
        stringItem.getClass();
        switch (stringItem) {
            case "ES256":
                expectStringItem(ee0, "crv", "P-256");
                jwtEcdsaAlgorithm = JwtEcdsaAlgorithm.ES256;
                break;
            case "ES384":
                expectStringItem(ee0, "crv", "P-384");
                jwtEcdsaAlgorithm = JwtEcdsaAlgorithm.ES384;
                break;
            case "ES512":
                expectStringItem(ee0, "crv", "P-521");
                jwtEcdsaAlgorithm = JwtEcdsaAlgorithm.ES512;
                break;
            default:
                throw new GeneralSecurityException("Unknown Ecdsa Algorithm: " + getStringItem(ee0, "alg"));
        }
        if (ee0.O.containsKey("d")) {
            throw new UnsupportedOperationException("importing ECDSA private keys is not implemented");
        }
        expectStringItem(ee0, "kty", "EC");
        validateUseIsSig(ee0);
        validateKeyOpsIsVerify(ee0);
        JwtEcdsaPublicKey.Builder y = JwtEcdsaPublicKey.newBuilder().setVersion(0).setAlgorithm(jwtEcdsaAlgorithm).setX(ByteString.copyFrom(Base64.urlSafeDecode(getStringItem(ee0, "x")))).setY(ByteString.copyFrom(Base64.urlSafeDecode(getStringItem(ee0, "y"))));
        if (ee0.O.containsKey("kid")) {
            y.setCustomKid(JwtEcdsaPublicKey.CustomKid.newBuilder().setValue(getStringItem(ee0, "kid")).build());
        }
        return ProtoKeySerialization.create(JWT_ECDSA_PUBLIC_KEY_URL, y.build().toByteString(), KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC, OutputPrefixType.RAW, null);
    }

    private static ProtoKeySerialization convertToRsaSsaPkcs1Key(EE0 ee0) throws GeneralSecurityException {
        JwtRsaSsaPkcs1Algorithm jwtRsaSsaPkcs1Algorithm;
        String stringItem = getStringItem(ee0, "alg");
        stringItem.getClass();
        switch (stringItem) {
            case "RS256":
                jwtRsaSsaPkcs1Algorithm = JwtRsaSsaPkcs1Algorithm.RS256;
                break;
            case "RS384":
                jwtRsaSsaPkcs1Algorithm = JwtRsaSsaPkcs1Algorithm.RS384;
                break;
            case "RS512":
                jwtRsaSsaPkcs1Algorithm = JwtRsaSsaPkcs1Algorithm.RS512;
                break;
            default:
                throw new GeneralSecurityException("Unknown Rsa Algorithm: " + getStringItem(ee0, "alg"));
        }
        if (!ee0.O.containsKey("p")) {
            YN0 yn0 = ee0.O;
            if (!yn0.containsKey("q") && !yn0.containsKey("dp") && !yn0.containsKey("dq") && !yn0.containsKey("d") && !yn0.containsKey("qi")) {
                expectStringItem(ee0, "kty", "RSA");
                validateUseIsSig(ee0);
                validateKeyOpsIsVerify(ee0);
                JwtRsaSsaPkcs1PublicKey.Builder n = JwtRsaSsaPkcs1PublicKey.newBuilder().setVersion(0).setAlgorithm(jwtRsaSsaPkcs1Algorithm).setE(ByteString.copyFrom(Base64.urlSafeDecode(getStringItem(ee0, "e")))).setN(ByteString.copyFrom(Base64.urlSafeDecode(getStringItem(ee0, "n"))));
                if (yn0.containsKey("kid")) {
                    n.setCustomKid(JwtRsaSsaPkcs1PublicKey.CustomKid.newBuilder().setValue(getStringItem(ee0, "kid")).build());
                }
                return ProtoKeySerialization.create(JWT_RSA_SSA_PKCS1_PUBLIC_KEY_URL, n.build().toByteString(), KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC, OutputPrefixType.RAW, null);
            }
        }
        throw new UnsupportedOperationException("importing RSA private keys is not implemented");
    }

    private static ProtoKeySerialization convertToRsaSsaPssKey(EE0 ee0) throws GeneralSecurityException {
        JwtRsaSsaPssAlgorithm jwtRsaSsaPssAlgorithm;
        String stringItem = getStringItem(ee0, "alg");
        stringItem.getClass();
        switch (stringItem) {
            case "PS256":
                jwtRsaSsaPssAlgorithm = JwtRsaSsaPssAlgorithm.PS256;
                break;
            case "PS384":
                jwtRsaSsaPssAlgorithm = JwtRsaSsaPssAlgorithm.PS384;
                break;
            case "PS512":
                jwtRsaSsaPssAlgorithm = JwtRsaSsaPssAlgorithm.PS512;
                break;
            default:
                throw new GeneralSecurityException("Unknown Rsa Algorithm: " + getStringItem(ee0, "alg"));
        }
        if (!ee0.O.containsKey("p")) {
            YN0 yn0 = ee0.O;
            if (!yn0.containsKey("q") && !yn0.containsKey("dq") && !yn0.containsKey("dq") && !yn0.containsKey("d") && !yn0.containsKey("qi")) {
                expectStringItem(ee0, "kty", "RSA");
                validateUseIsSig(ee0);
                validateKeyOpsIsVerify(ee0);
                JwtRsaSsaPssPublicKey.Builder n = JwtRsaSsaPssPublicKey.newBuilder().setVersion(0).setAlgorithm(jwtRsaSsaPssAlgorithm).setE(ByteString.copyFrom(Base64.urlSafeDecode(getStringItem(ee0, "e")))).setN(ByteString.copyFrom(Base64.urlSafeDecode(getStringItem(ee0, "n"))));
                if (yn0.containsKey("kid")) {
                    n.setCustomKid(JwtRsaSsaPssPublicKey.CustomKid.newBuilder().setValue(getStringItem(ee0, "kid")).build());
                }
                return ProtoKeySerialization.create(JWT_RSA_SSA_PSS_PUBLIC_KEY_URL, n.build().toByteString(), KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC, OutputPrefixType.RAW, null);
            }
        }
        throw new UnsupportedOperationException("importing RSA private keys is not implemented");
    }

    private static void expectStringItem(EE0 ee0, String str, String str2) throws GeneralSecurityException {
        String stringItem = getStringItem(ee0, str);
        if (!stringItem.equals(str2)) {
            throw new GeneralSecurityException(AbstractC1258Mc0.j("unexpected ", str, " value: ", stringItem));
        }
    }

    @Deprecated
    public static String fromKeysetHandle(KeysetHandle keysetHandle, KeyAccess keyAccess) {
        return fromPublicKeysetHandle(keysetHandle);
    }

    public static String fromPublicKeysetHandle(KeysetHandle keysetHandle) throws GeneralSecurityException {
        C8664wE0 c8664wE0 = new C8664wE0();
        for (int i = 0; i < keysetHandle.size(); i++) {
            KeysetHandle.Entry at = keysetHandle.getAt(i);
            if (at.getStatus() == KeyStatus.ENABLED) {
                Key key = at.getKey();
                if (!(key instanceof LegacyProtoKey)) {
                    throw new GeneralSecurityException("only LegacyProtoKey is currently supported");
                }
                ProtoKeySerialization serialization = ((LegacyProtoKey) key).getSerialization(null);
                if (serialization.getOutputPrefixType() != OutputPrefixType.RAW && serialization.getOutputPrefixType() != OutputPrefixType.TINK) {
                    throw new GeneralSecurityException("only OutputPrefixType RAW and TINK are supported");
                }
                if (serialization.getKeyMaterialType() != KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC) {
                    throw new GeneralSecurityException("only public keys can be converted");
                }
                String typeUrl = serialization.getTypeUrl();
                typeUrl.getClass();
                switch (typeUrl) {
                    case "type.googleapis.com/google.crypto.tink.JwtEcdsaPublicKey":
                        c8664wE0.m(convertJwtEcdsaKey(serialization));
                        break;
                    case "type.googleapis.com/google.crypto.tink.JwtRsaSsaPkcs1PublicKey":
                        c8664wE0.m(convertJwtRsaSsaPkcs1(serialization));
                        break;
                    case "type.googleapis.com/google.crypto.tink.JwtRsaSsaPssPublicKey":
                        c8664wE0.m(convertJwtRsaSsaPss(serialization));
                        break;
                    default:
                        throw new GeneralSecurityException(AbstractC6079mb1.e("key type ", serialization.getTypeUrl(), " is not supported"));
                }
            }
        }
        EE0 ee0 = new EE0();
        ee0.m("keys", c8664wE0);
        return ee0.toString();
    }

    private static Optional<String> getKid(@Nullable Integer num) {
        return num == null ? Optional.empty() : Optional.of(Base64.urlSafeEncode(ByteBuffer.allocate(4).putInt(num.intValue()).array()));
    }

    private static String getStringItem(EE0 ee0, String str) throws GeneralSecurityException {
        if (!ee0.O.containsKey(str)) {
            throw new GeneralSecurityException(AbstractC3708dj.j(str, " not found"));
        }
        BE0 be0Q = ee0.q(str);
        be0Q.getClass();
        if ((be0Q instanceof GE0) && (ee0.q(str).i().O instanceof String)) {
            return ee0.q(str).l();
        }
        throw new GeneralSecurityException(AbstractC3708dj.j(str, " is not a string"));
    }

    @Deprecated
    public static KeysetHandle toKeysetHandle(String str, KeyAccess keyAccess) {
        return toPublicKeysetHandle(str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:25:0x008b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0090  */
    /* JADX WARN: Code duplicated, block: B:27:0x0095  */
    /* JADX WARN: Code duplicated, block: B:45:0x0073 A[SYNTHETIC] */
    public static KeysetHandle toPublicKeysetHandle(String str) throws GeneralSecurityException {
        ProtoKeySerialization protoKeySerializationConvertToEcdsaKey;
        try {
            HE0 he0 = new HE0(new StringReader(str));
            he0.P = false;
            EE0 ee0H = AbstractC3543d63.d(he0).h();
            KeysetHandle.Builder builderNewBuilder = KeysetHandle.newBuilder();
            Iterator it = ee0H.q("keys").g().O.iterator();
            while (it.hasNext()) {
                EE0 ee0H2 = ((BE0) it.next()).h();
                String strSubstring = getStringItem(ee0H2, "alg").substring(0, 2);
                strSubstring.getClass();
                byte b = -1;
                switch (strSubstring) {
                    case "ES":
                        b = 0;
                    case "PS":
                        b = 1;
                    case "RS":
                        b = 2;
                    default:
                        switch (b) {
                            case 0:
                                protoKeySerializationConvertToEcdsaKey = convertToEcdsaKey(ee0H2);
                                break;
                            case 1:
                                protoKeySerializationConvertToEcdsaKey = convertToRsaSsaPssKey(ee0H2);
                                break;
                            case 2:
                                protoKeySerializationConvertToEcdsaKey = convertToRsaSsaPkcs1Key(ee0H2);
                                break;
                            default:
                                throw new GeneralSecurityException("unexpected alg value: " + getStringItem(ee0H2, "alg"));
                        }
                }
            }
            if (builderNewBuilder.size() <= 0) {
                throw new GeneralSecurityException("empty keyset");
            }
            builderNewBuilder.getAt(0).makePrimary();
            return builderNewBuilder.build();
        } catch (FE0 | IllegalStateException | StackOverflowError e) {
            throw new GeneralSecurityException("JWK set is invalid JSON", e);
        }
    }

    private static void validateKeyOpsIsVerify(EE0 ee0) throws GeneralSecurityException {
        if (ee0.O.containsKey("key_ops")) {
            BE0 be0Q = ee0.q("key_ops");
            be0Q.getClass();
            if (!(be0Q instanceof C8664wE0)) {
                throw new GeneralSecurityException("key_ops is not an array");
            }
            C8664wE0 c8664wE0G = ee0.q("key_ops").g();
            if (c8664wE0G.O.size() != 1) {
                throw new GeneralSecurityException("key_ops must contain exactly one element");
            }
            BE0 be0O = c8664wE0G.o(0);
            be0O.getClass();
            if (!(be0O instanceof GE0) || !(c8664wE0G.o(0).i().O instanceof String)) {
                throw new GeneralSecurityException("key_ops is not a string");
            }
            if (c8664wE0G.o(0).l().equals("verify")) {
                return;
            }
            throw new GeneralSecurityException("unexpected keyOps value: " + c8664wE0G.o(0).l());
        }
    }

    private static void validateUseIsSig(EE0 ee0) throws GeneralSecurityException {
        if (ee0.O.containsKey("use")) {
            expectStringItem(ee0, "use", "sig");
        }
    }
}
