package com.google.crypto.tink.subtle;

import androidx.security.crypto.MasterKey;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class Ed25519 {
    public static final int PUBLIC_KEY_LEN = 32;
    public static final int SECRET_KEY_LEN = 32;
    public static final int SIGNATURE_LEN = 64;
    private static final CachedXYT CACHED_NEUTRAL = new CachedXYT(new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0});
    private static final PartialXYZT NEUTRAL = new PartialXYZT(new XYZ(new long[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}), new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0});
    static final byte[] GROUP_ORDER = {-19, -45, -11, 92, 26, 99, 18, 88, -42, -100, -9, -94, -34, -7, -34, 20, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16};

    public static class CachedXYT {
        final long[] t2d;
        final long[] yMinusX;
        final long[] yPlusX;

        public CachedXYT() {
            this(new long[10], new long[10], new long[10]);
        }

        public void copyConditional(CachedXYT cachedXYT, int i) {
            Curve25519.copyConditional(this.yPlusX, cachedXYT.yPlusX, i);
            Curve25519.copyConditional(this.yMinusX, cachedXYT.yMinusX, i);
            Curve25519.copyConditional(this.t2d, cachedXYT.t2d, i);
        }

        public void multByZ(long[] jArr, long[] jArr2) {
            System.arraycopy(jArr2, 0, jArr, 0, 10);
        }

        public CachedXYT(long[] jArr, long[] jArr2, long[] jArr3) {
            this.yPlusX = jArr;
            this.yMinusX = jArr2;
            this.t2d = jArr3;
        }

        public CachedXYT(CachedXYT cachedXYT) {
            this.yPlusX = Arrays.copyOf(cachedXYT.yPlusX, 10);
            this.yMinusX = Arrays.copyOf(cachedXYT.yMinusX, 10);
            this.t2d = Arrays.copyOf(cachedXYT.t2d, 10);
        }
    }

    public static class CachedXYZT extends CachedXYT {
        private final long[] z;

        public CachedXYZT() {
            this(new long[10], new long[10], new long[10], new long[10]);
        }

        @Override // com.google.crypto.tink.subtle.Ed25519.CachedXYT
        public void multByZ(long[] jArr, long[] jArr2) {
            Field25519.mult(jArr, jArr2, this.z);
        }

        public CachedXYZT(XYZT xyzt) {
            this();
            long[] jArr = this.yPlusX;
            XYZ xyz = xyzt.xyz;
            Field25519.sum(jArr, xyz.y, xyz.x);
            long[] jArr2 = this.yMinusX;
            XYZ xyz2 = xyzt.xyz;
            Field25519.sub(jArr2, xyz2.y, xyz2.x);
            System.arraycopy(xyzt.xyz.z, 0, this.z, 0, 10);
            Field25519.mult(this.t2d, xyzt.t, Ed25519Constants.D2);
        }

        public CachedXYZT(long[] jArr, long[] jArr2, long[] jArr3, long[] jArr4) {
            super(jArr, jArr2, jArr4);
            this.z = jArr3;
        }
    }

    public static class PartialXYZT {
        final long[] t;
        final XYZ xyz;

        public PartialXYZT() {
            this(new XYZ(), new long[10]);
        }

        public PartialXYZT(XYZ xyz, long[] jArr) {
            this.xyz = xyz;
            this.t = jArr;
        }

        public PartialXYZT(PartialXYZT partialXYZT) {
            this.xyz = new XYZ(partialXYZT.xyz);
            this.t = Arrays.copyOf(partialXYZT.t, 10);
        }
    }

    public static class XYZ {
        final long[] x;
        final long[] y;
        final long[] z;

        public XYZ() {
            this(new long[10], new long[10], new long[10]);
        }

        public static XYZ fromPartialXYZT(XYZ xyz, PartialXYZT partialXYZT) {
            Field25519.mult(xyz.x, partialXYZT.xyz.x, partialXYZT.t);
            long[] jArr = xyz.y;
            XYZ xyz2 = partialXYZT.xyz;
            Field25519.mult(jArr, xyz2.y, xyz2.z);
            Field25519.mult(xyz.z, partialXYZT.xyz.z, partialXYZT.t);
            return xyz;
        }

        public boolean isOnCurve() {
            long[] jArr = new long[10];
            Field25519.square(jArr, this.x);
            long[] jArr2 = new long[10];
            Field25519.square(jArr2, this.y);
            long[] jArr3 = new long[10];
            Field25519.square(jArr3, this.z);
            long[] jArr4 = new long[10];
            Field25519.square(jArr4, jArr3);
            long[] jArr5 = new long[10];
            Field25519.sub(jArr5, jArr2, jArr);
            Field25519.mult(jArr5, jArr5, jArr3);
            long[] jArr6 = new long[10];
            Field25519.mult(jArr6, jArr, jArr2);
            Field25519.mult(jArr6, jArr6, Ed25519Constants.D);
            Field25519.sum(jArr6, jArr4);
            Field25519.reduce(jArr6, jArr6);
            return Bytes.equal(Field25519.contract(jArr5), Field25519.contract(jArr6));
        }

        public byte[] toBytes() {
            long[] jArr = new long[10];
            long[] jArr2 = new long[10];
            long[] jArr3 = new long[10];
            Field25519.inverse(jArr, this.z);
            Field25519.mult(jArr2, this.x, jArr);
            Field25519.mult(jArr3, this.y, jArr);
            byte[] bArrContract = Field25519.contract(jArr3);
            bArrContract[31] = (byte) ((Ed25519.getLsb(jArr2) << 7) ^ bArrContract[31]);
            return bArrContract;
        }

        public XYZ(long[] jArr, long[] jArr2, long[] jArr3) {
            this.x = jArr;
            this.y = jArr2;
            this.z = jArr3;
        }

        public XYZ(XYZ xyz) {
            this.x = Arrays.copyOf(xyz.x, 10);
            this.y = Arrays.copyOf(xyz.y, 10);
            this.z = Arrays.copyOf(xyz.z, 10);
        }

        public XYZ(PartialXYZT partialXYZT) {
            this();
            fromPartialXYZT(this, partialXYZT);
        }
    }

    public static class XYZT {
        final long[] t;
        final XYZ xyz;

        public XYZT() {
            this(new XYZ(), new long[10]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static XYZT fromBytesNegateVarTime(byte[] bArr) throws GeneralSecurityException {
            long[] jArr = new long[10];
            long[] jArrExpand = Field25519.expand(bArr);
            long[] jArr2 = new long[10];
            jArr2[0] = 1;
            long[] jArr3 = new long[10];
            long[] jArr4 = new long[10];
            long[] jArr5 = new long[10];
            long[] jArr6 = new long[10];
            long[] jArr7 = new long[10];
            Field25519.square(jArr4, jArrExpand);
            Field25519.mult(jArr5, jArr4, Ed25519Constants.D);
            Field25519.sub(jArr4, jArr4, jArr2);
            Field25519.sum(jArr5, jArr5, jArr2);
            long[] jArr8 = new long[10];
            Field25519.square(jArr8, jArr5);
            Field25519.mult(jArr8, jArr8, jArr5);
            Field25519.square(jArr, jArr8);
            Field25519.mult(jArr, jArr, jArr5);
            Field25519.mult(jArr, jArr, jArr4);
            Ed25519.pow2252m3(jArr, jArr);
            Field25519.mult(jArr, jArr, jArr8);
            Field25519.mult(jArr, jArr, jArr4);
            Field25519.square(jArr6, jArr);
            Field25519.mult(jArr6, jArr6, jArr5);
            Field25519.sub(jArr7, jArr6, jArr4);
            if (Ed25519.isNonZeroVarTime(jArr7)) {
                Field25519.sum(jArr7, jArr6, jArr4);
                if (Ed25519.isNonZeroVarTime(jArr7)) {
                    throw new GeneralSecurityException("Cannot convert given bytes to extended projective coordinates. No square root exists for modulo 2^255-19");
                }
                Field25519.mult(jArr, jArr, Ed25519Constants.SQRTM1);
            }
            if (!Ed25519.isNonZeroVarTime(jArr) && ((bArr[31] & 255) >> 7) != 0) {
                throw new GeneralSecurityException("Cannot convert given bytes to extended projective coordinates. Computed x is zero and encoded x's least significant bit is not zero");
            }
            if (Ed25519.getLsb(jArr) == ((bArr[31] & 255) >> 7)) {
                Ed25519.neg(jArr, jArr);
            }
            Field25519.mult(jArr3, jArr, jArrExpand);
            return new XYZT(new XYZ(jArr, jArrExpand, jArr2), jArr3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static XYZT fromPartialXYZT(XYZT xyzt, PartialXYZT partialXYZT) {
            Field25519.mult(xyzt.xyz.x, partialXYZT.xyz.x, partialXYZT.t);
            long[] jArr = xyzt.xyz.y;
            XYZ xyz = partialXYZT.xyz;
            Field25519.mult(jArr, xyz.y, xyz.z);
            Field25519.mult(xyzt.xyz.z, partialXYZT.xyz.z, partialXYZT.t);
            long[] jArr2 = xyzt.t;
            XYZ xyz2 = partialXYZT.xyz;
            Field25519.mult(jArr2, xyz2.x, xyz2.y);
            return xyzt;
        }

        public XYZT(XYZ xyz, long[] jArr) {
            this.xyz = xyz;
            this.t = jArr;
        }

        public XYZT(PartialXYZT partialXYZT) {
            this();
            fromPartialXYZT(this, partialXYZT);
        }
    }

    private Ed25519() {
    }

    private static void add(PartialXYZT partialXYZT, XYZT xyzt, CachedXYT cachedXYT) {
        long[] jArr = new long[10];
        long[] jArr2 = partialXYZT.xyz.x;
        XYZ xyz = xyzt.xyz;
        Field25519.sum(jArr2, xyz.y, xyz.x);
        long[] jArr3 = partialXYZT.xyz.y;
        XYZ xyz2 = xyzt.xyz;
        Field25519.sub(jArr3, xyz2.y, xyz2.x);
        long[] jArr4 = partialXYZT.xyz.y;
        Field25519.mult(jArr4, jArr4, cachedXYT.yMinusX);
        XYZ xyz3 = partialXYZT.xyz;
        Field25519.mult(xyz3.z, xyz3.x, cachedXYT.yPlusX);
        Field25519.mult(partialXYZT.t, xyzt.t, cachedXYT.t2d);
        cachedXYT.multByZ(partialXYZT.xyz.x, xyzt.xyz.z);
        long[] jArr5 = partialXYZT.xyz.x;
        Field25519.sum(jArr, jArr5, jArr5);
        XYZ xyz4 = partialXYZT.xyz;
        Field25519.sub(xyz4.x, xyz4.z, xyz4.y);
        XYZ xyz5 = partialXYZT.xyz;
        long[] jArr6 = xyz5.y;
        Field25519.sum(jArr6, xyz5.z, jArr6);
        Field25519.sum(partialXYZT.xyz.z, jArr, partialXYZT.t);
        long[] jArr7 = partialXYZT.t;
        Field25519.sub(jArr7, jArr, jArr7);
    }

    private static XYZ doubleScalarMultVarTime(byte[] bArr, XYZT xyzt, byte[] bArr2) {
        CachedXYZT[] cachedXYZTArr = new CachedXYZT[8];
        cachedXYZTArr[0] = new CachedXYZT(xyzt);
        PartialXYZT partialXYZT = new PartialXYZT();
        doubleXYZT(partialXYZT, xyzt);
        XYZT xyzt2 = new XYZT(partialXYZT);
        for (int i = 1; i < 8; i++) {
            add(partialXYZT, xyzt2, cachedXYZTArr[i - 1]);
            cachedXYZTArr[i] = new CachedXYZT(new XYZT(partialXYZT));
        }
        byte[] bArrSlide = slide(bArr);
        byte[] bArrSlide2 = slide(bArr2);
        PartialXYZT partialXYZT2 = new PartialXYZT(NEUTRAL);
        XYZT xyzt3 = new XYZT();
        int i2 = 255;
        while (i2 >= 0 && bArrSlide[i2] == 0 && bArrSlide2[i2] == 0) {
            i2--;
        }
        while (i2 >= 0) {
            doubleXYZ(partialXYZT2, new XYZ(partialXYZT2));
            byte b = bArrSlide[i2];
            if (b > 0) {
                add(partialXYZT2, XYZT.fromPartialXYZT(xyzt3, partialXYZT2), cachedXYZTArr[bArrSlide[i2] / 2]);
            } else if (b < 0) {
                sub(partialXYZT2, XYZT.fromPartialXYZT(xyzt3, partialXYZT2), cachedXYZTArr[(-bArrSlide[i2]) / 2]);
            }
            byte b2 = bArrSlide2[i2];
            if (b2 > 0) {
                add(partialXYZT2, XYZT.fromPartialXYZT(xyzt3, partialXYZT2), Ed25519Constants.B2[bArrSlide2[i2] / 2]);
            } else if (b2 < 0) {
                sub(partialXYZT2, XYZT.fromPartialXYZT(xyzt3, partialXYZT2), Ed25519Constants.B2[(-bArrSlide2[i2]) / 2]);
            }
            i2--;
        }
        return new XYZ(partialXYZT2);
    }

    private static void doubleXYZ(PartialXYZT partialXYZT, XYZ xyz) {
        long[] jArr = new long[10];
        Field25519.square(partialXYZT.xyz.x, xyz.x);
        Field25519.square(partialXYZT.xyz.z, xyz.y);
        Field25519.square(partialXYZT.t, xyz.z);
        long[] jArr2 = partialXYZT.t;
        Field25519.sum(jArr2, jArr2, jArr2);
        Field25519.sum(partialXYZT.xyz.y, xyz.x, xyz.y);
        Field25519.square(jArr, partialXYZT.xyz.y);
        XYZ xyz2 = partialXYZT.xyz;
        Field25519.sum(xyz2.y, xyz2.z, xyz2.x);
        XYZ xyz3 = partialXYZT.xyz;
        long[] jArr3 = xyz3.z;
        Field25519.sub(jArr3, jArr3, xyz3.x);
        XYZ xyz4 = partialXYZT.xyz;
        Field25519.sub(xyz4.x, jArr, xyz4.y);
        long[] jArr4 = partialXYZT.t;
        Field25519.sub(jArr4, jArr4, partialXYZT.xyz.z);
    }

    private static void doubleXYZT(PartialXYZT partialXYZT, XYZT xyzt) {
        doubleXYZ(partialXYZT, xyzt.xyz);
    }

    private static int eq(int i, int i2) {
        int i3 = (~(i ^ i2)) & 255;
        int i4 = i3 & (i3 << 4);
        int i5 = i4 & (i4 << 2);
        return ((i5 & (i5 << 1)) >> 7) & 1;
    }

    public static byte[] getHashedScalar(byte[] bArr) {
        MessageDigest engineFactory = EngineFactory.MESSAGE_DIGEST.getInstance("SHA-512");
        engineFactory.update(bArr, 0, 32);
        byte[] bArrDigest = engineFactory.digest();
        bArrDigest[0] = (byte) (bArrDigest[0] & 248);
        byte b = (byte) (bArrDigest[31] & 127);
        bArrDigest[31] = b;
        bArrDigest[31] = (byte) (b | 64);
        return bArrDigest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getLsb(long[] jArr) {
        return Field25519.contract(jArr)[0] & 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isNonZeroVarTime(long[] jArr) {
        long[] jArr2 = new long[jArr.length + 1];
        System.arraycopy(jArr, 0, jArr2, 0, jArr.length);
        Field25519.reduceCoefficients(jArr2);
        for (byte b : Field25519.contract(jArr2)) {
            if (b != 0) {
                return true;
            }
        }
        return false;
    }

    private static boolean isSmallerThanGroupOrder(byte[] bArr) {
        for (int i = 31; i >= 0; i--) {
            int i2 = bArr[i] & 255;
            int i3 = GROUP_ORDER[i] & 255;
            if (i2 != i3) {
                return i2 < i3;
            }
        }
        return false;
    }

    private static long load3(byte[] bArr, int i) {
        return (((long) (bArr[i + 2] & 255)) << 16) | (((long) bArr[i]) & 255) | (((long) (bArr[i + 1] & 255)) << 8);
    }

    private static long load4(byte[] bArr, int i) {
        return (((long) (bArr[i + 3] & 255)) << 24) | load3(bArr, i);
    }

    private static void mulAdd(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        long jLoad3 = load3(bArr2, 0) & 2097151;
        long jLoad4 = (load4(bArr2, 2) >> 5) & 2097151;
        long jLoad5 = (load3(bArr2, 5) >> 2) & 2097151;
        long jLoad6 = (load4(bArr2, 7) >> 7) & 2097151;
        long jLoad7 = (load4(bArr2, 10) >> 4) & 2097151;
        long jLoad8 = (load3(bArr2, 13) >> 1) & 2097151;
        long jLoad9 = (load4(bArr2, 15) >> 6) & 2097151;
        long jLoad10 = (load3(bArr2, 18) >> 3) & 2097151;
        long jLoad11 = load3(bArr2, 21) & 2097151;
        long jLoad12 = (load4(bArr2, 23) >> 5) & 2097151;
        long jLoad13 = (load3(bArr2, 26) >> 2) & 2097151;
        long jLoad14 = load4(bArr2, 28) >> 7;
        long jLoad15 = load3(bArr3, 0) & 2097151;
        long jLoad16 = (load4(bArr3, 2) >> 5) & 2097151;
        long jLoad17 = (load3(bArr3, 5) >> 2) & 2097151;
        long jLoad18 = (load4(bArr3, 7) >> 7) & 2097151;
        long jLoad19 = (load4(bArr3, 10) >> 4) & 2097151;
        long jLoad20 = (load3(bArr3, 13) >> 1) & 2097151;
        long jLoad21 = (load4(bArr3, 15) >> 6) & 2097151;
        long jLoad22 = (load3(bArr3, 18) >> 3) & 2097151;
        long jLoad23 = load3(bArr3, 21) & 2097151;
        long jLoad24 = (load4(bArr3, 23) >> 5) & 2097151;
        long jLoad25 = (load3(bArr3, 26) >> 2) & 2097151;
        long jLoad26 = load4(bArr3, 28) >> 7;
        long jLoad27 = load3(bArr4, 0) & 2097151;
        long jLoad28 = (load4(bArr4, 2) >> 5) & 2097151;
        long jLoad29 = (load3(bArr4, 5) >> 2) & 2097151;
        long jLoad30 = (load4(bArr4, 7) >> 7) & 2097151;
        long jLoad31 = (load4(bArr4, 10) >> 4) & 2097151;
        long jLoad32 = (load3(bArr4, 13) >> 1) & 2097151;
        long jLoad33 = (load4(bArr4, 15) >> 6) & 2097151;
        long jLoad34 = (load3(bArr4, 18) >> 3) & 2097151;
        long jLoad35 = load3(bArr4, 21) & 2097151;
        long j = (jLoad3 * jLoad15) + jLoad27;
        long j2 = (jLoad4 * jLoad15) + (jLoad3 * jLoad16) + jLoad28;
        long j3 = (jLoad5 * jLoad15) + (jLoad4 * jLoad16) + (jLoad3 * jLoad17) + jLoad29;
        long j4 = (jLoad6 * jLoad15) + (jLoad5 * jLoad16) + (jLoad4 * jLoad17) + (jLoad3 * jLoad18) + jLoad30;
        long j5 = (jLoad7 * jLoad15) + (jLoad6 * jLoad16) + (jLoad5 * jLoad17) + (jLoad4 * jLoad18) + (jLoad3 * jLoad19) + jLoad31;
        long j6 = (jLoad8 * jLoad15) + (jLoad7 * jLoad16) + (jLoad6 * jLoad17) + (jLoad5 * jLoad18) + (jLoad4 * jLoad19) + (jLoad3 * jLoad20) + jLoad32;
        long j7 = (jLoad9 * jLoad15) + (jLoad8 * jLoad16) + (jLoad7 * jLoad17) + (jLoad6 * jLoad18) + (jLoad5 * jLoad19) + (jLoad4 * jLoad20) + (jLoad3 * jLoad21) + jLoad33;
        long j8 = (jLoad10 * jLoad15) + (jLoad9 * jLoad16) + (jLoad8 * jLoad17) + (jLoad7 * jLoad18) + (jLoad6 * jLoad19) + (jLoad5 * jLoad20) + (jLoad4 * jLoad21) + (jLoad3 * jLoad22) + jLoad34;
        long j9 = (jLoad11 * jLoad15) + (jLoad10 * jLoad16) + (jLoad9 * jLoad17) + (jLoad8 * jLoad18) + (jLoad7 * jLoad19) + (jLoad6 * jLoad20) + (jLoad5 * jLoad21) + (jLoad4 * jLoad22) + (jLoad3 * jLoad23) + jLoad35;
        long jLoad36 = (jLoad12 * jLoad15) + (jLoad11 * jLoad16) + (jLoad10 * jLoad17) + (jLoad9 * jLoad18) + (jLoad8 * jLoad19) + (jLoad7 * jLoad20) + (jLoad6 * jLoad21) + (jLoad5 * jLoad22) + (jLoad4 * jLoad23) + (jLoad3 * jLoad24) + ((load4(bArr4, 23) >> 5) & 2097151);
        long jLoad37 = (jLoad13 * jLoad15) + (jLoad12 * jLoad16) + (jLoad11 * jLoad17) + (jLoad10 * jLoad18) + (jLoad9 * jLoad19) + (jLoad8 * jLoad20) + (jLoad7 * jLoad21) + (jLoad6 * jLoad22) + (jLoad5 * jLoad23) + (jLoad4 * jLoad24) + (jLoad3 * jLoad25) + ((load3(bArr4, 26) >> 2) & 2097151);
        long jLoad38 = (jLoad15 * jLoad14) + (jLoad13 * jLoad16) + (jLoad12 * jLoad17) + (jLoad11 * jLoad18) + (jLoad10 * jLoad19) + (jLoad9 * jLoad20) + (jLoad8 * jLoad21) + (jLoad7 * jLoad22) + (jLoad6 * jLoad23) + (jLoad5 * jLoad24) + (jLoad4 * jLoad25) + (jLoad3 * jLoad26) + (load4(bArr4, 28) >> 7);
        long j10 = jLoad16 * jLoad14;
        long j11 = j10 + (jLoad13 * jLoad17) + (jLoad12 * jLoad18) + (jLoad11 * jLoad19) + (jLoad10 * jLoad20) + (jLoad9 * jLoad21) + (jLoad8 * jLoad22) + (jLoad7 * jLoad23) + (jLoad6 * jLoad24) + (jLoad5 * jLoad25) + (jLoad4 * jLoad26);
        long j12 = jLoad17 * jLoad14;
        long j13 = j12 + (jLoad13 * jLoad18) + (jLoad12 * jLoad19) + (jLoad11 * jLoad20) + (jLoad10 * jLoad21) + (jLoad9 * jLoad22) + (jLoad8 * jLoad23) + (jLoad7 * jLoad24) + (jLoad6 * jLoad25) + (jLoad5 * jLoad26);
        long j14 = jLoad18 * jLoad14;
        long j15 = j14 + (jLoad13 * jLoad19) + (jLoad12 * jLoad20) + (jLoad11 * jLoad21) + (jLoad10 * jLoad22) + (jLoad9 * jLoad23) + (jLoad8 * jLoad24) + (jLoad7 * jLoad25) + (jLoad6 * jLoad26);
        long j16 = jLoad19 * jLoad14;
        long j17 = j16 + (jLoad13 * jLoad20) + (jLoad12 * jLoad21) + (jLoad11 * jLoad22) + (jLoad10 * jLoad23) + (jLoad9 * jLoad24) + (jLoad8 * jLoad25) + (jLoad7 * jLoad26);
        long j18 = jLoad20 * jLoad14;
        long j19 = j18 + (jLoad13 * jLoad21) + (jLoad12 * jLoad22) + (jLoad11 * jLoad23) + (jLoad10 * jLoad24) + (jLoad9 * jLoad25) + (jLoad8 * jLoad26);
        long j20 = jLoad21 * jLoad14;
        long j21 = j20 + (jLoad13 * jLoad22) + (jLoad12 * jLoad23) + (jLoad11 * jLoad24) + (jLoad10 * jLoad25) + (jLoad9 * jLoad26);
        long j22 = jLoad22 * jLoad14;
        long j23 = j22 + (jLoad13 * jLoad23) + (jLoad12 * jLoad24) + (jLoad11 * jLoad25) + (jLoad10 * jLoad26);
        long j24 = jLoad23 * jLoad14;
        long j25 = j24 + (jLoad13 * jLoad24) + (jLoad12 * jLoad25) + (jLoad11 * jLoad26);
        long j26 = (jLoad24 * jLoad14) + (jLoad13 * jLoad25) + (jLoad12 * jLoad26);
        long j27 = jLoad25 * jLoad14;
        long j28 = jLoad14 * jLoad26;
        long j29 = (j + 1048576) >> 21;
        long j30 = j2 + j29;
        long j31 = j - (j29 << 21);
        long j32 = (j3 + 1048576) >> 21;
        long j33 = j4 + j32;
        long j34 = j3 - (j32 << 21);
        long j35 = (j5 + 1048576) >> 21;
        long j36 = j6 + j35;
        long j37 = j5 - (j35 << 21);
        long j38 = (j7 + 1048576) >> 21;
        long j39 = j8 + j38;
        long j40 = j7 - (j38 << 21);
        long j41 = (j9 + 1048576) >> 21;
        long j42 = jLoad36 + j41;
        long j43 = j9 - (j41 << 21);
        long j44 = (jLoad37 + 1048576) >> 21;
        long j45 = jLoad38 + j44;
        long j46 = jLoad37 - (j44 << 21);
        long j47 = (j11 + 1048576) >> 21;
        long j48 = j13 + j47;
        long j49 = j11 - (j47 << 21);
        long j50 = (j15 + 1048576) >> 21;
        long j51 = j17 + j50;
        long j52 = j15 - (j50 << 21);
        long j53 = (j19 + 1048576) >> 21;
        long j54 = j21 + j53;
        long j55 = j19 - (j53 << 21);
        long j56 = (j23 + 1048576) >> 21;
        long j57 = j25 + j56;
        long j58 = j23 - (j56 << 21);
        long j59 = (j26 + 1048576) >> 21;
        long j60 = j27 + (jLoad13 * jLoad26) + j59;
        long j61 = j26 - (j59 << 21);
        long j62 = (j28 + 1048576) >> 21;
        long j63 = (j30 + 1048576) >> 21;
        long j64 = j34 + j63;
        long j65 = j30 - (j63 << 21);
        long j66 = (j33 + 1048576) >> 21;
        long j67 = j37 + j66;
        long j68 = j33 - (j66 << 21);
        long j69 = (j36 + 1048576) >> 21;
        long j70 = j40 + j69;
        long j71 = j36 - (j69 << 21);
        long j72 = (j39 + 1048576) >> 21;
        long j73 = j43 + j72;
        long j74 = j39 - (j72 << 21);
        long j75 = (j42 + 1048576) >> 21;
        long j76 = j46 + j75;
        long j77 = j42 - (j75 << 21);
        long j78 = (j45 + 1048576) >> 21;
        long j79 = j49 + j78;
        long j80 = j45 - (j78 << 21);
        long j81 = (j48 + 1048576) >> 21;
        long j82 = j52 + j81;
        long j83 = j48 - (j81 << 21);
        long j84 = (j51 + 1048576) >> 21;
        long j85 = j55 + j84;
        long j86 = j51 - (j84 << 21);
        long j87 = (j54 + 1048576) >> 21;
        long j88 = j58 + j87;
        long j89 = j54 - (j87 << 21);
        long j90 = (j57 + 1048576) >> 21;
        long j91 = j61 + j90;
        long j92 = j57 - (j90 << 21);
        long j93 = (j60 + 1048576) >> 21;
        long j94 = (j28 - (j62 << 21)) + j93;
        long j95 = j60 - (j93 << 21);
        long j96 = j85 - (j62 * 683901);
        long j97 = (j94 * 470296) + (j62 * 666643) + j80;
        long j98 = (j94 * 654183) + (j62 * 470296) + j79;
        long j99 = ((j62 * 654183) + j83) - (j94 * 997805);
        long j100 = (j94 * 136657) + (j82 - (j62 * 997805));
        long j101 = ((j62 * 136657) + j86) - (j94 * 683901);
        long j102 = (j95 * 654183) + j97;
        long j103 = (j95 * 136657) + j99;
        long j104 = j100 - (j95 * 683901);
        long j105 = (j91 * 654183) + (j95 * 470296) + (j94 * 666643) + j76;
        long j106 = (j92 * 654183) + (j91 * 470296) + (j95 * 666643) + j77;
        long j107 = (j92 * 136657) + (j102 - (j91 * 997805));
        long j108 = ((j91 * 136657) + (j98 - (j95 * 997805))) - (j92 * 683901);
        long j109 = (j88 * 666643) + j70;
        long j110 = (j88 * 654183) + (j92 * 470296) + (j91 * 666643) + j73;
        long j111 = (j88 * 136657) + (j105 - (j92 * 997805));
        long j112 = (j109 + 1048576) >> 21;
        long j113 = (j88 * 470296) + (j92 * 666643) + j74 + j112;
        long j114 = j109 - (j112 << 21);
        long j115 = (j110 + 1048576) >> 21;
        long j116 = (j106 - (j88 * 997805)) + j115;
        long j117 = j110 - (j115 << 21);
        long j118 = (j111 + 1048576) >> 21;
        long j119 = (j107 - (j88 * 683901)) + j118;
        long j120 = j111 - (j118 << 21);
        long j121 = (j108 + 1048576) >> 21;
        long j122 = (j103 - (j91 * 683901)) + j121;
        long j123 = j108 - (j121 << 21);
        long j124 = (j104 + 1048576) >> 21;
        long j125 = j101 + j124;
        long j126 = j104 - (j124 << 21);
        long j127 = (j96 + 1048576) >> 21;
        long j128 = j89 + j127;
        long j129 = j96 - (j127 << 21);
        long j130 = (j113 + 1048576) >> 21;
        long j131 = j117 + j130;
        long j132 = j113 - (j130 << 21);
        long j133 = (j116 + 1048576) >> 21;
        long j134 = j120 + j133;
        long j135 = j116 - (j133 << 21);
        long j136 = (j119 + 1048576) >> 21;
        long j137 = j123 + j136;
        long j138 = j119 - (j136 << 21);
        long j139 = (j122 + 1048576) >> 21;
        long j140 = j126 + j139;
        long j141 = j122 - (j139 << 21);
        long j142 = (j125 + 1048576) >> 21;
        long j143 = j129 + j142;
        long j144 = j125 - (j142 << 21);
        long j145 = (j128 * 470296) + j114;
        long j146 = (j128 * 654183) + j132;
        long j147 = j134 - (j128 * 683901);
        long j148 = (j143 * 470296) + (j128 * 666643) + j71;
        long j149 = (j143 * 654183) + j145;
        long j150 = j146 - (j143 * 997805);
        long j151 = (j143 * 136657) + (j131 - (j128 * 997805));
        long j152 = ((j128 * 136657) + j135) - (j143 * 683901);
        long j153 = (j144 * 470296) + (j143 * 666643) + j67;
        long j154 = (j144 * 654183) + j148;
        long j155 = j149 - (j144 * 997805);
        long j156 = (j144 * 136657) + j150;
        long j157 = j151 - (j144 * 683901);
        long j158 = (j140 * 654183) + j153;
        long j159 = (j140 * 136657) + j155;
        long j160 = j156 - (j140 * 683901);
        long j161 = (j141 * 470296) + (j140 * 666643) + j64;
        long j162 = (j141 * 654183) + (j140 * 470296) + (j144 * 666643) + j68;
        long j163 = j158 - (j141 * 997805);
        long j164 = (j141 * 136657) + (j154 - (j140 * 997805));
        long j165 = j159 - (j141 * 683901);
        long j166 = (j137 * 666643) + j31;
        long j167 = (j137 * 654183) + j161;
        long j168 = (j137 * 136657) + j163;
        long j169 = (j166 + 1048576) >> 21;
        long j170 = (j137 * 470296) + (j141 * 666643) + j65 + j169;
        long j171 = j166 - (j169 << 21);
        long j172 = (j167 + 1048576) >> 21;
        long j173 = (j162 - (j137 * 997805)) + j172;
        long j174 = j167 - (j172 << 21);
        long j175 = (j168 + 1048576) >> 21;
        long j176 = (j164 - (j137 * 683901)) + j175;
        long j177 = j168 - (j175 << 21);
        long j178 = (j165 + 1048576) >> 21;
        long j179 = j160 + j178;
        long j180 = j165 - (j178 << 21);
        long j181 = (j157 + 1048576) >> 21;
        long j182 = j152 + j181;
        long j183 = j157 - (j181 << 21);
        long j184 = (j147 + 1048576) >> 21;
        long j185 = j138 + j184;
        long j186 = j147 - (j184 << 21);
        long j187 = (j170 + 1048576) >> 21;
        long j188 = j174 + j187;
        long j189 = j170 - (j187 << 21);
        long j190 = (j173 + 1048576) >> 21;
        long j191 = j177 + j190;
        long j192 = j173 - (j190 << 21);
        long j193 = (j176 + 1048576) >> 21;
        long j194 = j180 + j193;
        long j195 = j176 - (j193 << 21);
        long j196 = (j179 + 1048576) >> 21;
        long j197 = j183 + j196;
        long j198 = j179 - (j196 << 21);
        long j199 = (j182 + 1048576) >> 21;
        long j200 = j186 + j199;
        long j201 = j182 - (j199 << 21);
        long j202 = (j185 + 1048576) >> 21;
        long j203 = (j202 * 666643) + j171;
        long j204 = (j202 * 470296) + j189;
        long j205 = (j202 * 654183) + j188;
        long j206 = (j202 * 136657) + j191;
        long j207 = j203 >> 21;
        long j208 = j204 + j207;
        long j209 = j203 - (j207 << 21);
        long j210 = j208 >> 21;
        long j211 = j205 + j210;
        long j212 = j208 - (j210 << 21);
        long j213 = j211 >> 21;
        long j214 = (j192 - (j202 * 997805)) + j213;
        long j215 = j211 - (j213 << 21);
        long j216 = j214 >> 21;
        long j217 = j206 + j216;
        long j218 = j214 - (j216 << 21);
        long j219 = j217 >> 21;
        long j220 = (j195 - (j202 * 683901)) + j219;
        long j221 = j217 - (j219 << 21);
        long j222 = j220 >> 21;
        long j223 = j194 + j222;
        long j224 = j220 - (j222 << 21);
        long j225 = j223 >> 21;
        long j226 = j198 + j225;
        long j227 = j223 - (j225 << 21);
        long j228 = j226 >> 21;
        long j229 = j197 + j228;
        long j230 = j226 - (j228 << 21);
        long j231 = j229 >> 21;
        long j232 = j201 + j231;
        long j233 = j229 - (j231 << 21);
        long j234 = j232 >> 21;
        long j235 = j200 + j234;
        long j236 = j232 - (j234 << 21);
        long j237 = j235 >> 21;
        long j238 = (j185 - (j202 << 21)) + j237;
        long j239 = j235 - (j237 << 21);
        long j240 = j238 >> 21;
        long j241 = (666643 * j240) + j209;
        long j242 = j241 >> 21;
        long j243 = (470296 * j240) + j212 + j242;
        long j244 = j241 - (j242 << 21);
        long j245 = j243 >> 21;
        long j246 = (654183 * j240) + j215 + j245;
        long j247 = j243 - (j245 << 21);
        long j248 = j246 >> 21;
        long j249 = (j218 - (997805 * j240)) + j248;
        long j250 = j246 - (j248 << 21);
        long j251 = j249 >> 21;
        long j252 = (136657 * j240) + j221 + j251;
        long j253 = j249 - (j251 << 21);
        long j254 = j252 >> 21;
        long j255 = (j224 - (j240 * 683901)) + j254;
        long j256 = j252 - (j254 << 21);
        long j257 = j255 >> 21;
        long j258 = j227 + j257;
        long j259 = j255 - (j257 << 21);
        long j260 = j258 >> 21;
        long j261 = j230 + j260;
        long j262 = j258 - (j260 << 21);
        long j263 = j261 >> 21;
        long j264 = j233 + j263;
        long j265 = j261 - (j263 << 21);
        long j266 = j264 >> 21;
        long j267 = j236 + j266;
        long j268 = j264 - (j266 << 21);
        long j269 = j267 >> 21;
        long j270 = j239 + j269;
        long j271 = j267 - (j269 << 21);
        long j272 = j270 >> 21;
        long j273 = (j238 - (j240 << 21)) + j272;
        long j274 = j270 - (j272 << 21);
        bArr[0] = (byte) j244;
        bArr[1] = (byte) (j244 >> 8);
        bArr[2] = (byte) ((j244 >> 16) | (j247 << 5));
        bArr[3] = (byte) (j247 >> 3);
        bArr[4] = (byte) (j247 >> 11);
        bArr[5] = (byte) ((j247 >> 19) | (j250 << 2));
        bArr[6] = (byte) (j250 >> 6);
        bArr[7] = (byte) ((j250 >> 14) | (j253 << 7));
        bArr[8] = (byte) (j253 >> 1);
        bArr[9] = (byte) (j253 >> 9);
        bArr[10] = (byte) ((j253 >> 17) | (j256 << 4));
        bArr[11] = (byte) (j256 >> 4);
        bArr[12] = (byte) (j256 >> 12);
        bArr[13] = (byte) ((j256 >> 20) | (j259 << 1));
        bArr[14] = (byte) (j259 >> 7);
        bArr[15] = (byte) ((j259 >> 15) | (j262 << 6));
        bArr[16] = (byte) (j262 >> 2);
        bArr[17] = (byte) (j262 >> 10);
        bArr[18] = (byte) ((j262 >> 18) | (j265 << 3));
        bArr[19] = (byte) (j265 >> 5);
        bArr[20] = (byte) (j265 >> 13);
        bArr[21] = (byte) j268;
        bArr[22] = (byte) (j268 >> 8);
        bArr[23] = (byte) ((j268 >> 16) | (j271 << 5));
        bArr[24] = (byte) (j271 >> 3);
        bArr[25] = (byte) (j271 >> 11);
        bArr[26] = (byte) ((j271 >> 19) | (j274 << 2));
        bArr[27] = (byte) (j274 >> 6);
        bArr[28] = (byte) ((j274 >> 14) | (j273 << 7));
        bArr[29] = (byte) (j273 >> 1);
        bArr[30] = (byte) (j273 >> 9);
        bArr[31] = (byte) (j273 >> 17);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void neg(long[] jArr, long[] jArr2) {
        for (int i = 0; i < jArr2.length; i++) {
            jArr[i] = -jArr2[i];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void pow2252m3(long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[10];
        long[] jArr4 = new long[10];
        long[] jArr5 = new long[10];
        Field25519.square(jArr3, jArr2);
        Field25519.square(jArr4, jArr3);
        Field25519.square(jArr4, jArr4);
        Field25519.mult(jArr4, jArr2, jArr4);
        Field25519.mult(jArr3, jArr3, jArr4);
        Field25519.square(jArr3, jArr3);
        Field25519.mult(jArr3, jArr4, jArr3);
        Field25519.square(jArr4, jArr3);
        for (int i = 1; i < 5; i++) {
            Field25519.square(jArr4, jArr4);
        }
        Field25519.mult(jArr3, jArr4, jArr3);
        Field25519.square(jArr4, jArr3);
        for (int i2 = 1; i2 < 10; i2++) {
            Field25519.square(jArr4, jArr4);
        }
        Field25519.mult(jArr4, jArr4, jArr3);
        Field25519.square(jArr5, jArr4);
        for (int i3 = 1; i3 < 20; i3++) {
            Field25519.square(jArr5, jArr5);
        }
        Field25519.mult(jArr4, jArr5, jArr4);
        Field25519.square(jArr4, jArr4);
        for (int i4 = 1; i4 < 10; i4++) {
            Field25519.square(jArr4, jArr4);
        }
        Field25519.mult(jArr3, jArr4, jArr3);
        Field25519.square(jArr4, jArr3);
        for (int i5 = 1; i5 < 50; i5++) {
            Field25519.square(jArr4, jArr4);
        }
        Field25519.mult(jArr4, jArr4, jArr3);
        Field25519.square(jArr5, jArr4);
        for (int i6 = 1; i6 < 100; i6++) {
            Field25519.square(jArr5, jArr5);
        }
        Field25519.mult(jArr4, jArr5, jArr4);
        Field25519.square(jArr4, jArr4);
        for (int i7 = 1; i7 < 50; i7++) {
            Field25519.square(jArr4, jArr4);
        }
        Field25519.mult(jArr3, jArr4, jArr3);
        Field25519.square(jArr3, jArr3);
        Field25519.square(jArr3, jArr3);
        Field25519.mult(jArr, jArr3, jArr2);
    }

    private static void reduce(byte[] bArr) {
        long jLoad3 = load3(bArr, 0) & 2097151;
        long jLoad4 = (load4(bArr, 2) >> 5) & 2097151;
        long jLoad5 = (load3(bArr, 5) >> 2) & 2097151;
        long jLoad6 = (load4(bArr, 7) >> 7) & 2097151;
        long jLoad7 = (load4(bArr, 10) >> 4) & 2097151;
        long jLoad8 = (load3(bArr, 13) >> 1) & 2097151;
        long jLoad9 = (load4(bArr, 15) >> 6) & 2097151;
        long jLoad10 = (load3(bArr, 18) >> 3) & 2097151;
        long jLoad11 = load3(bArr, 21) & 2097151;
        long jLoad12 = (load4(bArr, 23) >> 5) & 2097151;
        long jLoad13 = (load3(bArr, 26) >> 2) & 2097151;
        long jLoad14 = (load4(bArr, 28) >> 7) & 2097151;
        long jLoad15 = (load4(bArr, 31) >> 4) & 2097151;
        long jLoad16 = (load3(bArr, 34) >> 1) & 2097151;
        long jLoad17 = (load4(bArr, 36) >> 6) & 2097151;
        long jLoad18 = (load3(bArr, 39) >> 3) & 2097151;
        long jLoad19 = load3(bArr, 42) & 2097151;
        long jLoad20 = (load4(bArr, 44) >> 5) & 2097151;
        long jLoad21 = (load3(bArr, 47) >> 2) & 2097151;
        long jLoad22 = (load4(bArr, 49) >> 7) & 2097151;
        long jLoad23 = (load4(bArr, 52) >> 4) & 2097151;
        long jLoad24 = (load3(bArr, 55) >> 1) & 2097151;
        long jLoad25 = (load4(bArr, 57) >> 6) & 2097151;
        long jLoad26 = load4(bArr, 60) >> 3;
        long j = (jLoad26 * 666643) + jLoad14;
        long j2 = (jLoad26 * 470296) + jLoad15;
        long j3 = (jLoad26 * 654183) + jLoad16;
        long j4 = jLoad17 - (jLoad26 * 997805);
        long j5 = (jLoad26 * 136657) + jLoad18;
        long j6 = jLoad19 - (jLoad26 * 683901);
        long j7 = (jLoad25 * 666643) + jLoad13;
        long j8 = (jLoad25 * 470296) + j;
        long j9 = (jLoad25 * 654183) + j2;
        long j10 = j3 - (jLoad25 * 997805);
        long j11 = (jLoad25 * 136657) + j4;
        long j12 = j5 - (jLoad25 * 683901);
        long j13 = (jLoad24 * 666643) + jLoad12;
        long j14 = (jLoad24 * 470296) + j7;
        long j15 = (jLoad24 * 654183) + j8;
        long j16 = j9 - (jLoad24 * 997805);
        long j17 = (jLoad24 * 136657) + j10;
        long j18 = j11 - (jLoad24 * 683901);
        long j19 = (jLoad23 * 666643) + jLoad11;
        long j20 = (jLoad23 * 470296) + j13;
        long j21 = (jLoad23 * 654183) + j14;
        long j22 = j15 - (jLoad23 * 997805);
        long j23 = (jLoad23 * 136657) + j16;
        long j24 = j17 - (jLoad23 * 683901);
        long j25 = (jLoad22 * 666643) + jLoad10;
        long j26 = (jLoad22 * 470296) + j19;
        long j27 = (jLoad22 * 654183) + j20;
        long j28 = j21 - (jLoad22 * 997805);
        long j29 = (jLoad22 * 136657) + j22;
        long j30 = j23 - (jLoad22 * 683901);
        long j31 = (jLoad21 * 666643) + jLoad9;
        long j32 = (jLoad21 * 470296) + j25;
        long j33 = (jLoad21 * 654183) + j26;
        long j34 = j27 - (jLoad21 * 997805);
        long j35 = (jLoad21 * 136657) + j28;
        long j36 = j29 - (jLoad21 * 683901);
        long j37 = (j31 + 1048576) >> 21;
        long j38 = j32 + j37;
        long j39 = j31 - (j37 << 21);
        long j40 = (j33 + 1048576) >> 21;
        long j41 = j34 + j40;
        long j42 = j33 - (j40 << 21);
        long j43 = (j35 + 1048576) >> 21;
        long j44 = j36 + j43;
        long j45 = j35 - (j43 << 21);
        long j46 = (j30 + 1048576) >> 21;
        long j47 = j24 + j46;
        long j48 = j30 - (j46 << 21);
        long j49 = (j18 + 1048576) >> 21;
        long j50 = j12 + j49;
        long j51 = j18 - (j49 << 21);
        long j52 = (j6 + 1048576) >> 21;
        long j53 = jLoad20 + j52;
        long j54 = j6 - (j52 << 21);
        long j55 = (j38 + 1048576) >> 21;
        long j56 = j42 + j55;
        long j57 = j38 - (j55 << 21);
        long j58 = (j41 + 1048576) >> 21;
        long j59 = j45 + j58;
        long j60 = j41 - (j58 << 21);
        long j61 = (j44 + 1048576) >> 21;
        long j62 = j48 + j61;
        long j63 = j44 - (j61 << 21);
        long j64 = (j47 + 1048576) >> 21;
        long j65 = j51 + j64;
        long j66 = j47 - (j64 << 21);
        long j67 = (j50 + 1048576) >> 21;
        long j68 = j54 + j67;
        long j69 = j50 - (j67 << 21);
        long j70 = (j53 * 666643) + jLoad8;
        long j71 = (j53 * 470296) + j39;
        long j72 = (j53 * 654183) + j57;
        long j73 = j56 - (j53 * 997805);
        long j74 = (j53 * 136657) + j60;
        long j75 = j59 - (j53 * 683901);
        long j76 = (j68 * 666643) + jLoad7;
        long j77 = (j68 * 470296) + j70;
        long j78 = (j68 * 654183) + j71;
        long j79 = j72 - (j68 * 997805);
        long j80 = (j68 * 136657) + j73;
        long j81 = j74 - (j68 * 683901);
        long j82 = (j69 * 666643) + jLoad6;
        long j83 = (j69 * 470296) + j76;
        long j84 = (j69 * 654183) + j77;
        long j85 = (j69 * 136657) + j79;
        long j86 = j80 - (j69 * 683901);
        long j87 = (j65 * 666643) + jLoad5;
        long j88 = (j65 * 470296) + j82;
        long j89 = (j65 * 654183) + j83;
        long j90 = (j65 * 136657) + (j78 - (j69 * 997805));
        long j91 = (j66 * 666643) + jLoad4;
        long j92 = (j66 * 470296) + j87;
        long j93 = (j66 * 654183) + j88;
        long j94 = j89 - (j66 * 997805);
        long j95 = (j66 * 136657) + (j84 - (j65 * 997805));
        long j96 = j90 - (j66 * 683901);
        long j97 = (j62 * 666643) + jLoad3;
        long j98 = (j62 * 654183) + j92;
        long j99 = (j62 * 136657) + j94;
        long j100 = (j97 + 1048576) >> 21;
        long j101 = (j62 * 470296) + j91 + j100;
        long j102 = j97 - (j100 << 21);
        long j103 = (j98 + 1048576) >> 21;
        long j104 = (j93 - (j62 * 997805)) + j103;
        long j105 = j98 - (j103 << 21);
        long j106 = (j99 + 1048576) >> 21;
        long j107 = (j95 - (j62 * 683901)) + j106;
        long j108 = j99 - (j106 << 21);
        long j109 = (j96 + 1048576) >> 21;
        long j110 = (j85 - (j65 * 683901)) + j109;
        long j111 = j96 - (j109 << 21);
        long j112 = (j86 + 1048576) >> 21;
        long j113 = j81 + j112;
        long j114 = j86 - (j112 << 21);
        long j115 = (j75 + 1048576) >> 21;
        long j116 = j63 + j115;
        long j117 = j75 - (j115 << 21);
        long j118 = (j101 + 1048576) >> 21;
        long j119 = j105 + j118;
        long j120 = j101 - (j118 << 21);
        long j121 = (j104 + 1048576) >> 21;
        long j122 = j108 + j121;
        long j123 = j104 - (j121 << 21);
        long j124 = (j107 + 1048576) >> 21;
        long j125 = j111 + j124;
        long j126 = j107 - (j124 << 21);
        long j127 = (j110 + 1048576) >> 21;
        long j128 = j114 + j127;
        long j129 = j110 - (j127 << 21);
        long j130 = (j113 + 1048576) >> 21;
        long j131 = (j116 + 1048576) >> 21;
        long j132 = (j131 * 666643) + j102;
        long j133 = (j131 * 136657) + j122;
        long j134 = j132 >> 21;
        long j135 = (j131 * 470296) + j120 + j134;
        long j136 = j132 - (j134 << 21);
        long j137 = j135 >> 21;
        long j138 = (j131 * 654183) + j119 + j137;
        long j139 = j135 - (j137 << 21);
        long j140 = j138 >> 21;
        long j141 = (j123 - (j131 * 997805)) + j140;
        long j142 = j138 - (j140 << 21);
        long j143 = j141 >> 21;
        long j144 = j133 + j143;
        long j145 = j141 - (j143 << 21);
        long j146 = j144 >> 21;
        long j147 = (j126 - (j131 * 683901)) + j146;
        long j148 = j144 - (j146 << 21);
        long j149 = j147 >> 21;
        long j150 = j125 + j149;
        long j151 = j147 - (j149 << 21);
        long j152 = j150 >> 21;
        long j153 = j129 + j152;
        long j154 = j150 - (j152 << 21);
        long j155 = j153 >> 21;
        long j156 = j128 + j155;
        long j157 = j153 - (j155 << 21);
        long j158 = j156 >> 21;
        long j159 = (j113 - (j130 << 21)) + j158;
        long j160 = j156 - (j158 << 21);
        long j161 = j159 >> 21;
        long j162 = j117 + j130 + j161;
        long j163 = j159 - (j161 << 21);
        long j164 = j162 >> 21;
        long j165 = (j116 - (j131 << 21)) + j164;
        long j166 = j162 - (j164 << 21);
        long j167 = j165 >> 21;
        long j168 = j165 - (j167 << 21);
        long j169 = (666643 * j167) + j136;
        long j170 = (654183 * j167) + j142;
        long j171 = j145 - (997805 * j167);
        long j172 = (136657 * j167) + j148;
        long j173 = j151 - (j167 * 683901);
        long j174 = j169 >> 21;
        long j175 = (470296 * j167) + j139 + j174;
        long j176 = j169 - (j174 << 21);
        long j177 = j175 >> 21;
        long j178 = j170 + j177;
        long j179 = j175 - (j177 << 21);
        long j180 = j178 >> 21;
        long j181 = j171 + j180;
        long j182 = j178 - (j180 << 21);
        long j183 = j181 >> 21;
        long j184 = j172 + j183;
        long j185 = j181 - (j183 << 21);
        long j186 = j184 >> 21;
        long j187 = j173 + j186;
        long j188 = j184 - (j186 << 21);
        long j189 = j187 >> 21;
        long j190 = j154 + j189;
        long j191 = j187 - (j189 << 21);
        long j192 = j190 >> 21;
        long j193 = j157 + j192;
        long j194 = j190 - (j192 << 21);
        long j195 = j193 >> 21;
        long j196 = j160 + j195;
        long j197 = j193 - (j195 << 21);
        long j198 = j196 >> 21;
        long j199 = j163 + j198;
        long j200 = j196 - (j198 << 21);
        long j201 = j199 >> 21;
        long j202 = j166 + j201;
        long j203 = j199 - (j201 << 21);
        long j204 = j202 >> 21;
        long j205 = j168 + j204;
        long j206 = j202 - (j204 << 21);
        bArr[0] = (byte) j176;
        bArr[1] = (byte) (j176 >> 8);
        bArr[2] = (byte) ((j176 >> 16) | (j179 << 5));
        bArr[3] = (byte) (j179 >> 3);
        bArr[4] = (byte) (j179 >> 11);
        bArr[5] = (byte) ((j179 >> 19) | (j182 << 2));
        bArr[6] = (byte) (j182 >> 6);
        bArr[7] = (byte) ((j182 >> 14) | (j185 << 7));
        bArr[8] = (byte) (j185 >> 1);
        bArr[9] = (byte) (j185 >> 9);
        bArr[10] = (byte) ((j185 >> 17) | (j188 << 4));
        bArr[11] = (byte) (j188 >> 4);
        bArr[12] = (byte) (j188 >> 12);
        bArr[13] = (byte) ((j188 >> 20) | (j191 << 1));
        bArr[14] = (byte) (j191 >> 7);
        bArr[15] = (byte) ((j191 >> 15) | (j194 << 6));
        bArr[16] = (byte) (j194 >> 2);
        bArr[17] = (byte) (j194 >> 10);
        bArr[18] = (byte) ((j194 >> 18) | (j197 << 3));
        bArr[19] = (byte) (j197 >> 5);
        bArr[20] = (byte) (j197 >> 13);
        bArr[21] = (byte) j200;
        bArr[22] = (byte) (j200 >> 8);
        bArr[23] = (byte) ((j200 >> 16) | (j203 << 5));
        bArr[24] = (byte) (j203 >> 3);
        bArr[25] = (byte) (j203 >> 11);
        bArr[26] = (byte) ((j203 >> 19) | (j206 << 2));
        bArr[27] = (byte) (j206 >> 6);
        bArr[28] = (byte) ((j206 >> 14) | (j205 << 7));
        bArr[29] = (byte) (j205 >> 1);
        bArr[30] = (byte) (j205 >> 9);
        bArr[31] = (byte) (j205 >> 17);
    }

    private static XYZ scalarMultWithBase(byte[] bArr) {
        int i;
        byte[] bArr2 = new byte[64];
        int i2 = 0;
        while (true) {
            if (i2 >= 32) {
                break;
            }
            int i3 = i2 * 2;
            bArr2[i3] = (byte) (bArr[i2] & 15);
            bArr2[i3 + 1] = (byte) (((bArr[i2] & 255) >> 4) & 15);
            i2++;
        }
        int i4 = 0;
        int i5 = 0;
        while (i4 < 63) {
            byte b = (byte) (bArr2[i4] + i5);
            bArr2[i4] = b;
            int i6 = (b + 8) >> 4;
            bArr2[i4] = (byte) (b - (i6 << 4));
            i4++;
            i5 = i6;
        }
        bArr2[63] = (byte) (bArr2[63] + i5);
        PartialXYZT partialXYZT = new PartialXYZT(NEUTRAL);
        XYZT xyzt = new XYZT();
        for (i = 1; i < 64; i += 2) {
            CachedXYT cachedXYT = new CachedXYT(CACHED_NEUTRAL);
            select(cachedXYT, i / 2, bArr2[i]);
            add(partialXYZT, XYZT.fromPartialXYZT(xyzt, partialXYZT), cachedXYT);
        }
        XYZ xyz = new XYZ();
        doubleXYZ(partialXYZT, XYZ.fromPartialXYZT(xyz, partialXYZT));
        doubleXYZ(partialXYZT, XYZ.fromPartialXYZT(xyz, partialXYZT));
        doubleXYZ(partialXYZT, XYZ.fromPartialXYZT(xyz, partialXYZT));
        doubleXYZ(partialXYZT, XYZ.fromPartialXYZT(xyz, partialXYZT));
        for (int i7 = 0; i7 < 64; i7 += 2) {
            CachedXYT cachedXYT2 = new CachedXYT(CACHED_NEUTRAL);
            select(cachedXYT2, i7 / 2, bArr2[i7]);
            add(partialXYZT, XYZT.fromPartialXYZT(xyzt, partialXYZT), cachedXYT2);
        }
        XYZ xyz2 = new XYZ(partialXYZT);
        if (xyz2.isOnCurve()) {
            return xyz2;
        }
        throw new IllegalStateException("arithmetic error in scalar multiplication");
    }

    public static byte[] scalarMultWithBaseToBytes(byte[] bArr) {
        return scalarMultWithBase(bArr).toBytes();
    }

    private static void select(CachedXYT cachedXYT, int i, byte b) {
        int i2 = (b & 255) >> 7;
        int i3 = b - (((-i2) & b) << 1);
        CachedXYT[][] cachedXYTArr = Ed25519Constants.B_TABLE;
        cachedXYT.copyConditional(cachedXYTArr[i][0], eq(i3, 1));
        cachedXYT.copyConditional(cachedXYTArr[i][1], eq(i3, 2));
        cachedXYT.copyConditional(cachedXYTArr[i][2], eq(i3, 3));
        cachedXYT.copyConditional(cachedXYTArr[i][3], eq(i3, 4));
        cachedXYT.copyConditional(cachedXYTArr[i][4], eq(i3, 5));
        cachedXYT.copyConditional(cachedXYTArr[i][5], eq(i3, 6));
        cachedXYT.copyConditional(cachedXYTArr[i][6], eq(i3, 7));
        cachedXYT.copyConditional(cachedXYTArr[i][7], eq(i3, 8));
        long[] jArrCopyOf = Arrays.copyOf(cachedXYT.yMinusX, 10);
        long[] jArrCopyOf2 = Arrays.copyOf(cachedXYT.yPlusX, 10);
        long[] jArrCopyOf3 = Arrays.copyOf(cachedXYT.t2d, 10);
        neg(jArrCopyOf3, jArrCopyOf3);
        cachedXYT.copyConditional(new CachedXYT(jArrCopyOf, jArrCopyOf2, jArrCopyOf3), i2);
    }

    public static byte[] sign(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length);
        MessageDigest engineFactory = EngineFactory.MESSAGE_DIGEST.getInstance("SHA-512");
        engineFactory.update(bArr3, 32, 32);
        engineFactory.update(bArrCopyOfRange);
        byte[] bArrDigest = engineFactory.digest();
        reduce(bArrDigest);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(scalarMultWithBase(bArrDigest).toBytes(), 0, 32);
        engineFactory.reset();
        engineFactory.update(bArrCopyOfRange2);
        engineFactory.update(bArr2);
        engineFactory.update(bArrCopyOfRange);
        byte[] bArrDigest2 = engineFactory.digest();
        reduce(bArrDigest2);
        byte[] bArr4 = new byte[32];
        mulAdd(bArr4, bArrDigest2, bArr3, bArrDigest);
        return Bytes.concat(bArrCopyOfRange2, bArr4);
    }

    private static byte[] slide(byte[] bArr) {
        int i;
        byte[] bArr2 = new byte[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
        for (int i2 = 0; i2 < 256; i2++) {
            bArr2[i2] = (byte) (1 & ((bArr[i2 >> 3] & 255) >> (i2 & 7)));
        }
        for (int i3 = 0; i3 < 256; i3++) {
            if (bArr2[i3] != 0) {
                for (int i4 = 1; i4 <= 6 && (i = i3 + i4) < 256; i4++) {
                    byte b = bArr2[i];
                    if (b != 0) {
                        byte b2 = bArr2[i3];
                        if ((b << i4) + b2 > 15) {
                            if (b2 - (b << i4) < -15) {
                                break;
                            }
                            bArr2[i3] = (byte) (b2 - (b << i4));
                            while (i < 256) {
                                if (bArr2[i] == 0) {
                                    bArr2[i] = 1;
                                    break;
                                }
                                bArr2[i] = 0;
                                i++;
                            }
                        } else {
                            bArr2[i3] = (byte) (b2 + (b << i4));
                            bArr2[i] = 0;
                        }
                    }
                }
            }
        }
        return bArr2;
    }

    private static void sub(PartialXYZT partialXYZT, XYZT xyzt, CachedXYT cachedXYT) {
        long[] jArr = new long[10];
        long[] jArr2 = partialXYZT.xyz.x;
        XYZ xyz = xyzt.xyz;
        Field25519.sum(jArr2, xyz.y, xyz.x);
        long[] jArr3 = partialXYZT.xyz.y;
        XYZ xyz2 = xyzt.xyz;
        Field25519.sub(jArr3, xyz2.y, xyz2.x);
        long[] jArr4 = partialXYZT.xyz.y;
        Field25519.mult(jArr4, jArr4, cachedXYT.yPlusX);
        XYZ xyz3 = partialXYZT.xyz;
        Field25519.mult(xyz3.z, xyz3.x, cachedXYT.yMinusX);
        Field25519.mult(partialXYZT.t, xyzt.t, cachedXYT.t2d);
        cachedXYT.multByZ(partialXYZT.xyz.x, xyzt.xyz.z);
        long[] jArr5 = partialXYZT.xyz.x;
        Field25519.sum(jArr, jArr5, jArr5);
        XYZ xyz4 = partialXYZT.xyz;
        Field25519.sub(xyz4.x, xyz4.z, xyz4.y);
        XYZ xyz5 = partialXYZT.xyz;
        long[] jArr6 = xyz5.y;
        Field25519.sum(jArr6, xyz5.z, jArr6);
        Field25519.sub(partialXYZT.xyz.z, jArr, partialXYZT.t);
        long[] jArr7 = partialXYZT.t;
        Field25519.sum(jArr7, jArr, jArr7);
    }

    public static boolean verify(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr2.length != 64) {
            return false;
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, 32, 64);
        if (!isSmallerThanGroupOrder(bArrCopyOfRange)) {
            return false;
        }
        MessageDigest engineFactory = EngineFactory.MESSAGE_DIGEST.getInstance("SHA-512");
        engineFactory.update(bArr2, 0, 32);
        engineFactory.update(bArr3);
        engineFactory.update(bArr);
        byte[] bArrDigest = engineFactory.digest();
        reduce(bArrDigest);
        byte[] bytes = doubleScalarMultVarTime(bArrDigest, XYZT.fromBytesNegateVarTime(bArr3), bArrCopyOfRange).toBytes();
        for (int i = 0; i < 32; i++) {
            if (bytes[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }
}
