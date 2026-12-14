package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class GM {
    public static final float[] a;
    public static final float[] b;
    public static final C4448gV1 c;
    public static final C4448gV1 d;
    public static final C4448gV1 e;
    public static final C4448gV1 f;
    public static final C4448gV1 g;
    public static final C4448gV1 h;
    public static final C4448gV1 i;
    public static final C4448gV1 j;
    public static final C4448gV1 k;
    public static final C4448gV1 l;
    public static final C4448gV1 m;
    public static final C4448gV1 n;
    public static final C4448gV1 o;
    public static final C4448gV1 p;
    public static final FH0 q;
    public static final FH0 r;
    public static final C4448gV1 s;
    public static final C7219qq1 t;
    public static final CM[] u;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        a = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        b = fArr2;
        AE2 ae2 = new AE2(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        AE2 ae3 = new AE2(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        C7926tU2 c7926tU2 = AbstractC4321g13.d;
        C4448gV1 c4448gV1 = new C4448gV1("sRGB IEC61966-2.1", fArr, c7926tU2, ae2, 0);
        c = c4448gV1;
        C4448gV1 c4448gV2 = new C4448gV1("sRGB IEC61966-2.1 (Linear)", fArr, c7926tU2, 1.0d, 0.0f, 1.0f, 1);
        d = c4448gV2;
        C4448gV1 c4448gV3 = new C4448gV1("scRGB-nl IEC 61966-2-2:2003", fArr, c7926tU2, null, new C5407k5(4), new C5407k5(5), -0.799f, 2.399f, ae2, 2);
        e = c4448gV3;
        C4448gV1 c4448gV4 = new C4448gV1("scRGB IEC 61966-2-2:2003", fArr, c7926tU2, 1.0d, -0.5f, 7.499f, 3);
        f = c4448gV4;
        C4448gV1 c4448gV5 = new C4448gV1("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, c7926tU2, new AE2(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 4);
        g = c4448gV5;
        C4448gV1 c4448gV6 = new C4448gV1("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, c7926tU2, new AE2(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d), 5);
        h = c4448gV6;
        C4448gV1 c4448gV7 = new C4448gV1("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new C7926tU2(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        i = c4448gV7;
        C4448gV1 c4448gV8 = new C4448gV1("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, c7926tU2, ae2, 7);
        j = c4448gV8;
        C4448gV1 c4448gV9 = new C4448gV1("NTSC (1953)", fArr2, AbstractC4321g13.a, new AE2(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 8);
        k = c4448gV9;
        C4448gV1 c4448gV10 = new C4448gV1("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, c7926tU2, new AE2(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 9);
        l = c4448gV10;
        C4448gV1 c4448gV11 = new C4448gV1("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, c7926tU2, 2.2d, 0.0f, 1.0f, 10);
        m = c4448gV11;
        C4448gV1 c4448gV12 = new C4448gV1("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, AbstractC4321g13.b, new AE2(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d), 11);
        n = c4448gV12;
        C7926tU2 c7926tU3 = AbstractC4321g13.c;
        C4448gV1 c4448gV13 = new C4448gV1("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, c7926tU3, 1.0d, -65504.0f, 65504.0f, 12);
        o = c4448gV13;
        C4448gV1 c4448gV14 = new C4448gV1("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, c7926tU3, 1.0d, -65504.0f, 65504.0f, 13);
        p = c4448gV14;
        FH0 fh0 = new FH0(14, 1, AbstractC9231yM.b, "Generic XYZ");
        q = fh0;
        long j2 = AbstractC9231yM.c;
        FH0 fh1 = new FH0(15, 0, j2, "Generic L*a*b*");
        r = fh1;
        C4448gV1 c4448gV15 = new C4448gV1("None", fArr, c7926tU2, ae3, 16);
        s = c4448gV15;
        C7219qq1 c7219qq1 = new C7219qq1(j2, 17, "Oklab");
        t = c7219qq1;
        u = new CM[]{c4448gV1, c4448gV2, c4448gV3, c4448gV4, c4448gV5, c4448gV6, c4448gV7, c4448gV8, c4448gV9, c4448gV10, c4448gV11, c4448gV12, c4448gV13, c4448gV14, fh0, fh1, c4448gV15, c7219qq1};
    }
}
