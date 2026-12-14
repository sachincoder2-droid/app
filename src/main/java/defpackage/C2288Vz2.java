package defpackage;

import android.speech.tts.Voice;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: renamed from: Vz2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2288Vz2 extends HH0 implements InterfaceC0139Bi0 {
    public static final C2288Vz2 Q = new C2288Vz2(1, 0);
    public static final C2288Vz2 R = new C2288Vz2(1, 1);
    public static final C2288Vz2 S = new C2288Vz2(1, 2);
    public static final C2288Vz2 T = new C2288Vz2(1, 3);
    public static final C2288Vz2 U = new C2288Vz2(1, 4);
    public static final C2288Vz2 V = new C2288Vz2(1, 5);
    public static final C2288Vz2 W = new C2288Vz2(1, 6);
    public static final C2288Vz2 X = new C2288Vz2(1, 7);
    public static final C2288Vz2 Y = new C2288Vz2(1, 8);
    public static final C2288Vz2 Z = new C2288Vz2(1, 9);
    public static final C2288Vz2 a0 = new C2288Vz2(1, 10);
    public static final C2288Vz2 b0 = new C2288Vz2(1, 11);
    public static final C2288Vz2 c0 = new C2288Vz2(1, 12);
    public static final C2288Vz2 d0 = new C2288Vz2(1, 13);
    public static final C2288Vz2 e0 = new C2288Vz2(1, 14);
    public static final C2288Vz2 f0 = new C2288Vz2(1, 15);
    public static final C2288Vz2 g0 = new C2288Vz2(1, 16);
    public static final C2288Vz2 h0 = new C2288Vz2(1, 17);
    public static final C2288Vz2 i0 = new C2288Vz2(1, 18);
    public static final C2288Vz2 j0 = new C2288Vz2(1, 19);
    public static final C2288Vz2 k0 = new C2288Vz2(1, 20);
    public static final C2288Vz2 l0 = new C2288Vz2(1, 21);
    public static final C2288Vz2 m0 = new C2288Vz2(1, 22);
    public static final C2288Vz2 n0 = new C2288Vz2(1, 23);
    public static final C2288Vz2 o0 = new C2288Vz2(1, 24);
    public static final C2288Vz2 p0 = new C2288Vz2(1, 25);
    public static final C2288Vz2 q0 = new C2288Vz2(1, 26);
    public static final C2288Vz2 r0 = new C2288Vz2(1, 27);
    public static final C2288Vz2 s0 = new C2288Vz2(1, 28);
    public static final C2288Vz2 t0 = new C2288Vz2(1, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2288Vz2(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                C2600Yz2 c2600Yz2 = (C2600Yz2) obj;
                Integer numC = c2600Yz2.c();
                if (numC == null) {
                    return null;
                }
                int iIntValue = numC.intValue();
                long j = c2600Yz2.f;
                int i = SA2.c;
                return new C9011xY(((int) (4294967295L & j)) - iIntValue, 0);
            case 1:
                C2600Yz2 c2600Yz3 = (C2600Yz2) obj;
                Integer numB = c2600Yz3.b();
                if (numB == null) {
                    return null;
                }
                int iIntValue2 = numB.intValue();
                long j2 = c2600Yz3.f;
                int i2 = SA2.c;
                return new C9011xY(0, iIntValue2 - ((int) (4294967295L & j2)));
            case 2:
                List list = (List) obj;
                return new C4365gA2(((Boolean) list.get(1)).booleanValue() ? EnumC1855Rv1.O : EnumC1855Rv1.P, ((Float) list.get(0)).floatValue());
            case 3:
                return UG2.a;
            case 4:
                return UG2.a;
            case 5:
                int i3 = ((C8325uz0) obj).a;
                return UG2.a;
            case 6:
                return UG2.a;
            case 7:
                int i4 = ((C8325uz0) obj).a;
                return UG2.a;
            case 8:
                return UG2.a;
            case 9:
                return ((C4105fC2) obj).a;
            case 10:
                return UG2.a;
            case 11:
                return UG2.a;
            case 12:
                List<String> list2 = (List) obj;
                C7051qC2 c7051qC2 = C7051qC2.a;
                long jCurrentTimeMillis = System.currentTimeMillis();
                synchronized (c7051qC2) {
                    try {
                        for (String str : list2) {
                            ArrayList arrayList = C7051qC2.b;
                            AbstractC8159uM.w(arrayList, new C7419rb2(str, 19), true);
                            arrayList.add(0, new C5911ly1(str, Long.valueOf(jCurrentTimeMillis)));
                        }
                        while (true) {
                            ArrayList arrayList2 = C7051qC2.b;
                            if (arrayList2.size() > 8) {
                                arrayList2.remove(arrayList2.size() - 1);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return UG2.a;
            case TYPE_UINT32_VALUE:
                return UG2.a;
            case TYPE_ENUM_VALUE:
                return Boolean.valueOf(((Number) ((C5911ly1) obj).P).doubleValue() > 0.0d);
            case TYPE_SFIXED32_VALUE:
                return ((DC2) ((C5911ly1) obj).O).a;
            case 16:
                Map.Entry entry = (Map.Entry) obj;
                return entry.getValue() + " baar " + entry.getKey();
            case TYPE_SINT32_VALUE:
                new JSONArray((String) obj);
                return Boolean.TRUE;
            case TYPE_SINT64_VALUE:
                return AbstractC2894ag3.b(((Voice) obj).getLocale().getCountry(), "IN") ? 1 : 0;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return Integer.valueOf(((Voice) obj).getQuality());
            case 20:
                return Boolean.valueOf(!AbstractC8011tn2.o((String) obj));
            case 21:
                return ((C7474rn1) obj).a;
            case 22:
                return ((P12) obj).c;
            case 23:
                ((Number) obj).longValue();
                return UG2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return UG2.a;
            case 25:
                ((InterfaceC0035Ai0) obj).a();
                return UG2.a;
            case 26:
                return Long.valueOf(((DF2) obj).d);
            case 27:
                return (HF2) obj;
            case 28:
                return HF2.a((HF2) obj, true, 0.96f, 60);
            default:
                return HF2.a((HF2) obj, true, 0.92f, 60);
        }
    }
}
