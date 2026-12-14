package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class ZP2 {
    public static final C3208br2 a = new C3208br2(SK2.T);

    public static void a(byte[] bArr, int i, int i2, double d) {
        for (int i3 = 0; i3 < i2; i3++) {
            double d2 = i3;
            double d3 = ((6.283185307179586d * d) * d2) / ((double) 24000);
            int i4 = AbstractC9316yf3.i((int) ((((Math.sin(d3 * 2.0d) * 0.25d) + Math.sin(d3)) / 1.25d) * (0.5d - (Math.cos((d2 / ((double) i2)) * 6.283185307179586d) * 0.5d)) * 0.16d * ((double) 32767)), -32768, 32767);
            int i5 = (i + i3) * 2;
            bArr[i5] = (byte) (i4 & 255);
            bArr[i5 + 1] = (byte) ((i4 >> 8) & 255);
        }
    }
}
