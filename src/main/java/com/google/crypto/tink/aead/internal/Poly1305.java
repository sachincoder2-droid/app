package com.google.crypto.tink.aead.internal;

import com.google.crypto.tink.subtle.Bytes;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class Poly1305 {
    public static final int MAC_KEY_SIZE_IN_BYTES = 32;
    public static final int MAC_TAG_SIZE_IN_BYTES = 16;

    private Poly1305() {
    }

    public static byte[] computeMac(byte[] bArr, byte[] bArr2) {
        if (bArr.length != 32) {
            throw new IllegalArgumentException("The key length in bytes must be 32.");
        }
        int i = 0;
        long jLoad26 = load26(bArr, 0, 0) & 67108863;
        int i2 = 3;
        long jLoad27 = load26(bArr, 3, 2) & 67108611;
        long jLoad28 = load26(bArr, 6, 4) & 67092735;
        long jLoad29 = load26(bArr, 9, 6) & 66076671;
        long jLoad210 = load26(bArr, 12, 8) & 1048575;
        long j = jLoad27 * 5;
        long j2 = jLoad28 * 5;
        long j3 = jLoad29 * 5;
        long j4 = jLoad210 * 5;
        byte[] bArr3 = new byte[17];
        long j5 = 0;
        int i3 = 0;
        long j6 = 0;
        long j7 = 0;
        long j8 = 0;
        long j9 = 0;
        while (i3 < bArr2.length) {
            copyBlockSize(bArr3, bArr2, i3);
            long jLoad211 = j9 + load26(bArr3, i, i);
            long jLoad212 = j5 + load26(bArr3, i2, 2);
            long jLoad213 = j6 + load26(bArr3, 6, 4);
            long jLoad214 = j7 + load26(bArr3, 9, 6);
            long jLoad215 = j8 + (load26(bArr3, 12, 8) | ((long) (bArr3[16] << 24)));
            long j10 = (jLoad215 * j) + (jLoad214 * j2) + (jLoad213 * j3) + (jLoad212 * j4) + (jLoad211 * jLoad26);
            long j11 = (jLoad215 * j2) + (jLoad214 * j3) + (jLoad213 * j4) + (jLoad212 * jLoad26) + (jLoad211 * jLoad27);
            long j12 = (jLoad215 * j3) + (jLoad214 * j4) + (jLoad213 * jLoad26) + (jLoad212 * jLoad27) + (jLoad211 * jLoad28);
            long j13 = (jLoad215 * j4) + (jLoad214 * jLoad26) + (jLoad213 * jLoad27) + (jLoad212 * jLoad28) + (jLoad211 * jLoad29);
            long j14 = jLoad214 * jLoad27;
            long j15 = jLoad215 * jLoad26;
            long j16 = j11 + (j10 >> 26);
            long j17 = j12 + (j16 >> 26);
            long j18 = j13 + (j17 >> 26);
            long j19 = j15 + j14 + (jLoad213 * jLoad28) + (jLoad212 * jLoad29) + (jLoad211 * jLoad210) + (j18 >> 26);
            long j20 = j19 >> 26;
            j8 = j19 & 67108863;
            long j21 = (j20 * 5) + (j10 & 67108863);
            i3 += 16;
            j6 = j17 & 67108863;
            j7 = j18 & 67108863;
            i2 = 3;
            j9 = j21 & 67108863;
            j5 = (j16 & 67108863) + (j21 >> 26);
            i = 0;
        }
        long j22 = j6 + (j5 >> 26);
        long j23 = j22 & 67108863;
        long j24 = j7 + (j22 >> 26);
        long j25 = j24 & 67108863;
        long j26 = j8 + (j24 >> 26);
        long j27 = j26 & 67108863;
        long j28 = ((j26 >> 26) * 5) + j9;
        long j29 = j28 >> 26;
        long j30 = j28 & 67108863;
        long j31 = (j5 & 67108863) + j29;
        long j32 = j30 + 5;
        long j33 = j32 & 67108863;
        long j34 = j31 + (j32 >> 26);
        long j35 = j23 + (j34 >> 26);
        long j36 = j25 + (j35 >> 26);
        long j37 = (j27 + (j36 >> 26)) - 67108864;
        long j38 = j37 >> 63;
        long j39 = j30 & j38;
        long j40 = j31 & j38;
        long j41 = j23 & j38;
        long j42 = j25 & j38;
        long j43 = j27 & j38;
        long j44 = ~j38;
        long j45 = j40 | (j34 & 67108863 & j44);
        long j46 = j41 | (j35 & 67108863 & j44);
        long j47 = j42 | (j36 & 67108863 & j44);
        long j48 = (j39 | (j33 & j44) | (j45 << 26)) & 4294967295L;
        long j49 = ((j45 >> 6) | (j46 << 20)) & 4294967295L;
        long j50 = ((j46 >> 12) | (j47 << 14)) & 4294967295L;
        long j51 = ((j47 >> 18) | (((j37 & j44) | j43) << 8)) & 4294967295L;
        long jLoad32 = j48 + load32(bArr, 16);
        long j52 = jLoad32 & 4294967295L;
        long jLoad33 = j49 + load32(bArr, 20) + (jLoad32 >> 32);
        long j53 = jLoad33 & 4294967295L;
        long jLoad34 = j50 + load32(bArr, 24) + (jLoad33 >> 32);
        long j54 = jLoad34 & 4294967295L;
        long jLoad35 = (j51 + load32(bArr, 28) + (jLoad34 >> 32)) & 4294967295L;
        byte[] bArr4 = new byte[16];
        toByteArray(bArr4, j52, 0);
        toByteArray(bArr4, j53, 4);
        toByteArray(bArr4, j54, 8);
        toByteArray(bArr4, jLoad35, 12);
        return bArr4;
    }

    private static void copyBlockSize(byte[] bArr, byte[] bArr2, int i) {
        int iMin = Math.min(16, bArr2.length - i);
        System.arraycopy(bArr2, i, bArr, 0, iMin);
        bArr[iMin] = 1;
        if (iMin != 16) {
            Arrays.fill(bArr, iMin + 1, bArr.length, (byte) 0);
        }
    }

    private static long load26(byte[] bArr, int i, int i2) {
        return (load32(bArr, i) >> i2) & 67108863;
    }

    private static long load32(byte[] bArr, int i) {
        return ((long) (((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16))) & 4294967295L;
    }

    private static void toByteArray(byte[] bArr, long j, int i) {
        int i2 = 0;
        while (i2 < 4) {
            bArr[i + i2] = (byte) (255 & j);
            i2++;
            j >>= 8;
        }
    }

    public static void verifyMac(byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (!Bytes.equal(computeMac(bArr, bArr2), bArr3)) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }
}
