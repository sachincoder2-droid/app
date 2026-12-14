package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.Image;
import android.os.SystemClock;
import android.os.Trace;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class ZM1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZM1(InterfaceC6289nN0 interfaceC6289nN0, Context context, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, C5124j2 c5124j2, KZ0 kz0, InterfaceC6123mk1 interfaceC6123mk4) {
        super(1);
        this.Q = interfaceC6289nN0;
        this.R = context;
        this.S = c3639dU;
        this.T = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
        this.V = interfaceC6123mk3;
        this.X = c5124j2;
        this.Y = kz0;
        this.W = interfaceC6123mk4;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0196 A[Catch: all -> 0x00fe, TRY_LEAVE, TryCatch #18 {all -> 0x00fe, blocks: (B:31:0x0087, B:32:0x008c, B:42:0x00ac, B:43:0x00ad, B:44:0x00b3, B:46:0x00bb, B:49:0x00c7, B:63:0x00fa, B:72:0x0117, B:97:0x017f, B:103:0x0196, B:136:0x020d, B:133:0x01fd, B:140:0x0218, B:141:0x021a, B:143:0x021e, B:144:0x021f, B:147:0x0233, B:148:0x0234, B:137:0x0212, B:138:0x0215, B:101:0x0192, B:102:0x0195, B:100:0x018d, B:70:0x0113, B:71:0x0116, B:68:0x010b, B:215:0x0333, B:167:0x0264, B:169:0x026d, B:195:0x02db, B:197:0x02e1, B:198:0x02e4, B:200:0x02ec, B:201:0x02f7, B:203:0x02fd, B:204:0x030a, B:209:0x0315, B:171:0x0275, B:172:0x0277, B:194:0x02da, B:210:0x0321, B:211:0x0322, B:219:0x033b, B:220:0x033e, B:221:0x033f, B:222:0x0340, B:52:0x00cf, B:54:0x00d6, B:59:0x00e7, B:61:0x00ee, B:67:0x0101, B:33:0x008d, B:35:0x0093, B:36:0x0096, B:41:0x00a7, B:75:0x0125, B:78:0x0133, B:80:0x0140, B:82:0x014c, B:84:0x0154, B:99:0x0183, B:149:0x0235, B:152:0x023c, B:154:0x0244, B:156:0x024a, B:162:0x0256, B:214:0x0329, B:142:0x021b, B:173:0x0278, B:175:0x0283, B:177:0x0291, B:179:0x0297, B:182:0x029e, B:183:0x02a2, B:185:0x02aa, B:187:0x02b6, B:189:0x02bc, B:192:0x02cc, B:191:0x02c4, B:193:0x02d0, B:105:0x019c, B:108:0x01a6, B:116:0x01cf, B:135:0x0201), top: B:266:0x0087, inners: #0, #1, #2, #3, #7, #9, #14, #15 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:111:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:113:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:115:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:127:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:129:0x01f2 A[LOOP:2: B:108:0x01a6->B:129:0x01f2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:132:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:139:0x0216  */
    /* JADX WARN: Code duplicated, block: B:245:0x019c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:251:0x021b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x0125 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:0x01fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:273:0x01fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:275:0x017f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x017f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0130  */
    /* JADX WARN: Code duplicated, block: B:80:0x0140 A[Catch: all -> 0x0165, Exception -> 0x0167, TryCatch #13 {Exception -> 0x0167, blocks: (B:75:0x0125, B:78:0x0133, B:80:0x0140, B:82:0x014c, B:84:0x0154), top: B:258:0x0125, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x014c A[Catch: all -> 0x0165, Exception -> 0x0167, TryCatch #13 {Exception -> 0x0167, blocks: (B:75:0x0125, B:78:0x0133, B:80:0x0140, B:82:0x014c, B:84:0x0154), top: B:258:0x0125, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0154 A[Catch: all -> 0x0165, Exception -> 0x0167, TRY_LEAVE, TryCatch #13 {Exception -> 0x0167, blocks: (B:75:0x0125, B:78:0x0133, B:80:0x0140, B:82:0x014c, B:84:0x0154), top: B:258:0x0125, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0172  */
    /* JADX WARN: Code duplicated, block: B:96:0x0176 A[LOOP:4: B:78:0x0133->B:96:0x0176, LOOP_END] */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        boolean zV;
        C5319jk1 c5319jk1;
        boolean z;
        char c;
        Object[] objArr;
        long[] jArr;
        int length;
        int i;
        int i2;
        long j;
        long[] jArr2;
        int i3;
        int i4;
        int i5;
        C5319jk1 c5319jk2;
        Object[] objArr2;
        long[] jArr3;
        int length2;
        int i6;
        long j2;
        int i7;
        long j3;
        int i8;
        boolean z2;
        switch (this.P) {
            case 0:
                Context context = (Context) obj;
                final WK1 wk1 = new WK1(context);
                final ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                I53 i53 = (I53) C4771hh1.c().a(I53.class);
                i53.getClass();
                final Y63 y63 = new Y63((Mb3) i53.a.s(Y63.U), (Executor) i53.b.a.get(), Ji3.e(true != I03.c() ? "play-services-mlkit-barcode-scanning" : "barcode-scanning"));
                final RunnableC6784pD runnableC6784pDB = C6014mL1.b(context);
                final C3639dU c3639dU = (C3639dU) ((WU) this.S);
                final KZ0 kz0 = (KZ0) ((InterfaceC0035Ai0) this.Y);
                final InterfaceC6289nN0 interfaceC6289nN0 = (InterfaceC6289nN0) this.Q;
                final Context context2 = (Context) this.R;
                final InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.T;
                final InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) this.U;
                final InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) this.V;
                final C5124j2 c5124j2 = (C5124j2) this.X;
                final InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) this.W;
                runnableC6784pDB.a(new Runnable() { // from class: XM1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C6014mL1 c6014mL1 = (C6014mL1) runnableC6784pDB.get();
                        HK1 hk1D = new C8849ww0(1).d();
                        hk1D.E(wk1.getSurfaceProvider());
                        C7575sA c7575sA = new C7575sA(1);
                        c7575sA.e();
                        C6170mw0 c6170mw0C = c7575sA.c();
                        final Y63 y64 = (Y63) y63;
                        final C3639dU c3639dU2 = (C3639dU) c3639dU;
                        final KZ0 kz1 = (KZ0) kz0;
                        final Context context3 = context2;
                        final InterfaceC6123mk1 interfaceC6123mk5 = interfaceC6123mk1;
                        final InterfaceC6123mk1 interfaceC6123mk6 = interfaceC6123mk2;
                        final InterfaceC6123mk1 interfaceC6123mk7 = interfaceC6123mk3;
                        final C5124j2 c5124j3 = c5124j2;
                        final InterfaceC6123mk1 interfaceC6123mk8 = interfaceC6123mk4;
                        c6170mw0C.F(executorServiceNewSingleThreadExecutor, new InterfaceC5098iw0() { // from class: YM1
                            /* JADX WARN: Code duplicated, block: B:115:0x0231 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                            /* JADX WARN: Code duplicated, block: B:52:0x016b  */
                            /* JADX WARN: Code duplicated, block: B:53:0x0172  */
                            /* JADX WARN: Code duplicated, block: B:58:0x01a1  */
                            /* JADX WARN: Code duplicated, block: B:60:0x01a5  */
                            /* JADX WARN: Code duplicated, block: B:62:0x01aa  */
                            /* JADX WARN: Code duplicated, block: B:64:0x01ae  */
                            /* JADX WARN: Code duplicated, block: B:66:0x01b2  */
                            /* JADX WARN: Code duplicated, block: B:67:0x01b5  */
                            /* JADX WARN: Code duplicated, block: B:68:0x01b8  */
                            /* JADX WARN: Code duplicated, block: B:69:0x01bb  */
                            /* JADX WARN: Code duplicated, block: B:70:0x01be  */
                            /* JADX WARN: Code duplicated, block: B:71:0x01c1  */
                            /* JADX WARN: Code duplicated, block: B:74:0x0213  */
                            /* JADX WARN: Code duplicated, block: B:75:0x021a  */
                            /* JADX WARN: Code duplicated, block: B:81:0x0239 A[Catch: all -> 0x0248, TRY_LEAVE, TryCatch #1 {, blocks: (B:79:0x0231, B:81:0x0239, B:86:0x024b, B:88:0x0251, B:90:0x0255, B:93:0x026a), top: B:115:0x0231 }] */
                            /* JADX WARN: Code duplicated, block: B:86:0x024b A[Catch: all -> 0x0248, TRY_ENTER, TryCatch #1 {, blocks: (B:79:0x0231, B:81:0x0239, B:86:0x024b, B:88:0x0251, B:90:0x0255, B:93:0x026a), top: B:115:0x0231 }] */
                            /* JADX WARN: Code duplicated, block: B:88:0x0251 A[Catch: all -> 0x0248, TryCatch #1 {, blocks: (B:79:0x0231, B:81:0x0239, B:86:0x024b, B:88:0x0251, B:90:0x0255, B:93:0x026a), top: B:115:0x0231 }] */
                            /* JADX WARN: Code duplicated, block: B:93:0x026a A[Catch: all -> 0x0248, TRY_ENTER, TRY_LEAVE, TryCatch #1 {, blocks: (B:79:0x0231, B:81:0x0239, B:86:0x024b, B:88:0x0251, B:90:0x0255, B:93:0x026a), top: B:115:0x0231 }] */
                            @Override // defpackage.InterfaceC5098iw0
                            public final void c(D52 d52) throws Exception {
                                final NA0 na0;
                                int iLimit;
                                C3682dd3 c3682dd3;
                                EnumC4093f93 enumC4093f93;
                                long jElapsedRealtime;
                                HashMap map;
                                InterfaceC0035Ai0 interfaceC0035Ai0;
                                InterfaceC2033To interfaceC2033To;
                                WU wu;
                                final Y63 y65;
                                C8795wi3 c8795wi3J;
                                E83 e83;
                                C8795wi3 c8795wi3;
                                String strA;
                                Bitmap bitmapCreateBitmap;
                                InterfaceC2033To interfaceC2033To2 = y64;
                                Context context4 = context3;
                                WU wu2 = c3639dU2;
                                InterfaceC6123mk1 interfaceC6123mk9 = interfaceC6123mk5;
                                InterfaceC6123mk1 interfaceC6123mk10 = interfaceC6123mk6;
                                InterfaceC6123mk1 interfaceC6123mk11 = interfaceC6123mk7;
                                C5124j2 c5124j4 = c5124j3;
                                InterfaceC0035Ai0 interfaceC0035Ai1 = kz1;
                                InterfaceC6123mk1 interfaceC6123mk12 = interfaceC6123mk8;
                                Image imageL = d52.P.L();
                                if (imageL == null) {
                                    d52.close();
                                    return;
                                }
                                int iB = d52.S.b();
                                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                                NA0.b(iB);
                                Je3.c("Only JPEG and YUV_420_888 are supported now", imageL.getFormat() == 256 || imageL.getFormat() == 35);
                                Image.Plane[] planes = imageL.getPlanes();
                                if (imageL.getFormat() == 256) {
                                    int iLimit2 = imageL.getPlanes()[0].getBuffer().limit();
                                    Je3.c("Only JPEG is supported now", imageL.getFormat() == 256);
                                    Image.Plane[] planes2 = imageL.getPlanes();
                                    if (planes2 == null || planes2.length != 1) {
                                        throw new IllegalArgumentException("Unexpected image format, JPEG should have exactly 1 image plane");
                                    }
                                    ByteBuffer buffer = planes2[0].getBuffer();
                                    buffer.rewind();
                                    int iRemaining = buffer.remaining();
                                    byte[] bArr = new byte[iRemaining];
                                    buffer.get(bArr);
                                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, iRemaining);
                                    int width = bitmapDecodeByteArray.getWidth();
                                    int height = bitmapDecodeByteArray.getHeight();
                                    if (iB == 0) {
                                        bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, width, height);
                                    } else {
                                        Matrix matrix = new Matrix();
                                        matrix.postRotate(iB);
                                        bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, width, height, matrix, true);
                                    }
                                    na0 = new NA0(bitmapCreateBitmap);
                                    iLimit = iLimit2;
                                } else {
                                    interfaceC6123mk11 = interfaceC6123mk11;
                                    for (Image.Plane plane : planes) {
                                        if (plane.getBuffer() != null) {
                                            plane.getBuffer().rewind();
                                        }
                                    }
                                    na0 = new NA0(imageL, imageL.getWidth(), imageL.getHeight(), iB);
                                    iLimit = (imageL.getPlanes()[0].getBuffer().limit() * 3) / 2;
                                }
                                int format = imageL.getFormat();
                                int height2 = imageL.getHeight();
                                int width2 = imageL.getWidth();
                                synchronized (AbstractC7163qd3.class) {
                                    byte b = (byte) (((byte) 1) | 2);
                                    if (b != 3) {
                                        StringBuilder sb = new StringBuilder();
                                        if ((b & 1) == 0) {
                                            sb.append(" enableFirelog");
                                        }
                                        if ((b & 2) == 0) {
                                            sb.append(" firelogEventType");
                                        }
                                        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
                                    }
                                    Qc3 qc3 = new Qc3();
                                    synchronized (AbstractC7163qd3.class) {
                                        try {
                                            if (AbstractC7163qd3.a == null) {
                                                AbstractC7163qd3.a = new C6627od3(0);
                                            }
                                            c3682dd3 = (C3682dd3) AbstractC7163qd3.a.s(qc3);
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                    long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                                    enumC4093f93 = EnumC4093f93.INPUT_IMAGE_CONSTRUCTION;
                                    c3682dd3.getClass();
                                    jElapsedRealtime = SystemClock.elapsedRealtime();
                                    map = c3682dd3.i;
                                    if (map.get(enumC4093f93) == null) {
                                        interfaceC0035Ai0 = interfaceC0035Ai1;
                                        interfaceC2033To = interfaceC2033To2;
                                        wu = wu2;
                                        if (jElapsedRealtime - ((Long) map.get(enumC4093f93)).longValue() > TimeUnit.SECONDS.toMillis(30L)) {
                                        }
                                        y65 = (Y63) interfaceC2033To;
                                        synchronized (y65) {
                                            if (y65.O.get()) {
                                                c8795wi3J = W83.j(new C5038ih1("This detector is already closed!", 14));
                                            } else if (na0.c >= 32 || na0.d < 32) {
                                                c8795wi3J = W83.j(new C5038ih1("InputImage width and height should be at least 32!", 3));
                                            } else {
                                                c8795wi3J = y65.P.a(y65.R, new Callable() { // from class: oZ2
                                                    @Override // java.util.concurrent.Callable
                                                    public final Object call() {
                                                        Hc3 hc3;
                                                        NA0 na1 = na0;
                                                        AbstractC5573kh1 abstractC5573kh1 = y65;
                                                        abstractC5573kh1.getClass();
                                                        HashMap map2 = Hc3.T;
                                                        C8770wd3.h0();
                                                        int i9 = AbstractC8234ud3.a;
                                                        C8770wd3.h0();
                                                        if (Boolean.parseBoolean("")) {
                                                            HashMap map3 = Hc3.T;
                                                            if (map3.get("detectorTaskWithResource#run") == null) {
                                                                map3.put("detectorTaskWithResource#run", new Hc3("detectorTaskWithResource#run"));
                                                            }
                                                            hc3 = (Hc3) map3.get("detectorTaskWithResource#run");
                                                        } else {
                                                            hc3 = Ec3.U;
                                                        }
                                                        hc3.c();
                                                        try {
                                                            List listB = abstractC5573kh1.P.b(na1);
                                                            hc3.close();
                                                            return listB;
                                                        } catch (Throwable th2) {
                                                            try {
                                                                hc3.close();
                                                            } catch (Throwable th3) {
                                                                try {
                                                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                                                                } catch (Exception unused) {
                                                                }
                                                            }
                                                            throw th2;
                                                        }
                                                    }
                                                }, (C1563Pa1) y65.Q.O);
                                            }
                                        }
                                        C1563Pa1 c1563Pa1 = new C1563Pa1(y65, na0.c, na0.d);
                                        c8795wi3J.getClass();
                                        ExecutorC1418Nq0 executorC1418Nq0 = AbstractC2376Wv2.a;
                                        C8795wi3 c8795wi4 = new C8795wi3();
                                        c8795wi3J.b.A(new V63(executorC1418Nq0, c1563Pa1, c8795wi4));
                                        c8795wi3J.p();
                                        c8795wi4.c(executorC1418Nq0, new C7571s90(new C2209Vg(context4, (C3639dU) wu, interfaceC6123mk9, interfaceC6123mk10, interfaceC6123mk11, c5124j4, (KZ0) interfaceC0035Ai0, interfaceC6123mk12), 2));
                                        c8795wi4.b.A(new V63(executorC1418Nq0, new O2(d52, 25)));
                                        c8795wi4.p();
                                    }
                                    interfaceC2033To = interfaceC2033To2;
                                    wu = wu2;
                                    interfaceC0035Ai0 = interfaceC0035Ai1;
                                    map.put(enumC4093f93, Long.valueOf(jElapsedRealtime));
                                    IN in = new IN();
                                    if (format != -1) {
                                        e83 = E83.BITMAP;
                                    } else if (format != 35) {
                                        e83 = E83.YUV_420_888;
                                    } else if (format != 842094169) {
                                        e83 = E83.YV12;
                                    } else if (format != 16) {
                                        e83 = E83.NV16;
                                    } else if (format != 17) {
                                        e83 = E83.UNKNOWN_FORMAT;
                                    } else {
                                        e83 = E83.NV21;
                                    }
                                    in.c = e83;
                                    in.b = R83.ANDROID_MEDIA_IMAGE;
                                    in.d = Integer.valueOf(iLimit & Reader.READ_DONE);
                                    in.f = Integer.valueOf(height2 & Reader.READ_DONE);
                                    in.e = Integer.valueOf(width2 & Reader.READ_DONE);
                                    in.a = Long.valueOf(jElapsedRealtime3 & Long.MAX_VALUE);
                                    in.g = Integer.valueOf(Integer.MAX_VALUE & iB);
                                    U83 u83 = new U83(in);
                                    C2231Vl1 c2231Vl1 = new C2231Vl1(20, false);
                                    c2231Vl1.R = u83;
                                    AW2 aw2 = new AW2(c2231Vl1);
                                    c8795wi3 = c3682dd3.e;
                                    if (c8795wi3.i()) {
                                        strA = (String) c8795wi3.g();
                                    } else {
                                        strA = C6821pM0.c.a(c3682dd3.g);
                                    }
                                    X63.O.execute(new UC(c3682dd3, aw2, strA));
                                    y65 = (Y63) interfaceC2033To;
                                    synchronized (y65) {
                                        if (y65.O.get()) {
                                            c8795wi3J = W83.j(new C5038ih1("This detector is already closed!", 14));
                                        } else if (na0.c >= 32) {
                                            c8795wi3J = W83.j(new C5038ih1("InputImage width and height should be at least 32!", 3));
                                        } else {
                                            c8795wi3J = W83.j(new C5038ih1("InputImage width and height should be at least 32!", 3));
                                        }
                                        C1563Pa1 c1563Pa2 = new C1563Pa1(y65, na0.c, na0.d);
                                        c8795wi3J.getClass();
                                        ExecutorC1418Nq0 executorC1418Nq1 = AbstractC2376Wv2.a;
                                        C8795wi3 c8795wi5 = new C8795wi3();
                                        c8795wi3J.b.A(new V63(executorC1418Nq1, c1563Pa2, c8795wi5));
                                        c8795wi3J.p();
                                        c8795wi5.c(executorC1418Nq1, new C7571s90(new C2209Vg(context4, (C3639dU) wu, interfaceC6123mk9, interfaceC6123mk10, interfaceC6123mk11, c5124j4, (KZ0) interfaceC0035Ai0, interfaceC6123mk12), 2));
                                        c8795wi5.b.A(new V63(executorC1418Nq1, new O2(d52, 25)));
                                        c8795wi5.p();
                                    }
                                }
                                long jElapsedRealtime4 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                                enumC4093f93 = EnumC4093f93.INPUT_IMAGE_CONSTRUCTION;
                                c3682dd3.getClass();
                                jElapsedRealtime = SystemClock.elapsedRealtime();
                                map = c3682dd3.i;
                                if (map.get(enumC4093f93) == null) {
                                    interfaceC0035Ai0 = interfaceC0035Ai1;
                                    interfaceC2033To = interfaceC2033To2;
                                    wu = wu2;
                                    if (jElapsedRealtime - ((Long) map.get(enumC4093f93)).longValue() > TimeUnit.SECONDS.toMillis(30L)) {
                                    }
                                    y65 = (Y63) interfaceC2033To;
                                    synchronized (y65) {
                                        if (y65.O.get()) {
                                            c8795wi3J = W83.j(new C5038ih1("This detector is already closed!", 14));
                                        } else if (na0.c >= 32) {
                                            c8795wi3J = W83.j(new C5038ih1("InputImage width and height should be at least 32!", 3));
                                        } else {
                                            c8795wi3J = W83.j(new C5038ih1("InputImage width and height should be at least 32!", 3));
                                        }
                                        C1563Pa1 c1563Pa3 = new C1563Pa1(y65, na0.c, na0.d);
                                        c8795wi3J.getClass();
                                        ExecutorC1418Nq0 executorC1418Nq2 = AbstractC2376Wv2.a;
                                        C8795wi3 c8795wi6 = new C8795wi3();
                                        c8795wi3J.b.A(new V63(executorC1418Nq2, c1563Pa3, c8795wi6));
                                        c8795wi3J.p();
                                        c8795wi6.c(executorC1418Nq2, new C7571s90(new C2209Vg(context4, (C3639dU) wu, interfaceC6123mk9, interfaceC6123mk10, interfaceC6123mk11, c5124j4, (KZ0) interfaceC0035Ai0, interfaceC6123mk12), 2));
                                        c8795wi6.b.A(new V63(executorC1418Nq2, new O2(d52, 25)));
                                        c8795wi6.p();
                                    }
                                }
                                interfaceC2033To = interfaceC2033To2;
                                wu = wu2;
                                interfaceC0035Ai0 = interfaceC0035Ai1;
                                map.put(enumC4093f93, Long.valueOf(jElapsedRealtime));
                                IN in2 = new IN();
                                if (format != -1) {
                                    e83 = E83.BITMAP;
                                } else if (format != 35) {
                                    e83 = E83.YUV_420_888;
                                } else if (format != 842094169) {
                                    e83 = E83.YV12;
                                } else if (format != 16) {
                                    e83 = E83.NV16;
                                } else if (format != 17) {
                                    e83 = E83.UNKNOWN_FORMAT;
                                } else {
                                    e83 = E83.NV21;
                                }
                                in2.c = e83;
                                in2.b = R83.ANDROID_MEDIA_IMAGE;
                                in2.d = Integer.valueOf(iLimit & Reader.READ_DONE);
                                in2.f = Integer.valueOf(height2 & Reader.READ_DONE);
                                in2.e = Integer.valueOf(width2 & Reader.READ_DONE);
                                in2.a = Long.valueOf(jElapsedRealtime4 & Long.MAX_VALUE);
                                in2.g = Integer.valueOf(Integer.MAX_VALUE & iB);
                                U83 u84 = new U83(in2);
                                C2231Vl1 c2231Vl2 = new C2231Vl1(20, false);
                                c2231Vl2.R = u84;
                                AW2 aw3 = new AW2(c2231Vl2);
                                c8795wi3 = c3682dd3.e;
                                if (c8795wi3.i()) {
                                    strA = (String) c8795wi3.g();
                                } else {
                                    strA = C6821pM0.c.a(c3682dd3.g);
                                }
                                X63.O.execute(new UC(c3682dd3, aw3, strA));
                                y65 = (Y63) interfaceC2033To;
                                synchronized (y65) {
                                    if (y65.O.get()) {
                                        c8795wi3J = W83.j(new C5038ih1("This detector is already closed!", 14));
                                    } else if (na0.c >= 32) {
                                        c8795wi3J = W83.j(new C5038ih1("InputImage width and height should be at least 32!", 3));
                                    } else {
                                        c8795wi3J = W83.j(new C5038ih1("InputImage width and height should be at least 32!", 3));
                                    }
                                    C1563Pa1 c1563Pa4 = new C1563Pa1(y65, na0.c, na0.d);
                                    c8795wi3J.getClass();
                                    ExecutorC1418Nq0 executorC1418Nq3 = AbstractC2376Wv2.a;
                                    C8795wi3 c8795wi7 = new C8795wi3();
                                    c8795wi3J.b.A(new V63(executorC1418Nq3, c1563Pa4, c8795wi7));
                                    c8795wi3J.p();
                                    c8795wi7.c(executorC1418Nq3, new C7571s90(new C2209Vg(context4, (C3639dU) wu, interfaceC6123mk9, interfaceC6123mk10, interfaceC6123mk11, c5124j4, (KZ0) interfaceC0035Ai0, interfaceC6123mk12), 2));
                                    c8795wi7.b.A(new V63(executorC1418Nq3, new O2(d52, 25)));
                                    c8795wi7.p();
                                }
                            }
                        });
                        c6014mL1.e();
                        c6014mL1.a(interfaceC6289nN0, C7520rz.c, hk1D, c6170mw0C);
                    }
                }, AbstractC4986iW.i(context));
                return wk1;
            default:
                long jLongValue = ((Number) obj).longValue();
                HO1 ho1 = (HO1) this.Q;
                synchronized (ho1.b) {
                    zV = ho1.v();
                }
                boolean z3 = true;
                if (zV) {
                    HO1 ho2 = (HO1) this.Q;
                    Trace.beginSection("Recomposer:animation");
                    try {
                        ho2.a.a(jLongValue);
                        synchronized (AbstractC0757Hg2.b) {
                            C5319jk1 c5319jk3 = ((C8273um0) AbstractC0757Hg2.i.get()).h;
                            z2 = c5319jk3 != null && c5319jk3.h();
                        }
                        if (z2) {
                            AbstractC0757Hg2.a();
                        }
                        Trace.endSection();
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                }
                HO1 ho3 = (HO1) this.Q;
                C5319jk1 c5319jk4 = (C5319jk1) this.R;
                C5319jk1 c5319jk5 = (C5319jk1) this.S;
                List list = (List) this.T;
                List list2 = (List) this.U;
                C5319jk1 c5319jk6 = (C5319jk1) this.V;
                List list3 = (List) this.W;
                C5319jk1 c5319jk7 = (C5319jk1) this.X;
                Set set = (Set) this.Y;
                Trace.beginSection("Recomposer:recompose");
                try {
                    HO1.r(ho3);
                    synchronized (ho3.b) {
                        try {
                            C8266uk1 c8266uk1 = ho3.h;
                            int i9 = c8266uk1.Q;
                            if (i9 > 0) {
                                Object[] objArr3 = c8266uk1.O;
                                int i10 = 0;
                                do {
                                    list.add((C8979xQ) objArr3[i10]);
                                    i10++;
                                } while (i10 < i9);
                            }
                            ho3.h.h();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    c5319jk4.b();
                    c5319jk5.b();
                    while (true) {
                        if ((list.isEmpty() ^ z3) || (list2.isEmpty() ^ z3)) {
                            C5319jk1 c5319jk8 = c5319jk4;
                            try {
                                try {
                                    int size = list.size();
                                    int i11 = 0;
                                    while (i11 < size) {
                                        try {
                                            C8979xQ c8979xQ = (C8979xQ) list.get(i11);
                                            c5319jk1 = c5319jk8;
                                            try {
                                                C8979xQ c8979xQQ = HO1.q(ho3, c8979xQ, c5319jk1);
                                                if (c8979xQQ != null) {
                                                    list3.add(c8979xQQ);
                                                }
                                                c5319jk5.a(c8979xQ);
                                                i11++;
                                                c5319jk8 = c5319jk1;
                                            } catch (Exception e) {
                                                e = e;
                                                z = z3;
                                                HO1.C(ho3, e, z, 2);
                                                GO1.x(ho3, list, list2, list3, c5319jk6, c5319jk7, c5319jk1, c5319jk5);
                                                list.clear();
                                                Trace.endSection();
                                                return UG2.a;
                                            }
                                        } catch (Exception e2) {
                                            e = e2;
                                            c5319jk1 = c5319jk8;
                                        }
                                    }
                                    c5319jk4 = c5319jk8;
                                    list.clear();
                                    if (c5319jk4.h() || ho3.h.m()) {
                                        synchronized (ho3.b) {
                                            try {
                                                List listX = ho3.x();
                                                int size2 = listX.size();
                                                for (int i12 = 0; i12 < size2; i12++) {
                                                    C8979xQ c8979xQ2 = (C8979xQ) listX.get(i12);
                                                    if (!c5319jk5.c(c8979xQ2) && c8979xQ2.v(set)) {
                                                        list.add(c8979xQ2);
                                                    }
                                                }
                                                C8266uk1 c8266uk2 = ho3.h;
                                                int i13 = c8266uk2.Q;
                                                int i14 = 0;
                                                for (int i15 = 0; i15 < i13; i15++) {
                                                    C8979xQ c8979xQ3 = (C8979xQ) c8266uk2.O[i15];
                                                    if (!c5319jk5.c(c8979xQ3) && !list.contains(c8979xQ3)) {
                                                        list.add(c8979xQ3);
                                                        i14++;
                                                    } else if (i14 > 0) {
                                                        Object[] objArr4 = c8266uk2.O;
                                                        objArr4[i15 - i14] = objArr4[i15];
                                                    }
                                                }
                                                int i16 = i13 - i14;
                                                Arrays.fill(c8266uk2.O, i16, i13, (Object) null);
                                                c8266uk2.Q = i16;
                                            } catch (Throwable th3) {
                                                throw th3;
                                            }
                                        }
                                    }
                                    if (list.isEmpty()) {
                                        try {
                                            GO1.y(list2, ho3);
                                            while (!list2.isEmpty()) {
                                                List listA = ho3.A(list2, c5319jk4);
                                                c5319jk6.getClass();
                                                for (Object obj2 : listA) {
                                                    c5319jk6.b[c5319jk6.d(obj2)] = obj2;
                                                }
                                                GO1.y(list2, ho3);
                                            }
                                        } catch (Exception e3) {
                                            HO1.C(ho3, e3, true, 2);
                                            GO1.x(ho3, list, list2, list3, c5319jk6, c5319jk7, c5319jk4, c5319jk5);
                                        }
                                    }
                                    z3 = true;
                                } catch (Exception e4) {
                                    e = e4;
                                    c5319jk1 = c5319jk8;
                                    z = true;
                                }
                            } catch (Throwable th4) {
                                list.clear();
                                throw th4;
                            }
                        } else {
                            try {
                                if (list3.isEmpty() ^ z3) {
                                    try {
                                        int size3 = list3.size();
                                        for (int i17 = 0; i17 < size3; i17++) {
                                            c5319jk7.a((C8979xQ) list3.get(i17));
                                        }
                                        int size4 = list3.size();
                                        for (int i18 = 0; i18 < size4; i18++) {
                                            ((C8979xQ) list3.get(i18)).f();
                                        }
                                        list3.clear();
                                        c = 7;
                                        try {
                                            if (c5319jk6.h()) {
                                                try {
                                                    c5319jk7.i(c5319jk6);
                                                    objArr = c5319jk6.b;
                                                    jArr = c5319jk6.a;
                                                    length = jArr.length - 2;
                                                    if (length >= 0) {
                                                        i = length;
                                                        i2 = 0;
                                                        while (true) {
                                                            j = jArr[i2];
                                                            jArr2 = jArr;
                                                            if ((((~j) << c) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                i4 = 8 - ((~(i2 - i)) >>> 31);
                                                                for (i5 = 0; i5 < i4; i5++) {
                                                                    if ((j & 255) < 128) {
                                                                        ((C8979xQ) objArr[(i2 << 3) + i5]).h();
                                                                    }
                                                                    j >>= 8;
                                                                    break;
                                                                }
                                                                if (i4 == 8) {
                                                                    i3 = i;
                                                                    if (i2 != i3) {
                                                                        i2++;
                                                                        i = i3;
                                                                        jArr = jArr2;
                                                                        c = 7;
                                                                    }
                                                                }
                                                            } else {
                                                                i3 = i;
                                                                if (i2 != i3) {
                                                                    i2++;
                                                                    i = i3;
                                                                    jArr = jArr2;
                                                                    c = 7;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    c5319jk6.b();
                                                    if (c5319jk7.h()) {
                                                        try {
                                                            try {
                                                                objArr2 = c5319jk7.b;
                                                                jArr3 = c5319jk7.a;
                                                                length2 = jArr3.length - 2;
                                                                if (length2 >= 0) {
                                                                    i6 = 0;
                                                                    while (true) {
                                                                        j2 = jArr3[i6];
                                                                        c5319jk2 = c5319jk4;
                                                                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                            i7 = 8 - ((~(i6 - length2)) >>> 31);
                                                                            j3 = j2;
                                                                            for (i8 = 0; i8 < i7; i8++) {
                                                                                if ((j3 & 255) < 128) {
                                                                                    try {
                                                                                        ((C8979xQ) objArr2[(i6 << 3) + i8]).i();
                                                                                    } catch (Exception e5) {
                                                                                        e = e5;
                                                                                        HO1.C(ho3, e, false, 6);
                                                                                        GO1.x(ho3, list, list2, list3, c5319jk6, c5319jk7, c5319jk2, c5319jk5);
                                                                                        c5319jk7.b();
                                                                                        Trace.endSection();
                                                                                        return UG2.a;
                                                                                    }
                                                                                }
                                                                                j3 >>= 8;
                                                                                break;
                                                                            }
                                                                            if (i7 == 8) {
                                                                            }
                                                                        }
                                                                        if (i6 != length2) {
                                                                            i6++;
                                                                            c5319jk4 = c5319jk2;
                                                                        }
                                                                    }
                                                                } else {
                                                                    c5319jk2 = c5319jk4;
                                                                }
                                                                c5319jk7.b();
                                                            } catch (Throwable th5) {
                                                                c5319jk7.b();
                                                                throw th5;
                                                            }
                                                        } catch (Exception e6) {
                                                            e = e6;
                                                            c5319jk2 = c5319jk4;
                                                        }
                                                    } else {
                                                        c5319jk2 = c5319jk4;
                                                    }
                                                    synchronized (ho3.b) {
                                                        ho3.u();
                                                    }
                                                    AbstractC0757Hg2.k().m();
                                                    c5319jk5.b();
                                                    c5319jk2.b();
                                                    ho3.n = null;
                                                } catch (Exception e7) {
                                                    HO1.C(ho3, e7, false, 6);
                                                    GO1.x(ho3, list, list2, list3, c5319jk6, c5319jk7, c5319jk4, c5319jk5);
                                                    c5319jk6.b();
                                                }
                                            } else {
                                                if (c5319jk7.h()) {
                                                    objArr2 = c5319jk7.b;
                                                    jArr3 = c5319jk7.a;
                                                    length2 = jArr3.length - 2;
                                                    if (length2 >= 0) {
                                                        i6 = 0;
                                                        while (true) {
                                                            j2 = jArr3[i6];
                                                            c5319jk2 = c5319jk4;
                                                            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                i7 = 8 - ((~(i6 - length2)) >>> 31);
                                                                j3 = j2;
                                                                while (i8 < i7) {
                                                                    if ((j3 & 255) < 128) {
                                                                        ((C8979xQ) objArr2[(i6 << 3) + i8]).i();
                                                                    }
                                                                    j3 >>= 8;
                                                                    break;
                                                                }
                                                                if (i7 == 8) {
                                                                }
                                                            }
                                                            if (i6 != length2) {
                                                                i6++;
                                                                c5319jk4 = c5319jk2;
                                                            }
                                                        }
                                                    } else {
                                                        c5319jk2 = c5319jk4;
                                                    }
                                                    c5319jk7.b();
                                                } else {
                                                    c5319jk2 = c5319jk4;
                                                }
                                                synchronized (ho3.b) {
                                                    ho3.u();
                                                    AbstractC0757Hg2.k().m();
                                                    c5319jk5.b();
                                                    c5319jk2.b();
                                                    ho3.n = null;
                                                }
                                            }
                                        } catch (Throwable th6) {
                                            c5319jk6.b();
                                            throw th6;
                                        }
                                    } catch (Exception e8) {
                                        HO1.C(ho3, e8, false, 6);
                                        GO1.x(ho3, list, list2, list3, c5319jk6, c5319jk7, c5319jk4, c5319jk5);
                                        list3.clear();
                                    }
                                } else {
                                    c = 7;
                                    if (c5319jk6.h()) {
                                        c5319jk7.i(c5319jk6);
                                        objArr = c5319jk6.b;
                                        jArr = c5319jk6.a;
                                        length = jArr.length - 2;
                                        if (length >= 0) {
                                            i = length;
                                            i2 = 0;
                                            while (true) {
                                                j = jArr[i2];
                                                jArr2 = jArr;
                                                if ((((~j) << c) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    i4 = 8 - ((~(i2 - i)) >>> 31);
                                                    while (i5 < i4) {
                                                        if ((j & 255) < 128) {
                                                            ((C8979xQ) objArr[(i2 << 3) + i5]).h();
                                                        }
                                                        j >>= 8;
                                                        break;
                                                    }
                                                    if (i4 == 8) {
                                                        i3 = i;
                                                        if (i2 != i3) {
                                                            i2++;
                                                            i = i3;
                                                            jArr = jArr2;
                                                            c = 7;
                                                        }
                                                    }
                                                } else {
                                                    i3 = i;
                                                    if (i2 != i3) {
                                                        i2++;
                                                        i = i3;
                                                        jArr = jArr2;
                                                        c = 7;
                                                    }
                                                }
                                            }
                                        }
                                        c5319jk6.b();
                                        if (c5319jk7.h()) {
                                            objArr2 = c5319jk7.b;
                                            jArr3 = c5319jk7.a;
                                            length2 = jArr3.length - 2;
                                            if (length2 >= 0) {
                                                i6 = 0;
                                                while (true) {
                                                    j2 = jArr3[i6];
                                                    c5319jk2 = c5319jk4;
                                                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        i7 = 8 - ((~(i6 - length2)) >>> 31);
                                                        j3 = j2;
                                                        while (i8 < i7) {
                                                            if ((j3 & 255) < 128) {
                                                                ((C8979xQ) objArr2[(i6 << 3) + i8]).i();
                                                            }
                                                            j3 >>= 8;
                                                            break;
                                                        }
                                                        if (i7 == 8) {
                                                        }
                                                    }
                                                    if (i6 != length2) {
                                                        i6++;
                                                        c5319jk4 = c5319jk2;
                                                    }
                                                }
                                            } else {
                                                c5319jk2 = c5319jk4;
                                            }
                                            c5319jk7.b();
                                        } else {
                                            c5319jk2 = c5319jk4;
                                        }
                                        synchronized (ho3.b) {
                                            ho3.u();
                                            AbstractC0757Hg2.k().m();
                                            c5319jk5.b();
                                            c5319jk2.b();
                                            ho3.n = null;
                                        }
                                    } else {
                                        if (c5319jk7.h()) {
                                            objArr2 = c5319jk7.b;
                                            jArr3 = c5319jk7.a;
                                            length2 = jArr3.length - 2;
                                            if (length2 >= 0) {
                                                i6 = 0;
                                                while (true) {
                                                    j2 = jArr3[i6];
                                                    c5319jk2 = c5319jk4;
                                                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        i7 = 8 - ((~(i6 - length2)) >>> 31);
                                                        j3 = j2;
                                                        while (i8 < i7) {
                                                            if ((j3 & 255) < 128) {
                                                                ((C8979xQ) objArr2[(i6 << 3) + i8]).i();
                                                            }
                                                            j3 >>= 8;
                                                            break;
                                                        }
                                                        if (i7 == 8) {
                                                        }
                                                    }
                                                    if (i6 != length2) {
                                                        i6++;
                                                        c5319jk4 = c5319jk2;
                                                    }
                                                }
                                            } else {
                                                c5319jk2 = c5319jk4;
                                            }
                                            c5319jk7.b();
                                        } else {
                                            c5319jk2 = c5319jk4;
                                        }
                                        synchronized (ho3.b) {
                                            ho3.u();
                                            AbstractC0757Hg2.k().m();
                                            c5319jk5.b();
                                            c5319jk2.b();
                                            ho3.n = null;
                                        }
                                    }
                                }
                            } catch (Throwable th7) {
                                list3.clear();
                                throw th7;
                            }
                        }
                        Trace.endSection();
                        return UG2.a;
                    }
                } catch (Throwable th8) {
                    Trace.endSection();
                    throw th8;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZM1(HO1 ho1, C5319jk1 c5319jk1, C5319jk1 c5319jk2, List list, List list2, C5319jk1 c5319jk3, List list3, C5319jk1 c5319jk4, Set set) {
        super(1);
        this.Q = ho1;
        this.R = c5319jk1;
        this.S = c5319jk2;
        this.T = list;
        this.U = list2;
        this.V = c5319jk3;
        this.W = list3;
        this.X = c5319jk4;
        this.Y = set;
    }
}
