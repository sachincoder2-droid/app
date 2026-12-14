package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import com.getmaya.android.data.memory.search.MemEmbedNative;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class EZ0 extends HH0 implements InterfaceC0035Ai0 {
    public static final EZ0 Q = new EZ0(0, 0);
    public static final EZ0 R = new EZ0(0, 1);
    public static final EZ0 S = new EZ0(0, 2);
    public static final EZ0 T = new EZ0(0, 3);
    public static final EZ0 U = new EZ0(0, 4);
    public static final EZ0 V = new EZ0(0, 5);
    public static final EZ0 W = new EZ0(0, 6);
    public static final EZ0 X = new EZ0(0, 7);
    public static final EZ0 Y = new EZ0(0, 8);
    public static final EZ0 Z = new EZ0(0, 9);
    public static final EZ0 a0 = new EZ0(0, 10);
    public static final EZ0 b0 = new EZ0(0, 11);
    public static final EZ0 c0 = new EZ0(0, 12);
    public static final EZ0 d0 = new EZ0(0, 13);
    public static final EZ0 e0 = new EZ0(0, 14);
    public static final EZ0 f0 = new EZ0(0, 15);
    public static final EZ0 g0 = new EZ0(0, 16);
    public static final EZ0 h0 = new EZ0(0, 17);
    public static final EZ0 i0 = new EZ0(0, 18);
    public static final EZ0 j0 = new EZ0(0, 19);
    public static final EZ0 k0 = new EZ0(0, 20);
    public static final EZ0 l0 = new EZ0(0, 21);
    public static final EZ0 m0 = new EZ0(0, 22);
    public static final EZ0 n0 = new EZ0(0, 23);
    public static final EZ0 o0 = new EZ0(0, 24);
    public static final EZ0 p0 = new EZ0(0, 25);
    public static final EZ0 q0 = new EZ0(0, 26);
    public static final EZ0 r0 = new EZ0(0, 27);
    public static final EZ0 s0 = new EZ0(0, 28);
    public static final EZ0 t0 = new EZ0(0, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ EZ0(int i, int i2) {
        super(i);
        this.P = i2;
    }

    public static final void c(FU0 fu0, String str, String... strArr) {
        String strD = AbstractC8538vl1.d(str);
        for (String str2 : strArr) {
            fu0.put(AbstractC8538vl1.d(str2), strD);
        }
    }

    public static final void e(FU0 fu0, String str, String... strArr) {
        String strD = AbstractC8538vl1.d(str);
        for (String str2 : strArr) {
            Map map = AbstractC8538vl1.a;
            fu0.put(AbstractC8538vl1.d(AbstractC8538vl1.a(AbstractC8538vl1.h(Normalizer.normalize(str2, Normalizer.Form.NFKC)))), strD);
        }
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        int i;
        int i2;
        boolean z = false;
        switch (this.P) {
            case 0:
                return T03.h(Boolean.FALSE, H53.Y);
            case 1:
                C2544Yl2 c2544Yl2 = TC0.a;
                Boolean bool = Boolean.FALSE;
                c2544Yl2.getClass();
                c2544Yl2.j(null, bool);
                return UG2.a;
            case 2:
                GD0 gd0 = MayaForegroundService.T5;
                C2544Yl2 c2544Yl3 = MayaForegroundService.B7;
                Q50 q50 = Q50.O;
                c2544Yl3.getClass();
                c2544Yl3.j(null, q50);
                return UG2.a;
            case 3:
                return T03.h(Boolean.FALSE, H53.Y);
            case 4:
                return T03.h(MayaForegroundService.F6.O.getValue(), H53.Y);
            case 5:
                return UG2.a;
            case 6:
                return "";
            case 7:
                long jCurrentTimeMillis = System.currentTimeMillis();
                Set set = AbstractC4779hj.a;
                ArrayList arrayListA = C4272fq0.a.a(jCurrentTimeMillis - 30000);
                ArrayList arrayList = new ArrayList();
                for (Object obj : arrayListA) {
                    if (jCurrentTimeMillis - ((C4004eq0) obj).b <= 30000) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.isEmpty()) {
                    i = 0;
                } else {
                    Iterator it = arrayList.iterator();
                    i = 0;
                    while (it.hasNext()) {
                        if (((C4004eq0) it.next()).c == 3 && (i = i + 1) < 0) {
                            AbstractC6820pM.p();
                            throw null;
                        }
                    }
                }
                if (i >= 2) {
                    if (arrayList.isEmpty()) {
                        i2 = 0;
                    } else {
                        Iterator it2 = arrayList.iterator();
                        i2 = 0;
                        while (it2.hasNext()) {
                            if (((C4004eq0) it2.next()).c == 1 && (i2 = i2 + 1) < 0) {
                                AbstractC6820pM.p();
                                throw null;
                            }
                        }
                    }
                    if (i > i2) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 8:
                return Boolean.valueOf(AbstractC8646w93.a);
            case 9:
                return Boolean.TRUE;
            case 10:
                try {
                    C5911ly1 c5911ly1 = MemEmbedNative.pcPaths;
                    if (c5911ly1 != null) {
                        System.load((String) c5911ly1.O);
                        System.load((String) c5911ly1.P);
                    } else {
                        System.loadLibrary("onnxruntime");
                        System.loadLibrary("memembed_jni");
                    }
                    z = true;
                } catch (Throwable unused) {
                }
                return Boolean.valueOf(z);
            case 11:
                return Boolean.TRUE;
            case 12:
                return V50.O;
            case TYPE_UINT32_VALUE:
                C1750Qv0 c1750Qv0 = C7701se1.c;
                if (c1750Qv0 != null) {
                    c1750Qv0.r();
                }
                return UG2.a;
            case TYPE_ENUM_VALUE:
                return Boolean.FALSE;
            case TYPE_SFIXED32_VALUE:
                return Boolean.FALSE;
            case 16:
                return UUID.randomUUID();
            case TYPE_SINT32_VALUE:
                FU0 fu0 = new FU0();
                c(fu0, "mohammad", "mohammed", "mohamed", "muhammad", "muhammed", "muhamad", "mohamad", "mohmmad", "mohmad", "muhmad", "mohammd", "mahammad", "mohd", "mohmd", "md", "mhd", "emdi");
                c(fu0, "ahmad", "ahmed", "ahamad", "ahamed", "ahemad");
                c(fu0, "datta", "dutta");
                c(fu0, "datt", "dutt");
                c(fu0, "siddiki", "siddiqui", "siddique", "sidiqi");
                c(fu0, "faruki", "farooqui", "faruqui", "farooqi");
                return fu0.b();
            case TYPE_SINT64_VALUE:
                FU0 fu1 = new FU0();
                e(fu1, "sir", "सर", "স্যার", "সার");
                e(fu1, "madam", "मैडम", "मेडम", "ম্যাডাম", "মেডাম");
                e(fu1, "mam", "मैम", "मेम", "ম্যাম");
                e(fu1, "uncle", "अंकल", "अन्कल", "আঙ্কেল", "আংকেল");
                e(fu1, "aunty", "आंटी", "आन्टी", "ऑन्टी", "ऑंटी", "আন্টি");
                e(fu1, "doctor", "डॉक्टर", "डाक्टर", "ডাক্তার", "ডক্টর");
                e(fu1, "baby", "बेबी", "बेबि", "বেবি", "বেবী");
                e(fu1, "wife", "वाइफ", "वाईफ");
                e(fu1, "husband", "हस्बैंड", "हसबैंड", "हस्बेंड");
                e(fu1, "hubby", "हबी");
                e(fu1, "dad", "डैड", "डेड");
                e(fu1, "daddy", "डैडी", "डेडी");
                e(fu1, "brother", "ब्रदर");
                e(fu1, "sister", "सिस्टर");
                e(fu1, "friend", "फ्रेंड", "फ्रैंड", "फ्रेन्ड");
                e(fu1, "heart", "हार्ट");
                e(fu1, "life", "लाइफ", "लाईफ");
                e(fu1, "dear", "डियर", "डीयर");
                e(fu1, "home", "होम");
                e(fu1, "office", "ऑफिस", "आफिस", "অফিস");
                e(fu1, "teacher", "टीचर");
                e(fu1, "driver", "ड्राइवर", "ड्राईवर");
                e(fu1, "customer", "कस्टमर");
                e(fu1, "care", "केयर");
                e(fu1, "number", "नंबर", "नम्बर");
                e(fu1, "new", "न्यू");
                e(fu1, "store", "स्टोर");
                e(fu1, "bank", "बैंक");
                e(fu1, "airtel", "एयरटेल");
                e(fu1, "phone", "फोन");
                e(fu1, "mobile", "मोबाइल", "मोबाईल");
                e(fu1, "hunter", "हंटर", "हन्टर", "হান্টার");
                e(fu1, "group", "ग्रुप");
                e(fu1, "college", "कॉलेज", "कालेज");
                e(fu1, "school", "स्कूल");
                e(fu1, "master", "मास्टर");
                e(fu1, "manager", "मैनेजर", "मेनेजर");
                e(fu1, "owner", "ओनर");
                return fu1.b();
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                HashMap map = new HashMap();
                Object it3 = ((GU0) C8451vS.c.entrySet()).iterator();
                while (((AbstractC5212jM) it3).hasNext()) {
                    Map.Entry entry = (Map.Entry) ((DU0) it3).next();
                    String str = (String) entry.getKey();
                    EnumC8183uS enumC8183uS = (EnumC8183uS) entry.getValue();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= str.length()) {
                            String strG = AbstractC8538vl1.g(str);
                            if (strG.length() == 0) {
                            }
                            if (!map.containsKey(strG)) {
                                map.put(strG, enumC8183uS);
                            }
                            if (map.get(strG) == enumC8183uS) {
                            }
                            map.put(strG, null);
                            break;
                            break;
                        }
                        if (str.charAt(i3) >= 128) {
                        }
                        i3++;
                        break;
                        break;
                    }
                }
                return map;
            case 20:
                return Boolean.TRUE;
            case 21:
                return Boolean.FALSE;
            case 22:
                return T03.h(Boolean.FALSE, H53.Y);
            case 23:
                return T03.h(Boolean.FALSE, H53.Y);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C4005eq1 c4005eq1 = new C4005eq1();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                c4005eq1.b(20L, timeUnit);
                return AbstractC0094Ax.c(c4005eq1, 90L, timeUnit, c4005eq1);
            case 25:
                C4005eq1 c4005eq2 = new C4005eq1();
                TimeUnit timeUnit2 = TimeUnit.SECONDS;
                c4005eq2.b(6L, timeUnit2);
                c4005eq2.e(12L, timeUnit2);
                c4005eq2.f(12L, timeUnit2);
                c4005eq2.a(15L, timeUnit2);
                return new C4273fq1(c4005eq2);
            case 26:
                C4005eq1 c4005eq3 = new C4005eq1();
                TimeUnit timeUnit3 = TimeUnit.SECONDS;
                c4005eq3.b(8L, timeUnit3);
                c4005eq3.e(40L, timeUnit3);
                c4005eq3.a(120L, timeUnit3);
                return new C4273fq1(c4005eq3);
            case 27:
                return T03.h(null, H53.Y);
            case 28:
                return Boolean.FALSE;
            default:
                return new C0612Fw1();
        }
    }
}
