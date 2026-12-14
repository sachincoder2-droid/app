package defpackage;

import android.graphics.PathMeasure;
import android.icu.text.Transliterator;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: Hy1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0828Hy1 extends HH0 implements InterfaceC0035Ai0 {
    public static final C0828Hy1 Q = new C0828Hy1(0, 0);
    public static final C0828Hy1 R = new C0828Hy1(0, 1);
    public static final C0828Hy1 S = new C0828Hy1(0, 2);
    public static final C0828Hy1 T = new C0828Hy1(0, 3);
    public static final C0828Hy1 U = new C0828Hy1(0, 4);
    public static final C0828Hy1 V = new C0828Hy1(0, 5);
    public static final C0828Hy1 W = new C0828Hy1(0, 6);
    public static final C0828Hy1 X = new C0828Hy1(0, 7);
    public static final C0828Hy1 Y = new C0828Hy1(0, 8);
    public static final C0828Hy1 Z = new C0828Hy1(0, 9);
    public static final C0828Hy1 a0 = new C0828Hy1(0, 10);
    public static final C0828Hy1 b0 = new C0828Hy1(0, 11);
    public static final C0828Hy1 c0 = new C0828Hy1(0, 12);
    public static final C0828Hy1 d0 = new C0828Hy1(0, 13);
    public static final C0828Hy1 e0 = new C0828Hy1(0, 14);
    public static final C0828Hy1 f0 = new C0828Hy1(0, 15);
    public static final C0828Hy1 g0 = new C0828Hy1(0, 16);
    public static final C0828Hy1 h0 = new C0828Hy1(0, 17);
    public static final C0828Hy1 i0 = new C0828Hy1(0, 18);
    public static final C0828Hy1 j0 = new C0828Hy1(0, 19);
    public static final C0828Hy1 k0 = new C0828Hy1(0, 20);
    public static final C0828Hy1 l0 = new C0828Hy1(0, 21);
    public static final C0828Hy1 m0 = new C0828Hy1(0, 22);
    public static final C0828Hy1 n0 = new C0828Hy1(0, 23);
    public static final C0828Hy1 o0 = new C0828Hy1(0, 24);
    public static final C0828Hy1 p0 = new C0828Hy1(0, 25);
    public static final C0828Hy1 q0 = new C0828Hy1(0, 26);
    public static final C0828Hy1 r0 = new C0828Hy1(0, 27);
    public static final C0828Hy1 s0 = new C0828Hy1(0, 28);
    public static final C0828Hy1 t0 = new C0828Hy1(0, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0828Hy1(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        C2020Tk2 c2020Tk2;
        Object nu1;
        Object nu2;
        switch (this.P) {
            case 0:
                return new C1669Qb(new PathMeasure());
            case 1:
                return T03.h(0L, H53.Y);
            case 2:
                return T03.h(Boolean.FALSE, H53.Y);
            case 3:
                return T03.h(0, H53.Y);
            case 4:
                C2544Yl2 c2544Yl2 = AbstractC7472rn.a;
                Boolean bool = Boolean.TRUE;
                C2544Yl2 c2544Yl3 = AbstractC7472rn.a;
                c2544Yl3.getClass();
                c2544Yl3.j(null, bool);
                return UG2.a;
            case 5:
                C6639og0 c6639og0 = C6639og0.a;
                synchronized (C6639og0.h) {
                    c2020Tk2 = C6639og0.e;
                    C6639og0.e = null;
                }
                if (c2020Tk2 != null) {
                    c2020Tk2.g(null);
                }
                C2544Yl2 c2544Yl4 = C6639og0.b;
                InterfaceC5835lg0 interfaceC5835lg0 = (InterfaceC5835lg0) c2544Yl4.getValue();
                if (interfaceC5835lg0 instanceof C5567kg0) {
                    C5567kg0 c5567kg0 = (C5567kg0) interfaceC5835lg0;
                    C5032ig0 c5032ig0 = new C5032ig0(c5567kg0.a, 5, c5567kg0.b, c5567kg0.c, c5567kg0.d, c5567kg0.e);
                    c2544Yl4.j(null, c5032ig0);
                    C6639og0.b(c5032ig0);
                }
                return UG2.a;
            case 6:
                C5582kj0 c5582kj0 = C5582kj0.a;
                C5582kj0.b();
                return UG2.a;
            case 7:
                return null;
            case 8:
                C0432Ed1 c0432Ed1 = C8648wA0.a;
                C4005eq1 c4005eq1A = C8648wA0.c().a();
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                c4005eq1A.b(12000L, timeUnit);
                c4005eq1A.e(12000L, timeUnit);
                c4005eq1A.f(12000L, timeUnit);
                c4005eq1A.a(12000L, timeUnit);
                c4005eq1A.f = false;
                return new C4273fq1(c4005eq1A);
            case 9:
                C0432Ed1 c0432Ed2 = C8648wA0.a;
                return C8648wA0.c();
            case 10:
                return null;
            case 11:
                C0432Ed1 c0432Ed3 = C8648wA0.a;
                C4005eq1 c4005eq1A2 = C8648wA0.c().a();
                TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
                c4005eq1A2.b(15000L, timeUnit2);
                c4005eq1A2.e(15000L, timeUnit2);
                c4005eq1A2.f(15000L, timeUnit2);
                c4005eq1A2.a(15000L, timeUnit2);
                c4005eq1A2.f = false;
                return new C4273fq1(c4005eq1A2);
            case 12:
                C0432Ed1 c0432Ed4 = C8648wA0.a;
                C4005eq1 c4005eq1A3 = C8648wA0.c().a();
                TimeUnit timeUnit3 = TimeUnit.MILLISECONDS;
                c4005eq1A3.b(15000L, timeUnit3);
                c4005eq1A3.e(0L, timeUnit3);
                c4005eq1A3.c(240000L, timeUnit3);
                return new C4273fq1(c4005eq1A3);
            case TYPE_UINT32_VALUE:
                return new C4889i80(Executors.newSingleThreadExecutor(new ThreadFactoryC2989b3(10)));
            case TYPE_ENUM_VALUE:
                return Long.valueOf(System.currentTimeMillis());
            case TYPE_SFIXED32_VALUE:
                return Boolean.FALSE;
            case 16:
                return null;
            case TYPE_SINT32_VALUE:
                return new YV1();
            case TYPE_SINT64_VALUE:
                return Boolean.FALSE;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return C4146fN.c;
            case 20:
                return new JX1(new LinkedHashMap());
            case 21:
                return null;
            case 22:
                HY1 hy1 = HY1.a;
                try {
                    MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
                    ArrayList arrayList = new ArrayList();
                    for (MediaCodecInfo mediaCodecInfo : codecInfos) {
                        if (!mediaCodecInfo.isEncoder()) {
                            for (String str : mediaCodecInfo.getSupportedTypes()) {
                                if (AbstractC8011tn2.n(str, "video/avc")) {
                                    if (!AbstractC5868ln2.x(mediaCodecInfo.getName(), ".secure", true)) {
                                        arrayList.add(mediaCodecInfo);
                                    }
                                }
                                break;
                            }
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : arrayList) {
                        if (HY1.a((MediaCodecInfo) obj)) {
                            arrayList2.add(obj);
                        }
                    }
                    HY1.c = arrayList2.isEmpty();
                    nu1 = arrayList;
                    if (!arrayList2.isEmpty()) {
                        nu1 = arrayList2;
                    }
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                Q50 q50 = Q50.O;
                boolean z = nu1 instanceof NU1;
                Object obj2 = nu1;
                if (z) {
                    obj2 = q50;
                }
                return (List) obj2;
            case 23:
                return C6874pZ1.a("(?<![\\d:.])(\\d{1,2})(?:[:.](\\d{2}))?\\s*(am|pm)?(?:\\s*(?:baje|bje|bajey|baj|बजे|o'?clock))?\\s*(?:tak|takk|tk|तक|ke\\s+andar|के\\s+अंदर|के\\s+अन्दर|ke\\s+beech|ke\\s+bich|के\\s+बीच|ke\\s+bheetar|के\\s+भीतर)(?![\\p{L}\\p{M}])");
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return C6874pZ1.a("(?:from|between)\\s+(?<![\\d:.])(\\d{1,2})(?:[:.](\\d{2}))?\\s*(am|pm)?\\s*(?:to|and|till|until|-)\\s*(?<![\\d:.])(\\d{1,2})(?:[:.](\\d{2}))?\\s*(am|pm)?");
            case 25:
                return C6874pZ1.a("(?:till|until|upto|up\\s+to)\\s+(?<![\\d:.])(\\d{1,2})(?:[:.](\\d{2}))?\\s*(am|pm)?");
            case 26:
                return C6874pZ1.a("(?<![\\d:.])(\\d{1,2})(?:[:.](\\d{2}))?\\s*(am|pm)?(?:\\s*(?:baje|bje|bajey|baj|बजे|o'?clock))?\\s*(?:se|say|से)(?![\\p{L}\\p{M}])");
            case 27:
                L12 l12 = L12.a;
                if (Build.VERSION.SDK_INT < 29) {
                    return null;
                }
                try {
                    nu2 = Transliterator.getInstance("Any-Latin; Latin-ASCII");
                    break;
                } catch (Throwable th2) {
                    nu2 = new NU1(th2);
                }
                if (nu2 instanceof NU1) {
                    nu2 = null;
                }
                Transliterator transliteratorE = AbstractC2691Zw1.e(nu2);
                if (transliteratorE == null) {
                    return null;
                }
                return new D12(transliteratorE);
            case 28:
                return new C9151y32(1L);
            default:
                return null;
        }
    }
}
