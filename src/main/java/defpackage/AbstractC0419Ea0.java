package defpackage;

import android.app.KeyguardManager;
import android.content.Context;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: Ea0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0419Ea0 {
    public static final long a = Qh3.d(4281652121L);
    public static final /* synthetic */ int b = 0;

    /* JADX WARN: Code duplicated, block: B:101:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:102:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:105:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:108:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:111:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:113:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:114:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:116:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:119:0x0200  */
    /* JADX WARN: Code duplicated, block: B:123:0x021e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0226  */
    /* JADX WARN: Code duplicated, block: B:126:0x0228  */
    /* JADX WARN: Code duplicated, block: B:130:0x0246  */
    /* JADX WARN: Code duplicated, block: B:131:0x0253  */
    /* JADX WARN: Code duplicated, block: B:134:0x02aa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:135:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:138:0x02d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:139:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:142:0x0355  */
    /* JADX WARN: Code duplicated, block: B:145:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:147:0x03af  */
    /* JADX WARN: Code duplicated, block: B:148:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:151:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:153:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:156:0x042b  */
    /* JADX WARN: Code duplicated, block: B:158:0x0432  */
    /* JADX WARN: Code duplicated, block: B:159:0x0436  */
    /* JADX WARN: Code duplicated, block: B:162:0x0443  */
    /* JADX WARN: Code duplicated, block: B:164:0x0451  */
    /* JADX WARN: Code duplicated, block: B:167:0x050b  */
    /* JADX WARN: Code duplicated, block: B:169:0x0518  */
    /* JADX WARN: Code duplicated, block: B:172:0x0569  */
    /* JADX WARN: Code duplicated, block: B:173:0x0570  */
    /* JADX WARN: Code duplicated, block: B:175:0x0579  */
    /* JADX WARN: Code duplicated, block: B:177:0x057c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:178:0x057e  */
    /* JADX WARN: Code duplicated, block: B:180:0x0581  */
    /* JADX WARN: Code duplicated, block: B:182:0x0589  */
    /* JADX WARN: Code duplicated, block: B:184:0x058c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:185:0x058e  */
    /* JADX WARN: Code duplicated, block: B:186:0x0592  */
    /* JADX WARN: Code duplicated, block: B:187:0x0596  */
    /* JADX WARN: Code duplicated, block: B:188:0x059a  */
    /* JADX WARN: Code duplicated, block: B:189:0x059f  */
    /* JADX WARN: Code duplicated, block: B:190:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:191:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:192:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:195:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:197:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:200:0x0651  */
    /* JADX WARN: Code duplicated, block: B:202:0x0658  */
    /* JADX WARN: Code duplicated, block: B:204:0x0660  */
    /* JADX WARN: Code duplicated, block: B:207:0x0672  */
    /* JADX WARN: Code duplicated, block: B:209:0x0680  */
    /* JADX WARN: Code duplicated, block: B:214:0x06a0  */
    /* JADX WARN: Code duplicated, block: B:216:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:218:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:220:0x06b9  */
    /* JADX WARN: Code duplicated, block: B:222:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:223:0x06c0  */
    /* JADX WARN: Code duplicated, block: B:224:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:225:0x06c8  */
    /* JADX WARN: Code duplicated, block: B:228:0x073b  */
    /* JADX WARN: Code duplicated, block: B:229:0x0783  */
    /* JADX WARN: Code duplicated, block: B:232:0x0800  */
    /* JADX WARN: Code duplicated, block: B:233:0x0803  */
    /* JADX WARN: Code duplicated, block: B:236:0x0863  */
    /* JADX WARN: Code duplicated, block: B:240:0x0875  */
    /* JADX WARN: Code duplicated, block: B:243:0x0898  */
    /* JADX WARN: Code duplicated, block: B:245:0x089f  */
    /* JADX WARN: Code duplicated, block: B:247:0x08a7  */
    /* JADX WARN: Code duplicated, block: B:250:0x08b7  */
    /* JADX WARN: Code duplicated, block: B:252:0x08c5  */
    /* JADX WARN: Code duplicated, block: B:257:0x08dc  */
    /* JADX WARN: Code duplicated, block: B:260:0x0927  */
    /* JADX WARN: Code duplicated, block: B:263:0x0932  */
    /* JADX WARN: Code duplicated, block: B:265:0x094e  */
    /* JADX WARN: Code duplicated, block: B:266:0x0950  */
    /* JADX WARN: Code duplicated, block: B:269:0x0957  */
    /* JADX WARN: Code duplicated, block: B:271:0x095b  */
    /* JADX WARN: Code duplicated, block: B:273:0x0996  */
    /* JADX WARN: Code duplicated, block: B:275:0x09a2  */
    /* JADX WARN: Code duplicated, block: B:277:0x09d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:278:0x09d4  */
    /* JADX WARN: Code duplicated, block: B:280:0x09fe  */
    /* JADX WARN: Code duplicated, block: B:282:0x0a0a  */
    /* JADX WARN: Code duplicated, block: B:284:0x0a87  */
    /* JADX WARN: Code duplicated, block: B:288:0x0ac6  */
    /* JADX WARN: Code duplicated, block: B:290:0x0adb  */
    /* JADX WARN: Code duplicated, block: B:292:0x0adf  */
    /* JADX WARN: Code duplicated, block: B:294:0x0ae3  */
    /* JADX WARN: Code duplicated, block: B:296:0x0ae9  */
    /* JADX WARN: Code duplicated, block: B:298:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0096  */
    /* JADX WARN: Code duplicated, block: B:47:0x009d  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:63:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:77:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:79:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:82:0x0122  */
    /* JADX WARN: Code duplicated, block: B:85:0x013a  */
    /* JADX WARN: Code duplicated, block: B:88:0x014f  */
    /* JADX WARN: Code duplicated, block: B:90:0x015e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:93:0x0163  */
    /* JADX WARN: Code duplicated, block: B:95:0x016b  */
    /* JADX WARN: Code duplicated, block: B:98:0x018d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v31, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r90v0, types: [sQ] */
    public static final void a(String str, String str2, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, InterfaceC3170bi1 interfaceC3170bi1, String str3, InterfaceC0035Ai0 interfaceC0035Ai2, String str4, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        String str5;
        int i4;
        InterfaceC0035Ai0 interfaceC0035Ai3;
        int i5;
        int i6;
        String str6;
        int i7;
        int i8;
        C2527Yh1 c2527Yh1;
        String str7;
        InterfaceC0035Ai0 interfaceC0035Ai4;
        Context context;
        Context applicationContext;
        InterfaceC6289nN0 interfaceC6289nN0;
        Object objQ;
        WU wu;
        Object objQ2;
        C0835Ia0 c0835Ia0;
        Object objI;
        VQ0 vq0;
        InterfaceC6123mk1 interfaceC6123mk1B;
        InterfaceC6123mk1 interfaceC6123mk1O;
        Object objQ3;
        EnumC8421vK1 enumC8421vK1;
        H53 h53;
        InterfaceC6123mk1 interfaceC6123mk1;
        Object objI2;
        InterfaceC6123mk1 interfaceC6123mk2;
        Object objI3;
        InterfaceC6123mk1 interfaceC6123mk3;
        InterfaceC0035Ai0 interfaceC0035Ai5;
        Object objI4;
        InterfaceC6123mk1 interfaceC6123mk4;
        Object objI5;
        boolean zBooleanValue;
        Object objQ4;
        InterfaceC6123mk1 interfaceC6123mk5;
        Object objQ5;
        Context context2;
        InterfaceC6123mk1 interfaceC6123mk1O2;
        boolean zG;
        Object objQ6;
        BU0 bu0G;
        boolean zG2;
        Object objQ7;
        InterfaceC0139Bi0 interfaceC0139Bi0;
        Object objQ8;
        MM mmA;
        int i9;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C4643hD0 c4643hD0;
        InterfaceC5041ii interfaceC5041ii;
        MP mp;
        MP mp2;
        MP mp3;
        MP mp4;
        GD0 gd0;
        float f;
        C1413Np c1413Np;
        InterfaceC2611Zc1 interfaceC2611Zc1E;
        int i10;
        AB1 ab1N2;
        InterfaceC3170bi1 interfaceC3170bi1C2;
        float f2;
        MP mp5;
        String str8;
        String strJ;
        EnumC8421vK1 enumC8421vK2;
        YQ0 yq0;
        int iOrdinal;
        int i11;
        int iC;
        long j;
        float f3;
        C2527Yh1 c2527Yh2;
        InterfaceC2611Zc1 interfaceC2611Zc1E2;
        int i12;
        AB1 ab1N3;
        InterfaceC3170bi1 interfaceC3170bi1C3;
        C4643hD0 c4643hD1;
        MP mp6;
        MP mp7;
        int iOrdinal2;
        MP mp8;
        InterfaceC5041ii interfaceC5041ii2;
        Context context3;
        boolean z;
        boolean z2;
        ?? r3;
        String str9;
        C2527Yh1 c2527Yh3;
        C2527Yh1 c2527Yh4;
        float f4;
        ?? r6;
        MM mmA2;
        int i13;
        AB1 ab1N4;
        InterfaceC3170bi1 interfaceC3170bi1C4;
        InterfaceC6123mk1 interfaceC6123mk6;
        InterfaceC0035Ai0 interfaceC0035Ai6;
        String str10;
        InterfaceC6123mk1 interfaceC6123mk7;
        C2527Yh1 c2527Yh5;
        C2527Yh1 c2527Yh6;
        String strJ2;
        boolean zG3;
        Object objQ9;
        InterfaceC3170bi1 interfaceC3170bi2;
        String str11;
        InterfaceC0035Ai0 interfaceC0035Ai7;
        String str12;
        ?? r7;
        Object objQ10;
        int iOrdinal3;
        int i14;
        boolean z3;
        Object systemService;
        KeyguardManager keyguardManager;
        boolean z4;
        boolean z5;
        BO1 bo1V;
        EnumC8421vK1 enumC8421vK3 = EnumC8421vK1.P;
        Object obj = C6300nQ.a;
        c7639sQ.d0(-1946759353);
        if ((i & 14) == 0) {
            i3 = i | (c7639sQ.g(str) ? 4 : 2);
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= c7639sQ.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai1) ? 2048 : 1024;
        }
        int i15 = i3;
        int i16 = i15 | 24576;
        int i17 = 32 & i2;
        if (i17 == 0) {
            if ((458752 & i) == 0) {
                str5 = str3;
                i16 |= c7639sQ.g(str5) ? 131072 : 65536;
            }
            i4 = i2 & 64;
            if (i4 != 0) {
                i16 |= 1572864;
                interfaceC0035Ai3 = interfaceC0035Ai2;
            } else {
                interfaceC0035Ai3 = interfaceC0035Ai2;
                if ((i & 3670016) == 0) {
                    if (c7639sQ.i(interfaceC0035Ai3)) {
                        i5 = 1048576;
                    } else {
                        i5 = 524288;
                    }
                    i16 |= i5;
                }
            }
            i6 = 128 & i2;
            if (i6 != 0) {
                i16 |= 12582912;
                str6 = str4;
            } else {
                str6 = str4;
                if ((i & 29360128) == 0) {
                    if (c7639sQ.g(str6)) {
                        i7 = 8388608;
                    } else {
                        i7 = 4194304;
                    }
                    i16 |= i7;
                }
            }
            i8 = i16;
            if ((i8 & 23967451) == 4793490 || !c7639sQ.F()) {
                c2527Yh1 = C2527Yh1.b;
                if (i17 != 0) {
                    str7 = null;
                } else {
                    str7 = str5;
                }
                if (i4 != 0) {
                    interfaceC0035Ai4 = null;
                } else {
                    interfaceC0035Ai4 = interfaceC0035Ai3;
                }
                if (i6 != 0) {
                    str6 = null;
                }
                context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
                applicationContext = context.getApplicationContext();
                interfaceC6289nN0 = (InterfaceC6289nN0) c7639sQ.l(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
                InterfaceC2142Up0 interfaceC2142Up0 = (InterfaceC2142Up0) c7639sQ.l(CQ.j);
                objQ = c7639sQ.Q();
                if (objQ == obj) {
                    objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
                }
                wu = ((DQ) objQ).O;
                c7639sQ.b0(-621435410);
                objQ2 = c7639sQ.Q();
                if (objQ2 == obj) {
                    objQ2 = C0835Ia0.b.m(applicationContext);
                    c7639sQ.l0(objQ2);
                }
                c0835Ia0 = (C0835Ia0) objQ2;
                objI = AbstractC9355yo2.i(-621429150, c7639sQ, false);
                if (objI == obj) {
                    if (c0835Ia0.a.getBoolean("liveness", true) && interfaceC0035Ai4 == null) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    objI = new VQ0(z5);
                    c7639sQ.l0(objI);
                }
                vq0 = (VQ0) objI;
                c7639sQ.r(false);
                interfaceC6123mk1B = T03.b(vq0.h, c7639sQ);
                interfaceC6123mk1O = T03.o(interfaceC0035Ai0, c7639sQ);
                c7639sQ.b0(-621423788);
                objQ3 = c7639sQ.Q();
                enumC8421vK1 = EnumC8421vK1.O;
                h53 = H53.Y;
                if (objQ3 == obj) {
                    objQ3 = T03.h(enumC8421vK1, h53);
                    c7639sQ.l0(objQ3);
                }
                interfaceC6123mk1 = (InterfaceC6123mk1) objQ3;
                objI2 = AbstractC9355yo2.i(-621421520, c7639sQ, false);
                if (objI2 == obj) {
                    objI2 = T03.h(null, h53);
                    c7639sQ.l0(objI2);
                }
                interfaceC6123mk2 = (InterfaceC6123mk1) objI2;
                objI3 = AbstractC9355yo2.i(-621419694, c7639sQ, false);
                if (objI3 == obj) {
                    objI3 = T03.h(null, h53);
                    c7639sQ.l0(objI3);
                }
                interfaceC6123mk3 = (InterfaceC6123mk1) objI3;
                interfaceC0035Ai5 = interfaceC0035Ai4;
                objI4 = AbstractC9355yo2.i(-621417814, c7639sQ, false);
                if (objI4 == obj) {
                    objI4 = T03.h(Boolean.FALSE, h53);
                    c7639sQ.l0(objI4);
                }
                interfaceC6123mk4 = (InterfaceC6123mk1) objI4;
                objI5 = AbstractC9355yo2.i(-621416138, c7639sQ, false);
                if (objI5 == obj) {
                    systemService = applicationContext.getSystemService("keyguard");
                    if (systemService instanceof KeyguardManager) {
                        keyguardManager = (KeyguardManager) systemService;
                    } else {
                        keyguardManager = null;
                    }
                    if (keyguardManager == null && keyguardManager.isDeviceSecure()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objI5 = Boolean.valueOf(z4);
                    c7639sQ.l0(objI5);
                }
                zBooleanValue = ((Boolean) objI5).booleanValue();
                c7639sQ.r(false);
                c7639sQ.b0(-621413700);
                objQ4 = c7639sQ.Q();
                if (objQ4 == obj) {
                    if (AbstractC4986iW.d(context, "android.permission.CAMERA") == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objQ4 = AbstractC1329Mu.b(z3, h53, c7639sQ);
                }
                interfaceC6123mk5 = (InterfaceC6123mk1) objQ4;
                c7639sQ.r(false);
                I2 i18 = new I2(6);
                c7639sQ.b0(-621405794);
                objQ5 = c7639sQ.Q();
                if (objQ5 == obj) {
                    objQ5 = new C7540s3(interfaceC6123mk5, 28);
                    c7639sQ.l0(objQ5);
                }
                c7639sQ.r(false);
                BU0 bu0G2 = AbstractC7837t83.g(i18, (InterfaceC0139Bi0) objQ5, c7639sQ, 56);
                C0003Aa0 c0003Aa0 = new C0003Aa0(context, c0835Ia0, vq0, wu, str2, interfaceC6123mk1O, interfaceC6123mk4, interfaceC6123mk2, applicationContext, interfaceC6123mk3);
                c7639sQ.b0(529770389);
                context2 = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
                interfaceC6123mk1O2 = T03.o(c0003Aa0, c7639sQ);
                I2 i19 = new I2(7);
                c7639sQ.b0(-464903137);
                zG = c7639sQ.g(interfaceC6123mk1O2);
                objQ6 = c7639sQ.Q();
                if (zG || objQ6 == obj) {
                    objQ6 = new C8731wV(interfaceC6123mk1O2, 1);
                    c7639sQ.l0(objQ6);
                }
                c7639sQ.r(false);
                bu0G = AbstractC7837t83.g(i19, (InterfaceC0139Bi0) objQ6, c7639sQ, 8);
                c7639sQ.b0(-464895377);
                zG2 = c7639sQ.g(context2);
                objQ7 = c7639sQ.Q();
                if (zG2 || objQ7 == obj) {
                    objQ7 = new A1(context2, interfaceC6123mk1O2, bu0G, 15);
                    c7639sQ.l0(objQ7);
                }
                interfaceC0139Bi0 = (InterfaceC0139Bi0) objQ7;
                c7639sQ.r(false);
                c7639sQ.r(false);
                Boolean bool = (Boolean) interfaceC6123mk5.getValue();
                bool.getClass();
                A03.e(c7639sQ, new C7680sa0(bu0G2, interfaceC6123mk5, interfaceC6123mk1, applicationContext, vq0, null), bool);
                A03.e(c7639sQ, new C7948ta0(vq0, interfaceC6123mk1, null), (EnumC8421vK1) interfaceC6123mk1.getValue());
                A03.e(c7639sQ, new C8484va0(interfaceC2142Up0, c0835Ia0, vq0, interfaceC6123mk1B, str2, interfaceC6123mk1O, interfaceC6123mk4, interfaceC6123mk2, wu, applicationContext, null), ((YQ0) interfaceC6123mk1B.getValue()).a);
                InterfaceC3170bi1 interfaceC3170bi1A = a.a(d.c, AbstractC5386k03.e(), null, 6);
                c7639sQ.b0(-621293425);
                objQ8 = c7639sQ.Q();
                if (objQ8 == obj) {
                    objQ8 = AbstractC1329Mu.a(c7639sQ);
                }
                c7639sQ.r(false);
                InterfaceC3170bi1 interfaceC3170bi1N = androidx.compose.foundation.layout.a.n(AbstractC9058xh3.d(a.d(interfaceC3170bi1A, (C1703Qj1) objQ8, null, false, null, null, BQ.r0, 28), AbstractC9058xh3.c(0, c7639sQ, 0, 1)), 22, 18);
                mmA = KM.a(AbstractC8255ui.c, C8289uq0.b0, c7639sQ, 48);
                i9 = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
                InterfaceC5228jQ.g.getClass();
                c4643hD0 = C4962iQ.b;
                interfaceC5041ii = c7639sQ.a;
                if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                mp = C4962iQ.f;
                Ve3.g(c7639sQ, mp, mmA);
                mp2 = C4962iQ.e;
                Ve3.g(c7639sQ, mp2, ab1N);
                mp3 = C4962iQ.g;
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i9))) {
                    AbstractC6494o8.n(i9, c7639sQ, i9, mp3);
                }
                mp4 = C4962iQ.d;
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh1, 52);
                QW1 qw1 = RW1.a;
                InterfaceC3170bi1 interfaceC3170bi1A2 = AbstractC7183qh3.a(interfaceC3170bi1L, qw1);
                long jB = C8427vM.b(0.22f, AbstractC5386k03.f().k);
                gd0 = AbstractC5416k63.a;
                InterfaceC3170bi1 interfaceC3170bi1B = a.b(interfaceC3170bi1A2, jB, gd0);
                f = 2;
                InterfaceC3170bi1 interfaceC3170bi1B2 = C4401gJ2.b(f, AbstractC5386k03.f().k, interfaceC3170bi1B, qw1);
                c1413Np = C8289uq0.S;
                interfaceC2611Zc1E = AbstractC1837Rr.e(c1413Np, false);
                i10 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B2);
                if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
                Ve3.g(c7639sQ, mp2, ab1N2);
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i10))) {
                    AbstractC6494o8.n(i10, c7639sQ, i10, mp3);
                }
                Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                AbstractC3760dw0.a(AbstractC3707di3.d(), null, d.l(c2527Yh1, 26), AbstractC5386k03.f().p, c7639sQ, 432, 0);
                c7639sQ.r(true);
                f2 = 10;
                mp5 = mp4;
                str8 = str6;
                DA2.b(PU1.d(c2527Yh1, f2, c7639sQ, R.string.settings_safety_lock_label, c7639sQ), null, AbstractC5386k03.f().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.P(), c7639sQ, 0, 0, 65530);
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
                c7639sQ.b0(-1869291795);
                if (str7 == null) {
                    strJ = AbstractC5952m63.j(R.string.settings_safety_lock_heading, new Object[]{str}, c7639sQ);
                } else {
                    strJ = str7;
                }
                c7639sQ.r(false);
                DA2.b(strJ, null, AbstractC5386k03.f().p, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ, 0, 0, 65018);
                enumC8421vK2 = (EnumC8421vK1) AbstractC6494o8.i(c2527Yh1, 4, c7639sQ, interfaceC6123mk1);
                yq0 = (YQ0) interfaceC6123mk1B.getValue();
                if (enumC8421vK2 != enumC8421vK3) {
                    i11 = R.string.settings_safety_lock_unavailable_now;
                } else {
                    iOrdinal = yq0.a.ordinal();
                    if (iOrdinal == 2) {
                        i11 = R.string.settings_safety_lock_turn_head;
                    } else if (iOrdinal == 3) {
                        i11 = R.string.settings_safety_lock_passed;
                    } else if (iOrdinal == 4) {
                        i11 = R.string.settings_safety_lock_not_recognised;
                    } else if (iOrdinal != 5) {
                        iC = AbstractC0094Ax.C(yq0.b);
                        if (iC == 0) {
                            i11 = R.string.settings_safety_lock_look_at_camera;
                        } else if (iC == 1) {
                            i11 = R.string.settings_safety_lock_come_closer;
                        } else if (iC != 4) {
                            i11 = R.string.settings_safety_lock_hold_still;
                        } else {
                            i11 = R.string.settings_safety_lock_looking_for_owner;
                        }
                    } else {
                        i11 = R.string.settings_safety_lock_timed_out;
                    }
                }
                String strI = AbstractC5952m63.i(i11, c7639sQ);
                if (((YQ0) interfaceC6123mk1B.getValue()).a == EnumC1651Pw1.R) {
                    j = a;
                } else {
                    j = AbstractC5386k03.f().q;
                }
                DA2.b(strI, null, j, 0L, null, C1794Rg0.U, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ, 196608, 0, 64986);
                f3 = 14;
                c2527Yh2 = c2527Yh1;
                InterfaceC3170bi1 interfaceC3170bi1B3 = a.b(AbstractC7183qh3.a(androidx.compose.foundation.layout.a.e(AbstractC9355yo2.f(c2527Yh2, f3, c7639sQ, c2527Yh2, 0.86f), 0.75f), RW1.b(28)), C8427vM.b, gd0);
                interfaceC2611Zc1E2 = AbstractC1837Rr.e(c1413Np, false);
                i12 = c7639sQ.P;
                ab1N3 = c7639sQ.n();
                interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B3);
                if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c4643hD1 = c4643hD0;
                    c7639sQ.m(c4643hD1);
                } else {
                    c4643hD1 = c4643hD0;
                    c7639sQ.o0();
                }
                mp6 = mp;
                Ve3.g(c7639sQ, mp6, interfaceC2611Zc1E2);
                Ve3.g(c7639sQ, mp2, ab1N3);
                if (c7639sQ.O && AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i12))) {
                    mp7 = mp3;
                } else {
                    mp7 = mp3;
                    AbstractC6494o8.n(i12, c7639sQ, i12, mp7);
                }
                Ve3.g(c7639sQ, mp5, interfaceC3170bi1C3);
                iOrdinal2 = ((EnumC8421vK1) interfaceC6123mk1.getValue()).ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 != 1) {
                        c7639sQ.b0(-1193388122);
                        iOrdinal3 = ((EnumC8421vK1) interfaceC6123mk1.getValue()).ordinal();
                        if (iOrdinal3 == 2) {
                            i14 = R.string.settings_safety_lock_need_camera;
                        } else if (iOrdinal3 == 3) {
                            i14 = R.string.settings_safety_lock_no_owner;
                        } else if (iOrdinal3 != 4) {
                            i14 = R.string.settings_safety_lock_engine_failed;
                        } else {
                            i14 = R.string.settings_safety_lock_no_model;
                        }
                        mp8 = mp2;
                        interfaceC5041ii2 = interfaceC5041ii;
                        DA2.b(AbstractC5952m63.i(i14, c7639sQ), androidx.compose.foundation.layout.a.m(c2527Yh2, 24), AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 48, 0, 65016);
                        c7639sQ.r(false);
                        z = false;
                        context3 = applicationContext;
                    } else {
                        mp7 = mp7;
                        f3 = f3;
                        mp8 = mp2;
                        mp5 = mp5;
                        mp6 = mp6;
                        c4643hD1 = c4643hD1;
                        interfaceC5041ii2 = interfaceC5041ii;
                        c2527Yh2 = c2527Yh2;
                        c7639sQ.b0(-1193864778);
                        b(!((YQ0) interfaceC6123mk1B.getValue()).a.a(), interfaceC6289nN0, new C1(29, applicationContext, vq0), c7639sQ, 64);
                        c((YQ0) interfaceC6123mk1B.getValue(), c7639sQ, 0);
                        c7639sQ.r(false);
                        r3 = 0;
                        context3 = applicationContext;
                        z2 = true;
                    }
                    c7639sQ.r(z2);
                    str9 = (String) interfaceC6123mk3.getValue();
                    c7639sQ.b0(-1869240377);
                    if (str9 == null) {
                        c2527Yh3 = c2527Yh2;
                    } else {
                        C2527Yh1 c2527Yh7 = c2527Yh2;
                        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh7, 8));
                        c2527Yh3 = c2527Yh7;
                        DA2.b(str9, null, AbstractC5386k03.f().o, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65018);
                    }
                    c7639sQ.r(r3);
                    c2527Yh4 = c2527Yh3;
                    if (((YQ0) AbstractC6494o8.i(c2527Yh4, 16, c7639sQ, interfaceC6123mk1B)).a != EnumC1651Pw1.S || ((YQ0) interfaceC6123mk1B.getValue()).a == EnumC1651Pw1.T) {
                        f4 = 0.86f;
                        r6 = 1;
                    } else {
                        r6 = r3;
                        f4 = 0.86f;
                    }
                    InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh4, f4);
                    mmA2 = KM.a(AbstractC8255ui.g(f2), C8289uq0.a0, c7639sQ, 6);
                    i13 = c7639sQ.P;
                    ab1N4 = c7639sQ.n();
                    interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
                    if (interfaceC5041ii2 instanceof InterfaceC5041ii) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD1);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, mp6, mmA2);
                    Ve3.g(c7639sQ, mp8, ab1N4);
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i13))) {
                        AbstractC6494o8.n(i13, c7639sQ, i13, mp7);
                    }
                    Ve3.g(c7639sQ, mp5, interfaceC3170bi1C4);
                    c7639sQ.b0(-1008305199);
                    if (r6 == 0 && ((EnumC8421vK1) interfaceC6123mk1.getValue()) == enumC8421vK3) {
                        C2175Ux1 c2175Ux1 = AbstractC0186Bu.a;
                        interfaceC6123mk6 = interfaceC6123mk3;
                        IH.c(new D1(29, vq0, interfaceC6123mk3), d.d(c2527Yh4, 1.0f), false, RW1.b(f3), AbstractC0186Bu.a(AbstractC5386k03.f().k, 0L, 0L, 0L, c7639sQ, 14), null, null, null, null, AbstractC8971xO.a, c7639sQ, 805306416, 484);
                    } else {
                        interfaceC6123mk6 = interfaceC6123mk3;
                    }
                    c7639sQ.r(r3);
                    if (interfaceC0035Ai5 != null) {
                        c7639sQ.b0(-1192235325);
                        QW1 qw1B = RW1.b(f3);
                        c2527Yh6 = c2527Yh4;
                        InterfaceC3170bi1 interfaceC3170bi1D2 = d.d(c2527Yh6, 1.0f);
                        c7639sQ.b0(-1008288671);
                        if ((i8 & 3670016) == 1048576) {
                            r7 = 1;
                        } else {
                            r7 = r3;
                        }
                        objQ10 = c7639sQ.Q();
                        if (r7 == 0 || objQ10 == obj) {
                            objQ10 = new C6216n6(interfaceC0035Ai5, interfaceC6123mk6, 3);
                            c7639sQ.l0(objQ10);
                        }
                        c7639sQ.r(r3);
                        str10 = str8;
                        interfaceC0035Ai6 = interfaceC0035Ai5;
                        IH.g((InterfaceC0035Ai0) objQ10, interfaceC3170bi1D2, false, qw1B, null, null, null, null, null, ZF2.m(-980568735, c7639sQ, new C8752wa0(str8, r3)), c7639sQ, 805306416, 500);
                        c7639sQ.r(r3);
                    } else {
                        interfaceC0035Ai6 = interfaceC0035Ai5;
                        str10 = str8;
                        interfaceC6123mk7 = interfaceC6123mk6;
                        if (zBooleanValue) {
                            c7639sQ.b0(-1191904059);
                            strJ2 = AbstractC5952m63.j(R.string.settings_safety_lock_open_title, new Object[]{str}, c7639sQ);
                            QW1 qw1B2 = RW1.b(f3);
                            InterfaceC3170bi1 interfaceC3170bi1D3 = d.d(c2527Yh4, 1.0f);
                            c7639sQ.b0(-1008275028);
                            zG3 = c7639sQ.g(interfaceC0139Bi0) | c7639sQ.g(strJ2);
                            objQ9 = c7639sQ.Q();
                            if (zG3 || objQ9 == obj) {
                                objQ9 = new C9020xa0(interfaceC0139Bi0, strJ2, interfaceC6123mk7, r3);
                                c7639sQ.l0(objQ9);
                            }
                            c7639sQ.r(r3);
                            IH.g((InterfaceC0035Ai0) objQ9, interfaceC3170bi1D3, false, qw1B2, null, null, null, null, null, AbstractC8971xO.b, c7639sQ, 805306416, 500);
                            c7639sQ.r(r3);
                            c2527Yh6 = c2527Yh4;
                        } else {
                            if (((EnumC8421vK1) interfaceC6123mk1.getValue()) != enumC8421vK1) {
                                c7639sQ.b0(-1191448576);
                                DA2.b(AbstractC5952m63.i(R.string.settings_safety_lock_no_screen_lock, c7639sQ), null, AbstractC5386k03.f().m, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65018);
                                c2527Yh5 = c2527Yh4;
                                IH.g(new FR(str2, vq0, interfaceC6123mk1O, interfaceC6123mk4, interfaceC6123mk2, wu, context3), d.d(c2527Yh4, 1.0f), false, RW1.b(f3), null, null, null, null, null, AbstractC8971xO.c, c7639sQ, 805306416, 500);
                                c7639sQ.r(r3);
                            } else {
                                c2527Yh5 = c2527Yh4;
                                c7639sQ.b0(-1190591364);
                                c7639sQ.r(r3);
                            }
                            c2527Yh6 = c2527Yh5;
                        }
                    }
                    AbstractC6905pf3.c(interfaceC0035Ai1, d.d(c2527Yh6, 1.0f), false, null, null, null, null, null, null, AbstractC8971xO.d, c7639sQ, ((i8 >> 9) & 14) | 805306416, 508);
                    c7639sQ.r(true);
                    c7639sQ.r(true);
                    interfaceC3170bi2 = c2527Yh6;
                    str11 = str10;
                    interfaceC0035Ai7 = interfaceC0035Ai6;
                    str12 = str7;
                } else {
                    mp8 = mp2;
                    interfaceC5041ii2 = interfaceC5041ii;
                    c7639sQ.b0(-1008332699);
                    context3 = applicationContext;
                    z = false;
                    DA2.b(AbstractC5952m63.i(R.string.settings_safety_lock_getting_ready, c7639sQ), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65530);
                    c7639sQ.r(false);
                }
                z2 = true;
                r3 = z;
                c7639sQ.r(z2);
                str9 = (String) interfaceC6123mk3.getValue();
                c7639sQ.b0(-1869240377);
                if (str9 == null) {
                    c2527Yh3 = c2527Yh2;
                } else {
                    C2527Yh1 c2527Yh8 = c2527Yh2;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh8, 8));
                    c2527Yh3 = c2527Yh8;
                    DA2.b(str9, null, AbstractC5386k03.f().o, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65018);
                }
                c7639sQ.r(r3);
                c2527Yh4 = c2527Yh3;
                if (((YQ0) AbstractC6494o8.i(c2527Yh4, 16, c7639sQ, interfaceC6123mk1B)).a != EnumC1651Pw1.S) {
                    f4 = 0.86f;
                    r6 = 1;
                } else {
                    f4 = 0.86f;
                    r6 = 1;
                }
                InterfaceC3170bi1 interfaceC3170bi1D4 = d.d(c2527Yh4, f4);
                mmA2 = KM.a(AbstractC8255ui.g(f2), C8289uq0.a0, c7639sQ, 6);
                i13 = c7639sQ.P;
                ab1N4 = c7639sQ.n();
                interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D4);
                if (interfaceC5041ii2 instanceof InterfaceC5041ii) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD1);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp6, mmA2);
                Ve3.g(c7639sQ, mp8, ab1N4);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i13, c7639sQ, i13, mp7);
                } else {
                    AbstractC6494o8.n(i13, c7639sQ, i13, mp7);
                }
                Ve3.g(c7639sQ, mp5, interfaceC3170bi1C4);
                c7639sQ.b0(-1008305199);
                if (r6 == 0) {
                    interfaceC6123mk6 = interfaceC6123mk3;
                } else {
                    interfaceC6123mk6 = interfaceC6123mk3;
                }
                c7639sQ.r(r3);
                if (interfaceC0035Ai5 != null) {
                    c7639sQ.b0(-1192235325);
                    QW1 qw1B3 = RW1.b(f3);
                    c2527Yh6 = c2527Yh4;
                    InterfaceC3170bi1 interfaceC3170bi1D5 = d.d(c2527Yh6, 1.0f);
                    c7639sQ.b0(-1008288671);
                    if ((i8 & 3670016) == 1048576) {
                        r7 = 1;
                    } else {
                        r7 = r3;
                    }
                    objQ10 = c7639sQ.Q();
                    if (r7 == 0) {
                        objQ10 = new C6216n6(interfaceC0035Ai5, interfaceC6123mk6, 3);
                        c7639sQ.l0(objQ10);
                    } else {
                        objQ10 = new C6216n6(interfaceC0035Ai5, interfaceC6123mk6, 3);
                        c7639sQ.l0(objQ10);
                    }
                    c7639sQ.r(r3);
                    str10 = str8;
                    interfaceC0035Ai6 = interfaceC0035Ai5;
                    IH.g((InterfaceC0035Ai0) objQ10, interfaceC3170bi1D5, false, qw1B3, null, null, null, null, null, ZF2.m(-980568735, c7639sQ, new C8752wa0(str8, r3)), c7639sQ, 805306416, 500);
                    c7639sQ.r(r3);
                } else {
                    interfaceC0035Ai6 = interfaceC0035Ai5;
                    str10 = str8;
                    interfaceC6123mk7 = interfaceC6123mk6;
                    if (zBooleanValue) {
                        c7639sQ.b0(-1191904059);
                        strJ2 = AbstractC5952m63.j(R.string.settings_safety_lock_open_title, new Object[]{str}, c7639sQ);
                        QW1 qw1B4 = RW1.b(f3);
                        InterfaceC3170bi1 interfaceC3170bi1D6 = d.d(c2527Yh4, 1.0f);
                        c7639sQ.b0(-1008275028);
                        zG3 = c7639sQ.g(interfaceC0139Bi0) | c7639sQ.g(strJ2);
                        objQ9 = c7639sQ.Q();
                        if (zG3) {
                            objQ9 = new C9020xa0(interfaceC0139Bi0, strJ2, interfaceC6123mk7, r3);
                            c7639sQ.l0(objQ9);
                        } else {
                            objQ9 = new C9020xa0(interfaceC0139Bi0, strJ2, interfaceC6123mk7, r3);
                            c7639sQ.l0(objQ9);
                        }
                        c7639sQ.r(r3);
                        IH.g((InterfaceC0035Ai0) objQ9, interfaceC3170bi1D6, false, qw1B4, null, null, null, null, null, AbstractC8971xO.b, c7639sQ, 805306416, 500);
                        c7639sQ.r(r3);
                        c2527Yh6 = c2527Yh4;
                    } else {
                        if (((EnumC8421vK1) interfaceC6123mk1.getValue()) != enumC8421vK1) {
                            c7639sQ.b0(-1191448576);
                            DA2.b(AbstractC5952m63.i(R.string.settings_safety_lock_no_screen_lock, c7639sQ), null, AbstractC5386k03.f().m, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65018);
                            c2527Yh5 = c2527Yh4;
                            IH.g(new FR(str2, vq0, interfaceC6123mk1O, interfaceC6123mk4, interfaceC6123mk2, wu, context3), d.d(c2527Yh4, 1.0f), false, RW1.b(f3), null, null, null, null, null, AbstractC8971xO.c, c7639sQ, 805306416, 500);
                            c7639sQ.r(r3);
                        } else {
                            c2527Yh5 = c2527Yh4;
                            c7639sQ.b0(-1190591364);
                            c7639sQ.r(r3);
                        }
                        c2527Yh6 = c2527Yh5;
                    }
                }
                AbstractC6905pf3.c(interfaceC0035Ai1, d.d(c2527Yh6, 1.0f), false, null, null, null, null, null, null, AbstractC8971xO.d, c7639sQ, ((i8 >> 9) & 14) | 805306416, 508);
                c7639sQ.r(true);
                c7639sQ.r(true);
                interfaceC3170bi2 = c2527Yh6;
                str11 = str10;
                interfaceC0035Ai7 = interfaceC0035Ai6;
                str12 = str7;
            } else {
                c7639sQ.V();
                interfaceC3170bi2 = interfaceC3170bi1;
                interfaceC0035Ai7 = interfaceC0035Ai3;
                str12 = str5;
                str11 = str6;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C9288ya0(str, str2, interfaceC0035Ai0, interfaceC0035Ai1, interfaceC3170bi2, str12, interfaceC0035Ai7, str11, i, i2);
            }
        }
        i16 = 221184 | i15;
        str5 = str3;
        i4 = i2 & 64;
        if (i4 != 0) {
            i16 |= 1572864;
            interfaceC0035Ai3 = interfaceC0035Ai2;
        } else {
            interfaceC0035Ai3 = interfaceC0035Ai2;
            if ((i & 3670016) == 0) {
                if (c7639sQ.i(interfaceC0035Ai3)) {
                    i5 = 1048576;
                } else {
                    i5 = 524288;
                }
                i16 |= i5;
            }
        }
        i6 = 128 & i2;
        if (i6 != 0) {
            i16 |= 12582912;
            str6 = str4;
        } else {
            str6 = str4;
            if ((i & 29360128) == 0) {
                if (c7639sQ.g(str6)) {
                    i7 = 8388608;
                } else {
                    i7 = 4194304;
                }
                i16 |= i7;
            }
        }
        i8 = i16;
        if ((i8 & 23967451) == 4793490) {
            c2527Yh1 = C2527Yh1.b;
            if (i17 != 0) {
                str7 = null;
            } else {
                str7 = str5;
            }
            if (i4 != 0) {
                interfaceC0035Ai4 = null;
            } else {
                interfaceC0035Ai4 = interfaceC0035Ai3;
            }
            if (i6 != 0) {
                str6 = null;
            }
            context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            applicationContext = context.getApplicationContext();
            interfaceC6289nN0 = (InterfaceC6289nN0) c7639sQ.l(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            InterfaceC2142Up0 interfaceC2142Up1 = (InterfaceC2142Up0) c7639sQ.l(CQ.j);
            objQ = c7639sQ.Q();
            if (objQ == obj) {
                objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            wu = ((DQ) objQ).O;
            c7639sQ.b0(-621435410);
            objQ2 = c7639sQ.Q();
            if (objQ2 == obj) {
                objQ2 = C0835Ia0.b.m(applicationContext);
                c7639sQ.l0(objQ2);
            }
            c0835Ia0 = (C0835Ia0) objQ2;
            objI = AbstractC9355yo2.i(-621429150, c7639sQ, false);
            if (objI == obj) {
                if (c0835Ia0.a.getBoolean("liveness", true)) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                objI = new VQ0(z5);
                c7639sQ.l0(objI);
            }
            vq0 = (VQ0) objI;
            c7639sQ.r(false);
            interfaceC6123mk1B = T03.b(vq0.h, c7639sQ);
            interfaceC6123mk1O = T03.o(interfaceC0035Ai0, c7639sQ);
            c7639sQ.b0(-621423788);
            objQ3 = c7639sQ.Q();
            enumC8421vK1 = EnumC8421vK1.O;
            h53 = H53.Y;
            if (objQ3 == obj) {
                objQ3 = T03.h(enumC8421vK1, h53);
                c7639sQ.l0(objQ3);
            }
            interfaceC6123mk1 = (InterfaceC6123mk1) objQ3;
            objI2 = AbstractC9355yo2.i(-621421520, c7639sQ, false);
            if (objI2 == obj) {
                objI2 = T03.h(null, h53);
                c7639sQ.l0(objI2);
            }
            interfaceC6123mk2 = (InterfaceC6123mk1) objI2;
            objI3 = AbstractC9355yo2.i(-621419694, c7639sQ, false);
            if (objI3 == obj) {
                objI3 = T03.h(null, h53);
                c7639sQ.l0(objI3);
            }
            interfaceC6123mk3 = (InterfaceC6123mk1) objI3;
            interfaceC0035Ai5 = interfaceC0035Ai4;
            objI4 = AbstractC9355yo2.i(-621417814, c7639sQ, false);
            if (objI4 == obj) {
                objI4 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI4);
            }
            interfaceC6123mk4 = (InterfaceC6123mk1) objI4;
            objI5 = AbstractC9355yo2.i(-621416138, c7639sQ, false);
            if (objI5 == obj) {
                systemService = applicationContext.getSystemService("keyguard");
                if (systemService instanceof KeyguardManager) {
                    keyguardManager = (KeyguardManager) systemService;
                } else {
                    keyguardManager = null;
                }
                if (keyguardManager == null) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                objI5 = Boolean.valueOf(z4);
                c7639sQ.l0(objI5);
            }
            zBooleanValue = ((Boolean) objI5).booleanValue();
            c7639sQ.r(false);
            c7639sQ.b0(-621413700);
            objQ4 = c7639sQ.Q();
            if (objQ4 == obj) {
                if (AbstractC4986iW.d(context, "android.permission.CAMERA") == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objQ4 = AbstractC1329Mu.b(z3, h53, c7639sQ);
            }
            interfaceC6123mk5 = (InterfaceC6123mk1) objQ4;
            c7639sQ.r(false);
            I2 i110 = new I2(6);
            c7639sQ.b0(-621405794);
            objQ5 = c7639sQ.Q();
            if (objQ5 == obj) {
                objQ5 = new C7540s3(interfaceC6123mk5, 28);
                c7639sQ.l0(objQ5);
            }
            c7639sQ.r(false);
            BU0 bu0G3 = AbstractC7837t83.g(i110, (InterfaceC0139Bi0) objQ5, c7639sQ, 56);
            C0003Aa0 c0003Aa1 = new C0003Aa0(context, c0835Ia0, vq0, wu, str2, interfaceC6123mk1O, interfaceC6123mk4, interfaceC6123mk2, applicationContext, interfaceC6123mk3);
            c7639sQ.b0(529770389);
            context2 = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            interfaceC6123mk1O2 = T03.o(c0003Aa1, c7639sQ);
            I2 i111 = new I2(7);
            c7639sQ.b0(-464903137);
            zG = c7639sQ.g(interfaceC6123mk1O2);
            objQ6 = c7639sQ.Q();
            if (zG) {
                objQ6 = new C8731wV(interfaceC6123mk1O2, 1);
                c7639sQ.l0(objQ6);
            } else {
                objQ6 = new C8731wV(interfaceC6123mk1O2, 1);
                c7639sQ.l0(objQ6);
            }
            c7639sQ.r(false);
            bu0G = AbstractC7837t83.g(i111, (InterfaceC0139Bi0) objQ6, c7639sQ, 8);
            c7639sQ.b0(-464895377);
            zG2 = c7639sQ.g(context2);
            objQ7 = c7639sQ.Q();
            if (zG2) {
                objQ7 = new A1(context2, interfaceC6123mk1O2, bu0G, 15);
                c7639sQ.l0(objQ7);
            } else {
                objQ7 = new A1(context2, interfaceC6123mk1O2, bu0G, 15);
                c7639sQ.l0(objQ7);
            }
            interfaceC0139Bi0 = (InterfaceC0139Bi0) objQ7;
            c7639sQ.r(false);
            c7639sQ.r(false);
            Boolean bool2 = (Boolean) interfaceC6123mk5.getValue();
            bool2.getClass();
            A03.e(c7639sQ, new C7680sa0(bu0G3, interfaceC6123mk5, interfaceC6123mk1, applicationContext, vq0, null), bool2);
            A03.e(c7639sQ, new C7948ta0(vq0, interfaceC6123mk1, null), (EnumC8421vK1) interfaceC6123mk1.getValue());
            A03.e(c7639sQ, new C8484va0(interfaceC2142Up1, c0835Ia0, vq0, interfaceC6123mk1B, str2, interfaceC6123mk1O, interfaceC6123mk4, interfaceC6123mk2, wu, applicationContext, null), ((YQ0) interfaceC6123mk1B.getValue()).a);
            InterfaceC3170bi1 interfaceC3170bi1A3 = a.a(d.c, AbstractC5386k03.e(), null, 6);
            c7639sQ.b0(-621293425);
            objQ8 = c7639sQ.Q();
            if (objQ8 == obj) {
                objQ8 = AbstractC1329Mu.a(c7639sQ);
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1N2 = androidx.compose.foundation.layout.a.n(AbstractC9058xh3.d(a.d(interfaceC3170bi1A3, (C1703Qj1) objQ8, null, false, null, null, BQ.r0, 28), AbstractC9058xh3.c(0, c7639sQ, 0, 1)), 22, 18);
            mmA = KM.a(AbstractC8255ui.c, C8289uq0.b0, c7639sQ, 48);
            i9 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N2);
            InterfaceC5228jQ.g.getClass();
            c4643hD0 = C4962iQ.b;
            interfaceC5041ii = c7639sQ.a;
            if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, mmA);
            mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            mp3 = C4962iQ.g;
            if (c7639sQ.O) {
                AbstractC6494o8.n(i9, c7639sQ, i9, mp3);
            } else {
                AbstractC6494o8.n(i9, c7639sQ, i9, mp3);
            }
            mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            InterfaceC3170bi1 interfaceC3170bi1L2 = d.l(c2527Yh1, 52);
            QW1 qw2 = RW1.a;
            InterfaceC3170bi1 interfaceC3170bi1A4 = AbstractC7183qh3.a(interfaceC3170bi1L2, qw2);
            long jB2 = C8427vM.b(0.22f, AbstractC5386k03.f().k);
            gd0 = AbstractC5416k63.a;
            InterfaceC3170bi1 interfaceC3170bi1B4 = a.b(interfaceC3170bi1A4, jB2, gd0);
            f = 2;
            InterfaceC3170bi1 interfaceC3170bi1B5 = C4401gJ2.b(f, AbstractC5386k03.f().k, interfaceC3170bi1B4, qw2);
            c1413Np = C8289uq0.S;
            interfaceC2611Zc1E = AbstractC1837Rr.e(c1413Np, false);
            i10 = c7639sQ.P;
            ab1N2 = c7639sQ.n();
            interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B5);
            if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O) {
                AbstractC6494o8.n(i10, c7639sQ, i10, mp3);
            } else {
                AbstractC6494o8.n(i10, c7639sQ, i10, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            AbstractC3760dw0.a(AbstractC3707di3.d(), null, d.l(c2527Yh1, 26), AbstractC5386k03.f().p, c7639sQ, 432, 0);
            c7639sQ.r(true);
            f2 = 10;
            mp5 = mp4;
            str8 = str6;
            DA2.b(PU1.d(c2527Yh1, f2, c7639sQ, R.string.settings_safety_lock_label, c7639sQ), null, AbstractC5386k03.f().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.P(), c7639sQ, 0, 0, 65530);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
            c7639sQ.b0(-1869291795);
            if (str7 == null) {
                strJ = AbstractC5952m63.j(R.string.settings_safety_lock_heading, new Object[]{str}, c7639sQ);
            } else {
                strJ = str7;
            }
            c7639sQ.r(false);
            DA2.b(strJ, null, AbstractC5386k03.f().p, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ, 0, 0, 65018);
            enumC8421vK2 = (EnumC8421vK1) AbstractC6494o8.i(c2527Yh1, 4, c7639sQ, interfaceC6123mk1);
            yq0 = (YQ0) interfaceC6123mk1B.getValue();
            if (enumC8421vK2 != enumC8421vK3) {
                i11 = R.string.settings_safety_lock_unavailable_now;
            } else {
                iOrdinal = yq0.a.ordinal();
                if (iOrdinal == 2) {
                    i11 = R.string.settings_safety_lock_turn_head;
                } else if (iOrdinal == 3) {
                    i11 = R.string.settings_safety_lock_passed;
                } else if (iOrdinal == 4) {
                    i11 = R.string.settings_safety_lock_not_recognised;
                } else if (iOrdinal != 5) {
                    iC = AbstractC0094Ax.C(yq0.b);
                    if (iC == 0) {
                        i11 = R.string.settings_safety_lock_look_at_camera;
                    } else if (iC == 1) {
                        i11 = R.string.settings_safety_lock_come_closer;
                    } else if (iC != 4) {
                        i11 = R.string.settings_safety_lock_hold_still;
                    } else {
                        i11 = R.string.settings_safety_lock_looking_for_owner;
                    }
                } else {
                    i11 = R.string.settings_safety_lock_timed_out;
                }
            }
            String strI2 = AbstractC5952m63.i(i11, c7639sQ);
            if (((YQ0) interfaceC6123mk1B.getValue()).a == EnumC1651Pw1.R) {
                j = a;
            } else {
                j = AbstractC5386k03.f().q;
            }
            DA2.b(strI2, null, j, 0L, null, C1794Rg0.U, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ, 196608, 0, 64986);
            f3 = 14;
            c2527Yh2 = c2527Yh1;
            InterfaceC3170bi1 interfaceC3170bi1B6 = a.b(AbstractC7183qh3.a(androidx.compose.foundation.layout.a.e(AbstractC9355yo2.f(c2527Yh2, f3, c7639sQ, c2527Yh2, 0.86f), 0.75f), RW1.b(28)), C8427vM.b, gd0);
            interfaceC2611Zc1E2 = AbstractC1837Rr.e(c1413Np, false);
            i12 = c7639sQ.P;
            ab1N3 = c7639sQ.n();
            interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B6);
            if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c4643hD1 = c4643hD0;
                c7639sQ.m(c4643hD1);
            } else {
                c4643hD1 = c4643hD0;
                c7639sQ.o0();
            }
            mp6 = mp;
            Ve3.g(c7639sQ, mp6, interfaceC2611Zc1E2);
            Ve3.g(c7639sQ, mp2, ab1N3);
            if (c7639sQ.O) {
                mp7 = mp3;
                AbstractC6494o8.n(i12, c7639sQ, i12, mp7);
            } else {
                mp7 = mp3;
                AbstractC6494o8.n(i12, c7639sQ, i12, mp7);
            }
            Ve3.g(c7639sQ, mp5, interfaceC3170bi1C3);
            iOrdinal2 = ((EnumC8421vK1) interfaceC6123mk1.getValue()).ordinal();
            if (iOrdinal2 != 0) {
                if (iOrdinal2 != 1) {
                    c7639sQ.b0(-1193388122);
                    iOrdinal3 = ((EnumC8421vK1) interfaceC6123mk1.getValue()).ordinal();
                    if (iOrdinal3 == 2) {
                        i14 = R.string.settings_safety_lock_need_camera;
                    } else if (iOrdinal3 == 3) {
                        i14 = R.string.settings_safety_lock_no_owner;
                    } else if (iOrdinal3 != 4) {
                        i14 = R.string.settings_safety_lock_engine_failed;
                    } else {
                        i14 = R.string.settings_safety_lock_no_model;
                    }
                    mp8 = mp2;
                    interfaceC5041ii2 = interfaceC5041ii;
                    DA2.b(AbstractC5952m63.i(i14, c7639sQ), androidx.compose.foundation.layout.a.m(c2527Yh2, 24), AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 48, 0, 65016);
                    c7639sQ.r(false);
                    z = false;
                    context3 = applicationContext;
                } else {
                    mp7 = mp7;
                    f3 = f3;
                    mp8 = mp2;
                    mp5 = mp5;
                    mp6 = mp6;
                    c4643hD1 = c4643hD1;
                    interfaceC5041ii2 = interfaceC5041ii;
                    c2527Yh2 = c2527Yh2;
                    c7639sQ.b0(-1193864778);
                    b(!((YQ0) interfaceC6123mk1B.getValue()).a.a(), interfaceC6289nN0, new C1(29, applicationContext, vq0), c7639sQ, 64);
                    c((YQ0) interfaceC6123mk1B.getValue(), c7639sQ, 0);
                    c7639sQ.r(false);
                    r3 = 0;
                    context3 = applicationContext;
                    z2 = true;
                }
                c7639sQ.r(z2);
                str9 = (String) interfaceC6123mk3.getValue();
                c7639sQ.b0(-1869240377);
                if (str9 == null) {
                    c2527Yh3 = c2527Yh2;
                } else {
                    C2527Yh1 c2527Yh9 = c2527Yh2;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh9, 8));
                    c2527Yh3 = c2527Yh9;
                    DA2.b(str9, null, AbstractC5386k03.f().o, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65018);
                }
                c7639sQ.r(r3);
                c2527Yh4 = c2527Yh3;
                if (((YQ0) AbstractC6494o8.i(c2527Yh4, 16, c7639sQ, interfaceC6123mk1B)).a != EnumC1651Pw1.S) {
                    f4 = 0.86f;
                    r6 = 1;
                } else {
                    f4 = 0.86f;
                    r6 = 1;
                }
                InterfaceC3170bi1 interfaceC3170bi1D7 = d.d(c2527Yh4, f4);
                mmA2 = KM.a(AbstractC8255ui.g(f2), C8289uq0.a0, c7639sQ, 6);
                i13 = c7639sQ.P;
                ab1N4 = c7639sQ.n();
                interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D7);
                if (interfaceC5041ii2 instanceof InterfaceC5041ii) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD1);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp6, mmA2);
                Ve3.g(c7639sQ, mp8, ab1N4);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i13, c7639sQ, i13, mp7);
                } else {
                    AbstractC6494o8.n(i13, c7639sQ, i13, mp7);
                }
                Ve3.g(c7639sQ, mp5, interfaceC3170bi1C4);
                c7639sQ.b0(-1008305199);
                if (r6 == 0) {
                    interfaceC6123mk6 = interfaceC6123mk3;
                } else {
                    interfaceC6123mk6 = interfaceC6123mk3;
                }
                c7639sQ.r(r3);
                if (interfaceC0035Ai5 != null) {
                    c7639sQ.b0(-1192235325);
                    QW1 qw1B5 = RW1.b(f3);
                    c2527Yh6 = c2527Yh4;
                    InterfaceC3170bi1 interfaceC3170bi1D8 = d.d(c2527Yh6, 1.0f);
                    c7639sQ.b0(-1008288671);
                    if ((i8 & 3670016) == 1048576) {
                        r7 = 1;
                    } else {
                        r7 = r3;
                    }
                    objQ10 = c7639sQ.Q();
                    if (r7 == 0) {
                        objQ10 = new C6216n6(interfaceC0035Ai5, interfaceC6123mk6, 3);
                        c7639sQ.l0(objQ10);
                    } else {
                        objQ10 = new C6216n6(interfaceC0035Ai5, interfaceC6123mk6, 3);
                        c7639sQ.l0(objQ10);
                    }
                    c7639sQ.r(r3);
                    str10 = str8;
                    interfaceC0035Ai6 = interfaceC0035Ai5;
                    IH.g((InterfaceC0035Ai0) objQ10, interfaceC3170bi1D8, false, qw1B5, null, null, null, null, null, ZF2.m(-980568735, c7639sQ, new C8752wa0(str8, r3)), c7639sQ, 805306416, 500);
                    c7639sQ.r(r3);
                } else {
                    interfaceC0035Ai6 = interfaceC0035Ai5;
                    str10 = str8;
                    interfaceC6123mk7 = interfaceC6123mk6;
                    if (zBooleanValue) {
                        c7639sQ.b0(-1191904059);
                        strJ2 = AbstractC5952m63.j(R.string.settings_safety_lock_open_title, new Object[]{str}, c7639sQ);
                        QW1 qw1B6 = RW1.b(f3);
                        InterfaceC3170bi1 interfaceC3170bi1D9 = d.d(c2527Yh4, 1.0f);
                        c7639sQ.b0(-1008275028);
                        zG3 = c7639sQ.g(interfaceC0139Bi0) | c7639sQ.g(strJ2);
                        objQ9 = c7639sQ.Q();
                        if (zG3) {
                            objQ9 = new C9020xa0(interfaceC0139Bi0, strJ2, interfaceC6123mk7, r3);
                            c7639sQ.l0(objQ9);
                        } else {
                            objQ9 = new C9020xa0(interfaceC0139Bi0, strJ2, interfaceC6123mk7, r3);
                            c7639sQ.l0(objQ9);
                        }
                        c7639sQ.r(r3);
                        IH.g((InterfaceC0035Ai0) objQ9, interfaceC3170bi1D9, false, qw1B6, null, null, null, null, null, AbstractC8971xO.b, c7639sQ, 805306416, 500);
                        c7639sQ.r(r3);
                        c2527Yh6 = c2527Yh4;
                    } else {
                        if (((EnumC8421vK1) interfaceC6123mk1.getValue()) != enumC8421vK1) {
                            c7639sQ.b0(-1191448576);
                            DA2.b(AbstractC5952m63.i(R.string.settings_safety_lock_no_screen_lock, c7639sQ), null, AbstractC5386k03.f().m, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65018);
                            c2527Yh5 = c2527Yh4;
                            IH.g(new FR(str2, vq0, interfaceC6123mk1O, interfaceC6123mk4, interfaceC6123mk2, wu, context3), d.d(c2527Yh4, 1.0f), false, RW1.b(f3), null, null, null, null, null, AbstractC8971xO.c, c7639sQ, 805306416, 500);
                            c7639sQ.r(r3);
                        } else {
                            c2527Yh5 = c2527Yh4;
                            c7639sQ.b0(-1190591364);
                            c7639sQ.r(r3);
                        }
                        c2527Yh6 = c2527Yh5;
                    }
                }
                AbstractC6905pf3.c(interfaceC0035Ai1, d.d(c2527Yh6, 1.0f), false, null, null, null, null, null, null, AbstractC8971xO.d, c7639sQ, ((i8 >> 9) & 14) | 805306416, 508);
                c7639sQ.r(true);
                c7639sQ.r(true);
                interfaceC3170bi2 = c2527Yh6;
                str11 = str10;
                interfaceC0035Ai7 = interfaceC0035Ai6;
                str12 = str7;
            } else {
                mp8 = mp2;
                interfaceC5041ii2 = interfaceC5041ii;
                c7639sQ.b0(-1008332699);
                context3 = applicationContext;
                z = false;
                DA2.b(AbstractC5952m63.i(R.string.settings_safety_lock_getting_ready, c7639sQ), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65530);
                c7639sQ.r(false);
            }
            z2 = true;
            r3 = z;
            c7639sQ.r(z2);
            str9 = (String) interfaceC6123mk3.getValue();
            c7639sQ.b0(-1869240377);
            if (str9 == null) {
                c2527Yh3 = c2527Yh2;
            } else {
                C2527Yh1 c2527Yh10 = c2527Yh2;
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh10, 8));
                c2527Yh3 = c2527Yh10;
                DA2.b(str9, null, AbstractC5386k03.f().o, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65018);
            }
            c7639sQ.r(r3);
            c2527Yh4 = c2527Yh3;
            if (((YQ0) AbstractC6494o8.i(c2527Yh4, 16, c7639sQ, interfaceC6123mk1B)).a != EnumC1651Pw1.S) {
                f4 = 0.86f;
                r6 = 1;
            } else {
                f4 = 0.86f;
                r6 = 1;
            }
            InterfaceC3170bi1 interfaceC3170bi1D10 = d.d(c2527Yh4, f4);
            mmA2 = KM.a(AbstractC8255ui.g(f2), C8289uq0.a0, c7639sQ, 6);
            i13 = c7639sQ.P;
            ab1N4 = c7639sQ.n();
            interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D10);
            if (interfaceC5041ii2 instanceof InterfaceC5041ii) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD1);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp6, mmA2);
            Ve3.g(c7639sQ, mp8, ab1N4);
            if (c7639sQ.O) {
                AbstractC6494o8.n(i13, c7639sQ, i13, mp7);
            } else {
                AbstractC6494o8.n(i13, c7639sQ, i13, mp7);
            }
            Ve3.g(c7639sQ, mp5, interfaceC3170bi1C4);
            c7639sQ.b0(-1008305199);
            if (r6 == 0) {
                interfaceC6123mk6 = interfaceC6123mk3;
            } else {
                interfaceC6123mk6 = interfaceC6123mk3;
            }
            c7639sQ.r(r3);
            if (interfaceC0035Ai5 != null) {
                c7639sQ.b0(-1192235325);
                QW1 qw1B7 = RW1.b(f3);
                c2527Yh6 = c2527Yh4;
                InterfaceC3170bi1 interfaceC3170bi1D11 = d.d(c2527Yh6, 1.0f);
                c7639sQ.b0(-1008288671);
                if ((i8 & 3670016) == 1048576) {
                    r7 = 1;
                } else {
                    r7 = r3;
                }
                objQ10 = c7639sQ.Q();
                if (r7 == 0) {
                    objQ10 = new C6216n6(interfaceC0035Ai5, interfaceC6123mk6, 3);
                    c7639sQ.l0(objQ10);
                } else {
                    objQ10 = new C6216n6(interfaceC0035Ai5, interfaceC6123mk6, 3);
                    c7639sQ.l0(objQ10);
                }
                c7639sQ.r(r3);
                str10 = str8;
                interfaceC0035Ai6 = interfaceC0035Ai5;
                IH.g((InterfaceC0035Ai0) objQ10, interfaceC3170bi1D11, false, qw1B7, null, null, null, null, null, ZF2.m(-980568735, c7639sQ, new C8752wa0(str8, r3)), c7639sQ, 805306416, 500);
                c7639sQ.r(r3);
            } else {
                interfaceC0035Ai6 = interfaceC0035Ai5;
                str10 = str8;
                interfaceC6123mk7 = interfaceC6123mk6;
                if (zBooleanValue) {
                    c7639sQ.b0(-1191904059);
                    strJ2 = AbstractC5952m63.j(R.string.settings_safety_lock_open_title, new Object[]{str}, c7639sQ);
                    QW1 qw1B8 = RW1.b(f3);
                    InterfaceC3170bi1 interfaceC3170bi1D12 = d.d(c2527Yh4, 1.0f);
                    c7639sQ.b0(-1008275028);
                    zG3 = c7639sQ.g(interfaceC0139Bi0) | c7639sQ.g(strJ2);
                    objQ9 = c7639sQ.Q();
                    if (zG3) {
                        objQ9 = new C9020xa0(interfaceC0139Bi0, strJ2, interfaceC6123mk7, r3);
                        c7639sQ.l0(objQ9);
                    } else {
                        objQ9 = new C9020xa0(interfaceC0139Bi0, strJ2, interfaceC6123mk7, r3);
                        c7639sQ.l0(objQ9);
                    }
                    c7639sQ.r(r3);
                    IH.g((InterfaceC0035Ai0) objQ9, interfaceC3170bi1D12, false, qw1B8, null, null, null, null, null, AbstractC8971xO.b, c7639sQ, 805306416, 500);
                    c7639sQ.r(r3);
                    c2527Yh6 = c2527Yh4;
                } else {
                    if (((EnumC8421vK1) interfaceC6123mk1.getValue()) != enumC8421vK1) {
                        c7639sQ.b0(-1191448576);
                        DA2.b(AbstractC5952m63.i(R.string.settings_safety_lock_no_screen_lock, c7639sQ), null, AbstractC5386k03.f().m, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65018);
                        c2527Yh5 = c2527Yh4;
                        IH.g(new FR(str2, vq0, interfaceC6123mk1O, interfaceC6123mk4, interfaceC6123mk2, wu, context3), d.d(c2527Yh4, 1.0f), false, RW1.b(f3), null, null, null, null, null, AbstractC8971xO.c, c7639sQ, 805306416, 500);
                        c7639sQ.r(r3);
                    } else {
                        c2527Yh5 = c2527Yh4;
                        c7639sQ.b0(-1190591364);
                        c7639sQ.r(r3);
                    }
                    c2527Yh6 = c2527Yh5;
                }
            }
            AbstractC6905pf3.c(interfaceC0035Ai1, d.d(c2527Yh6, 1.0f), false, null, null, null, null, null, null, AbstractC8971xO.d, c7639sQ, ((i8 >> 9) & 14) | 805306416, 508);
            c7639sQ.r(true);
            c7639sQ.r(true);
            interfaceC3170bi2 = c2527Yh6;
            str11 = str10;
            interfaceC0035Ai7 = interfaceC0035Ai6;
            str12 = str7;
        } else {
            c2527Yh1 = C2527Yh1.b;
            if (i17 != 0) {
                str7 = null;
            } else {
                str7 = str5;
            }
            if (i4 != 0) {
                interfaceC0035Ai4 = null;
            } else {
                interfaceC0035Ai4 = interfaceC0035Ai3;
            }
            if (i6 != 0) {
                str6 = null;
            }
            context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            applicationContext = context.getApplicationContext();
            interfaceC6289nN0 = (InterfaceC6289nN0) c7639sQ.l(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            InterfaceC2142Up0 interfaceC2142Up2 = (InterfaceC2142Up0) c7639sQ.l(CQ.j);
            objQ = c7639sQ.Q();
            if (objQ == obj) {
                objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            wu = ((DQ) objQ).O;
            c7639sQ.b0(-621435410);
            objQ2 = c7639sQ.Q();
            if (objQ2 == obj) {
                objQ2 = C0835Ia0.b.m(applicationContext);
                c7639sQ.l0(objQ2);
            }
            c0835Ia0 = (C0835Ia0) objQ2;
            objI = AbstractC9355yo2.i(-621429150, c7639sQ, false);
            if (objI == obj) {
                if (c0835Ia0.a.getBoolean("liveness", true)) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                objI = new VQ0(z5);
                c7639sQ.l0(objI);
            }
            vq0 = (VQ0) objI;
            c7639sQ.r(false);
            interfaceC6123mk1B = T03.b(vq0.h, c7639sQ);
            interfaceC6123mk1O = T03.o(interfaceC0035Ai0, c7639sQ);
            c7639sQ.b0(-621423788);
            objQ3 = c7639sQ.Q();
            enumC8421vK1 = EnumC8421vK1.O;
            h53 = H53.Y;
            if (objQ3 == obj) {
                objQ3 = T03.h(enumC8421vK1, h53);
                c7639sQ.l0(objQ3);
            }
            interfaceC6123mk1 = (InterfaceC6123mk1) objQ3;
            objI2 = AbstractC9355yo2.i(-621421520, c7639sQ, false);
            if (objI2 == obj) {
                objI2 = T03.h(null, h53);
                c7639sQ.l0(objI2);
            }
            interfaceC6123mk2 = (InterfaceC6123mk1) objI2;
            objI3 = AbstractC9355yo2.i(-621419694, c7639sQ, false);
            if (objI3 == obj) {
                objI3 = T03.h(null, h53);
                c7639sQ.l0(objI3);
            }
            interfaceC6123mk3 = (InterfaceC6123mk1) objI3;
            interfaceC0035Ai5 = interfaceC0035Ai4;
            objI4 = AbstractC9355yo2.i(-621417814, c7639sQ, false);
            if (objI4 == obj) {
                objI4 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI4);
            }
            interfaceC6123mk4 = (InterfaceC6123mk1) objI4;
            objI5 = AbstractC9355yo2.i(-621416138, c7639sQ, false);
            if (objI5 == obj) {
                systemService = applicationContext.getSystemService("keyguard");
                if (systemService instanceof KeyguardManager) {
                    keyguardManager = (KeyguardManager) systemService;
                } else {
                    keyguardManager = null;
                }
                if (keyguardManager == null) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                objI5 = Boolean.valueOf(z4);
                c7639sQ.l0(objI5);
            }
            zBooleanValue = ((Boolean) objI5).booleanValue();
            c7639sQ.r(false);
            c7639sQ.b0(-621413700);
            objQ4 = c7639sQ.Q();
            if (objQ4 == obj) {
                if (AbstractC4986iW.d(context, "android.permission.CAMERA") == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objQ4 = AbstractC1329Mu.b(z3, h53, c7639sQ);
            }
            interfaceC6123mk5 = (InterfaceC6123mk1) objQ4;
            c7639sQ.r(false);
            I2 i112 = new I2(6);
            c7639sQ.b0(-621405794);
            objQ5 = c7639sQ.Q();
            if (objQ5 == obj) {
                objQ5 = new C7540s3(interfaceC6123mk5, 28);
                c7639sQ.l0(objQ5);
            }
            c7639sQ.r(false);
            BU0 bu0G4 = AbstractC7837t83.g(i112, (InterfaceC0139Bi0) objQ5, c7639sQ, 56);
            C0003Aa0 c0003Aa2 = new C0003Aa0(context, c0835Ia0, vq0, wu, str2, interfaceC6123mk1O, interfaceC6123mk4, interfaceC6123mk2, applicationContext, interfaceC6123mk3);
            c7639sQ.b0(529770389);
            context2 = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            interfaceC6123mk1O2 = T03.o(c0003Aa2, c7639sQ);
            I2 i113 = new I2(7);
            c7639sQ.b0(-464903137);
            zG = c7639sQ.g(interfaceC6123mk1O2);
            objQ6 = c7639sQ.Q();
            if (zG) {
                objQ6 = new C8731wV(interfaceC6123mk1O2, 1);
                c7639sQ.l0(objQ6);
            } else {
                objQ6 = new C8731wV(interfaceC6123mk1O2, 1);
                c7639sQ.l0(objQ6);
            }
            c7639sQ.r(false);
            bu0G = AbstractC7837t83.g(i113, (InterfaceC0139Bi0) objQ6, c7639sQ, 8);
            c7639sQ.b0(-464895377);
            zG2 = c7639sQ.g(context2);
            objQ7 = c7639sQ.Q();
            if (zG2) {
                objQ7 = new A1(context2, interfaceC6123mk1O2, bu0G, 15);
                c7639sQ.l0(objQ7);
            } else {
                objQ7 = new A1(context2, interfaceC6123mk1O2, bu0G, 15);
                c7639sQ.l0(objQ7);
            }
            interfaceC0139Bi0 = (InterfaceC0139Bi0) objQ7;
            c7639sQ.r(false);
            c7639sQ.r(false);
            Boolean bool3 = (Boolean) interfaceC6123mk5.getValue();
            bool3.getClass();
            A03.e(c7639sQ, new C7680sa0(bu0G4, interfaceC6123mk5, interfaceC6123mk1, applicationContext, vq0, null), bool3);
            A03.e(c7639sQ, new C7948ta0(vq0, interfaceC6123mk1, null), (EnumC8421vK1) interfaceC6123mk1.getValue());
            A03.e(c7639sQ, new C8484va0(interfaceC2142Up2, c0835Ia0, vq0, interfaceC6123mk1B, str2, interfaceC6123mk1O, interfaceC6123mk4, interfaceC6123mk2, wu, applicationContext, null), ((YQ0) interfaceC6123mk1B.getValue()).a);
            InterfaceC3170bi1 interfaceC3170bi1A5 = a.a(d.c, AbstractC5386k03.e(), null, 6);
            c7639sQ.b0(-621293425);
            objQ8 = c7639sQ.Q();
            if (objQ8 == obj) {
                objQ8 = AbstractC1329Mu.a(c7639sQ);
            }
            c7639sQ.r(false);
            InterfaceC3170bi1 interfaceC3170bi1N3 = androidx.compose.foundation.layout.a.n(AbstractC9058xh3.d(a.d(interfaceC3170bi1A5, (C1703Qj1) objQ8, null, false, null, null, BQ.r0, 28), AbstractC9058xh3.c(0, c7639sQ, 0, 1)), 22, 18);
            mmA = KM.a(AbstractC8255ui.c, C8289uq0.b0, c7639sQ, 48);
            i9 = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N3);
            InterfaceC5228jQ.g.getClass();
            c4643hD0 = C4962iQ.b;
            interfaceC5041ii = c7639sQ.a;
            if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, mmA);
            mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            mp3 = C4962iQ.g;
            if (c7639sQ.O) {
                AbstractC6494o8.n(i9, c7639sQ, i9, mp3);
            } else {
                AbstractC6494o8.n(i9, c7639sQ, i9, mp3);
            }
            mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            InterfaceC3170bi1 interfaceC3170bi1L3 = d.l(c2527Yh1, 52);
            QW1 qw3 = RW1.a;
            InterfaceC3170bi1 interfaceC3170bi1A6 = AbstractC7183qh3.a(interfaceC3170bi1L3, qw3);
            long jB3 = C8427vM.b(0.22f, AbstractC5386k03.f().k);
            gd0 = AbstractC5416k63.a;
            InterfaceC3170bi1 interfaceC3170bi1B7 = a.b(interfaceC3170bi1A6, jB3, gd0);
            f = 2;
            InterfaceC3170bi1 interfaceC3170bi1B8 = C4401gJ2.b(f, AbstractC5386k03.f().k, interfaceC3170bi1B7, qw3);
            c1413Np = C8289uq0.S;
            interfaceC2611Zc1E = AbstractC1837Rr.e(c1413Np, false);
            i10 = c7639sQ.P;
            ab1N2 = c7639sQ.n();
            interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B8);
            if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O) {
                AbstractC6494o8.n(i10, c7639sQ, i10, mp3);
            } else {
                AbstractC6494o8.n(i10, c7639sQ, i10, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            AbstractC3760dw0.a(AbstractC3707di3.d(), null, d.l(c2527Yh1, 26), AbstractC5386k03.f().p, c7639sQ, 432, 0);
            c7639sQ.r(true);
            f2 = 10;
            mp5 = mp4;
            str8 = str6;
            DA2.b(PU1.d(c2527Yh1, f2, c7639sQ, R.string.settings_safety_lock_label, c7639sQ), null, AbstractC5386k03.f().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.P(), c7639sQ, 0, 0, 65530);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f));
            c7639sQ.b0(-1869291795);
            if (str7 == null) {
                strJ = AbstractC5952m63.j(R.string.settings_safety_lock_heading, new Object[]{str}, c7639sQ);
            } else {
                strJ = str7;
            }
            c7639sQ.r(false);
            DA2.b(strJ, null, AbstractC5386k03.f().p, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.S(), c7639sQ, 0, 0, 65018);
            enumC8421vK2 = (EnumC8421vK1) AbstractC6494o8.i(c2527Yh1, 4, c7639sQ, interfaceC6123mk1);
            yq0 = (YQ0) interfaceC6123mk1B.getValue();
            if (enumC8421vK2 != enumC8421vK3) {
                i11 = R.string.settings_safety_lock_unavailable_now;
            } else {
                iOrdinal = yq0.a.ordinal();
                if (iOrdinal == 2) {
                    i11 = R.string.settings_safety_lock_turn_head;
                } else if (iOrdinal == 3) {
                    i11 = R.string.settings_safety_lock_passed;
                } else if (iOrdinal == 4) {
                    i11 = R.string.settings_safety_lock_not_recognised;
                } else if (iOrdinal != 5) {
                    iC = AbstractC0094Ax.C(yq0.b);
                    if (iC == 0) {
                        i11 = R.string.settings_safety_lock_look_at_camera;
                    } else if (iC == 1) {
                        i11 = R.string.settings_safety_lock_come_closer;
                    } else if (iC != 4) {
                        i11 = R.string.settings_safety_lock_hold_still;
                    } else {
                        i11 = R.string.settings_safety_lock_looking_for_owner;
                    }
                } else {
                    i11 = R.string.settings_safety_lock_timed_out;
                }
            }
            String strI3 = AbstractC5952m63.i(i11, c7639sQ);
            if (((YQ0) interfaceC6123mk1B.getValue()).a == EnumC1651Pw1.R) {
                j = a;
            } else {
                j = AbstractC5386k03.f().q;
            }
            DA2.b(strI3, null, j, 0L, null, C1794Rg0.U, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ, 196608, 0, 64986);
            f3 = 14;
            c2527Yh2 = c2527Yh1;
            InterfaceC3170bi1 interfaceC3170bi1B9 = a.b(AbstractC7183qh3.a(androidx.compose.foundation.layout.a.e(AbstractC9355yo2.f(c2527Yh2, f3, c7639sQ, c2527Yh2, 0.86f), 0.75f), RW1.b(28)), C8427vM.b, gd0);
            interfaceC2611Zc1E2 = AbstractC1837Rr.e(c1413Np, false);
            i12 = c7639sQ.P;
            ab1N3 = c7639sQ.n();
            interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B9);
            if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c4643hD1 = c4643hD0;
                c7639sQ.m(c4643hD1);
            } else {
                c4643hD1 = c4643hD0;
                c7639sQ.o0();
            }
            mp6 = mp;
            Ve3.g(c7639sQ, mp6, interfaceC2611Zc1E2);
            Ve3.g(c7639sQ, mp2, ab1N3);
            if (c7639sQ.O) {
                mp7 = mp3;
                AbstractC6494o8.n(i12, c7639sQ, i12, mp7);
            } else {
                mp7 = mp3;
                AbstractC6494o8.n(i12, c7639sQ, i12, mp7);
            }
            Ve3.g(c7639sQ, mp5, interfaceC3170bi1C3);
            iOrdinal2 = ((EnumC8421vK1) interfaceC6123mk1.getValue()).ordinal();
            if (iOrdinal2 != 0) {
                if (iOrdinal2 != 1) {
                    c7639sQ.b0(-1193388122);
                    iOrdinal3 = ((EnumC8421vK1) interfaceC6123mk1.getValue()).ordinal();
                    if (iOrdinal3 == 2) {
                        i14 = R.string.settings_safety_lock_need_camera;
                    } else if (iOrdinal3 == 3) {
                        i14 = R.string.settings_safety_lock_no_owner;
                    } else if (iOrdinal3 != 4) {
                        i14 = R.string.settings_safety_lock_engine_failed;
                    } else {
                        i14 = R.string.settings_safety_lock_no_model;
                    }
                    mp8 = mp2;
                    interfaceC5041ii2 = interfaceC5041ii;
                    DA2.b(AbstractC5952m63.i(i14, c7639sQ), androidx.compose.foundation.layout.a.m(c2527Yh2, 24), AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 48, 0, 65016);
                    c7639sQ.r(false);
                    z = false;
                    context3 = applicationContext;
                } else {
                    mp7 = mp7;
                    f3 = f3;
                    mp8 = mp2;
                    mp5 = mp5;
                    mp6 = mp6;
                    c4643hD1 = c4643hD1;
                    interfaceC5041ii2 = interfaceC5041ii;
                    c2527Yh2 = c2527Yh2;
                    c7639sQ.b0(-1193864778);
                    b(!((YQ0) interfaceC6123mk1B.getValue()).a.a(), interfaceC6289nN0, new C1(29, applicationContext, vq0), c7639sQ, 64);
                    c((YQ0) interfaceC6123mk1B.getValue(), c7639sQ, 0);
                    c7639sQ.r(false);
                    r3 = 0;
                    context3 = applicationContext;
                    z2 = true;
                }
                c7639sQ.r(z2);
                str9 = (String) interfaceC6123mk3.getValue();
                c7639sQ.b0(-1869240377);
                if (str9 == null) {
                    c2527Yh3 = c2527Yh2;
                } else {
                    C2527Yh1 c2527Yh11 = c2527Yh2;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh11, 8));
                    c2527Yh3 = c2527Yh11;
                    DA2.b(str9, null, AbstractC5386k03.f().o, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65018);
                }
                c7639sQ.r(r3);
                c2527Yh4 = c2527Yh3;
                if (((YQ0) AbstractC6494o8.i(c2527Yh4, 16, c7639sQ, interfaceC6123mk1B)).a != EnumC1651Pw1.S) {
                    f4 = 0.86f;
                    r6 = 1;
                } else {
                    f4 = 0.86f;
                    r6 = 1;
                }
                InterfaceC3170bi1 interfaceC3170bi1D13 = d.d(c2527Yh4, f4);
                mmA2 = KM.a(AbstractC8255ui.g(f2), C8289uq0.a0, c7639sQ, 6);
                i13 = c7639sQ.P;
                ab1N4 = c7639sQ.n();
                interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D13);
                if (interfaceC5041ii2 instanceof InterfaceC5041ii) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD1);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp6, mmA2);
                Ve3.g(c7639sQ, mp8, ab1N4);
                if (c7639sQ.O) {
                    AbstractC6494o8.n(i13, c7639sQ, i13, mp7);
                } else {
                    AbstractC6494o8.n(i13, c7639sQ, i13, mp7);
                }
                Ve3.g(c7639sQ, mp5, interfaceC3170bi1C4);
                c7639sQ.b0(-1008305199);
                if (r6 == 0) {
                    interfaceC6123mk6 = interfaceC6123mk3;
                } else {
                    interfaceC6123mk6 = interfaceC6123mk3;
                }
                c7639sQ.r(r3);
                if (interfaceC0035Ai5 != null) {
                    c7639sQ.b0(-1192235325);
                    QW1 qw1B9 = RW1.b(f3);
                    c2527Yh6 = c2527Yh4;
                    InterfaceC3170bi1 interfaceC3170bi1D14 = d.d(c2527Yh6, 1.0f);
                    c7639sQ.b0(-1008288671);
                    if ((i8 & 3670016) == 1048576) {
                        r7 = 1;
                    } else {
                        r7 = r3;
                    }
                    objQ10 = c7639sQ.Q();
                    if (r7 == 0) {
                        objQ10 = new C6216n6(interfaceC0035Ai5, interfaceC6123mk6, 3);
                        c7639sQ.l0(objQ10);
                    } else {
                        objQ10 = new C6216n6(interfaceC0035Ai5, interfaceC6123mk6, 3);
                        c7639sQ.l0(objQ10);
                    }
                    c7639sQ.r(r3);
                    str10 = str8;
                    interfaceC0035Ai6 = interfaceC0035Ai5;
                    IH.g((InterfaceC0035Ai0) objQ10, interfaceC3170bi1D14, false, qw1B9, null, null, null, null, null, ZF2.m(-980568735, c7639sQ, new C8752wa0(str8, r3)), c7639sQ, 805306416, 500);
                    c7639sQ.r(r3);
                } else {
                    interfaceC0035Ai6 = interfaceC0035Ai5;
                    str10 = str8;
                    interfaceC6123mk7 = interfaceC6123mk6;
                    if (zBooleanValue) {
                        c7639sQ.b0(-1191904059);
                        strJ2 = AbstractC5952m63.j(R.string.settings_safety_lock_open_title, new Object[]{str}, c7639sQ);
                        QW1 qw1B10 = RW1.b(f3);
                        InterfaceC3170bi1 interfaceC3170bi1D15 = d.d(c2527Yh4, 1.0f);
                        c7639sQ.b0(-1008275028);
                        zG3 = c7639sQ.g(interfaceC0139Bi0) | c7639sQ.g(strJ2);
                        objQ9 = c7639sQ.Q();
                        if (zG3) {
                            objQ9 = new C9020xa0(interfaceC0139Bi0, strJ2, interfaceC6123mk7, r3);
                            c7639sQ.l0(objQ9);
                        } else {
                            objQ9 = new C9020xa0(interfaceC0139Bi0, strJ2, interfaceC6123mk7, r3);
                            c7639sQ.l0(objQ9);
                        }
                        c7639sQ.r(r3);
                        IH.g((InterfaceC0035Ai0) objQ9, interfaceC3170bi1D15, false, qw1B10, null, null, null, null, null, AbstractC8971xO.b, c7639sQ, 805306416, 500);
                        c7639sQ.r(r3);
                        c2527Yh6 = c2527Yh4;
                    } else {
                        if (((EnumC8421vK1) interfaceC6123mk1.getValue()) != enumC8421vK1) {
                            c7639sQ.b0(-1191448576);
                            DA2.b(AbstractC5952m63.i(R.string.settings_safety_lock_no_screen_lock, c7639sQ), null, AbstractC5386k03.f().m, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65018);
                            c2527Yh5 = c2527Yh4;
                            IH.g(new FR(str2, vq0, interfaceC6123mk1O, interfaceC6123mk4, interfaceC6123mk2, wu, context3), d.d(c2527Yh4, 1.0f), false, RW1.b(f3), null, null, null, null, null, AbstractC8971xO.c, c7639sQ, 805306416, 500);
                            c7639sQ.r(r3);
                        } else {
                            c2527Yh5 = c2527Yh4;
                            c7639sQ.b0(-1190591364);
                            c7639sQ.r(r3);
                        }
                        c2527Yh6 = c2527Yh5;
                    }
                }
                AbstractC6905pf3.c(interfaceC0035Ai1, d.d(c2527Yh6, 1.0f), false, null, null, null, null, null, null, AbstractC8971xO.d, c7639sQ, ((i8 >> 9) & 14) | 805306416, 508);
                c7639sQ.r(true);
                c7639sQ.r(true);
                interfaceC3170bi2 = c2527Yh6;
                str11 = str10;
                interfaceC0035Ai7 = interfaceC0035Ai6;
                str12 = str7;
            } else {
                mp8 = mp2;
                interfaceC5041ii2 = interfaceC5041ii;
                c7639sQ.b0(-1008332699);
                context3 = applicationContext;
                z = false;
                DA2.b(AbstractC5952m63.i(R.string.settings_safety_lock_getting_ready, c7639sQ), null, AbstractC5386k03.f().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65530);
                c7639sQ.r(false);
            }
            z2 = true;
            r3 = z;
            c7639sQ.r(z2);
            str9 = (String) interfaceC6123mk3.getValue();
            c7639sQ.b0(-1869240377);
            if (str9 == null) {
                c2527Yh3 = c2527Yh2;
            } else {
                C2527Yh1 c2527Yh12 = c2527Yh2;
                AbstractC4857i13.a(c7639sQ, d.f(c2527Yh12, 8));
                c2527Yh3 = c2527Yh12;
                DA2.b(str9, null, AbstractC5386k03.f().o, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65018);
            }
            c7639sQ.r(r3);
            c2527Yh4 = c2527Yh3;
            if (((YQ0) AbstractC6494o8.i(c2527Yh4, 16, c7639sQ, interfaceC6123mk1B)).a != EnumC1651Pw1.S) {
                f4 = 0.86f;
                r6 = 1;
            } else {
                f4 = 0.86f;
                r6 = 1;
            }
            InterfaceC3170bi1 interfaceC3170bi1D16 = d.d(c2527Yh4, f4);
            mmA2 = KM.a(AbstractC8255ui.g(f2), C8289uq0.a0, c7639sQ, 6);
            i13 = c7639sQ.P;
            ab1N4 = c7639sQ.n();
            interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D16);
            if (interfaceC5041ii2 instanceof InterfaceC5041ii) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD1);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp6, mmA2);
            Ve3.g(c7639sQ, mp8, ab1N4);
            if (c7639sQ.O) {
                AbstractC6494o8.n(i13, c7639sQ, i13, mp7);
            } else {
                AbstractC6494o8.n(i13, c7639sQ, i13, mp7);
            }
            Ve3.g(c7639sQ, mp5, interfaceC3170bi1C4);
            c7639sQ.b0(-1008305199);
            if (r6 == 0) {
                interfaceC6123mk6 = interfaceC6123mk3;
            } else {
                interfaceC6123mk6 = interfaceC6123mk3;
            }
            c7639sQ.r(r3);
            if (interfaceC0035Ai5 != null) {
                c7639sQ.b0(-1192235325);
                QW1 qw1B11 = RW1.b(f3);
                c2527Yh6 = c2527Yh4;
                InterfaceC3170bi1 interfaceC3170bi1D17 = d.d(c2527Yh6, 1.0f);
                c7639sQ.b0(-1008288671);
                if ((i8 & 3670016) == 1048576) {
                    r7 = 1;
                } else {
                    r7 = r3;
                }
                objQ10 = c7639sQ.Q();
                if (r7 == 0) {
                    objQ10 = new C6216n6(interfaceC0035Ai5, interfaceC6123mk6, 3);
                    c7639sQ.l0(objQ10);
                } else {
                    objQ10 = new C6216n6(interfaceC0035Ai5, interfaceC6123mk6, 3);
                    c7639sQ.l0(objQ10);
                }
                c7639sQ.r(r3);
                str10 = str8;
                interfaceC0035Ai6 = interfaceC0035Ai5;
                IH.g((InterfaceC0035Ai0) objQ10, interfaceC3170bi1D17, false, qw1B11, null, null, null, null, null, ZF2.m(-980568735, c7639sQ, new C8752wa0(str8, r3)), c7639sQ, 805306416, 500);
                c7639sQ.r(r3);
            } else {
                interfaceC0035Ai6 = interfaceC0035Ai5;
                str10 = str8;
                interfaceC6123mk7 = interfaceC6123mk6;
                if (zBooleanValue) {
                    c7639sQ.b0(-1191904059);
                    strJ2 = AbstractC5952m63.j(R.string.settings_safety_lock_open_title, new Object[]{str}, c7639sQ);
                    QW1 qw1B12 = RW1.b(f3);
                    InterfaceC3170bi1 interfaceC3170bi1D18 = d.d(c2527Yh4, 1.0f);
                    c7639sQ.b0(-1008275028);
                    zG3 = c7639sQ.g(interfaceC0139Bi0) | c7639sQ.g(strJ2);
                    objQ9 = c7639sQ.Q();
                    if (zG3) {
                        objQ9 = new C9020xa0(interfaceC0139Bi0, strJ2, interfaceC6123mk7, r3);
                        c7639sQ.l0(objQ9);
                    } else {
                        objQ9 = new C9020xa0(interfaceC0139Bi0, strJ2, interfaceC6123mk7, r3);
                        c7639sQ.l0(objQ9);
                    }
                    c7639sQ.r(r3);
                    IH.g((InterfaceC0035Ai0) objQ9, interfaceC3170bi1D18, false, qw1B12, null, null, null, null, null, AbstractC8971xO.b, c7639sQ, 805306416, 500);
                    c7639sQ.r(r3);
                    c2527Yh6 = c2527Yh4;
                } else {
                    if (((EnumC8421vK1) interfaceC6123mk1.getValue()) != enumC8421vK1) {
                        c7639sQ.b0(-1191448576);
                        DA2.b(AbstractC5952m63.i(R.string.settings_safety_lock_no_screen_lock, c7639sQ), null, AbstractC5386k03.f().m, 0L, null, null, null, 0L, null, C9131xz2.a(), 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65018);
                        c2527Yh5 = c2527Yh4;
                        IH.g(new FR(str2, vq0, interfaceC6123mk1O, interfaceC6123mk4, interfaceC6123mk2, wu, context3), d.d(c2527Yh4, 1.0f), false, RW1.b(f3), null, null, null, null, null, AbstractC8971xO.c, c7639sQ, 805306416, 500);
                        c7639sQ.r(r3);
                    } else {
                        c2527Yh5 = c2527Yh4;
                        c7639sQ.b0(-1190591364);
                        c7639sQ.r(r3);
                    }
                    c2527Yh6 = c2527Yh5;
                }
            }
            AbstractC6905pf3.c(interfaceC0035Ai1, d.d(c2527Yh6, 1.0f), false, null, null, null, null, null, null, AbstractC8971xO.d, c7639sQ, ((i8 >> 9) & 14) | 805306416, 508);
            c7639sQ.r(true);
            c7639sQ.r(true);
            interfaceC3170bi2 = c2527Yh6;
            str11 = str10;
            interfaceC0035Ai7 = interfaceC0035Ai6;
            str12 = str7;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C9288ya0(str, str2, interfaceC0035Ai0, interfaceC0035Ai1, interfaceC3170bi2, str12, interfaceC0035Ai7, str11, i, i2);
        }
    }

    public static final void b(boolean z, InterfaceC6289nN0 interfaceC6289nN0, C1 c1, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(-1900032112);
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        c7639sQ.b0(-576144675);
        Object objQ = c7639sQ.Q();
        Object obj = C6300nQ.a;
        Object obj2 = objQ;
        if (objQ == obj) {
            WK1 wk1 = new WK1(context);
            wk1.setScaleType(UK1.FILL_CENTER);
            c7639sQ.l0(wk1);
            obj2 = wk1;
        }
        WK1 wk2 = (WK1) obj2;
        Object objI = AbstractC9355yo2.i(-576141228, c7639sQ, false);
        if (objI == obj) {
            objI = Executors.newSingleThreadExecutor();
            c7639sQ.l0(objI);
        }
        ExecutorService executorService = (ExecutorService) objI;
        c7639sQ.r(false);
        A03.a(UG2.a, new C7036q90(executorService, 1), c7639sQ);
        A03.a(Boolean.valueOf(z), new M3(z, context, wk2, executorService, interfaceC6289nN0, c1), c7639sQ);
        androidx.compose.ui.viewinterop.a.a(new C8375v90(wk2, 1), d.c, null, c7639sQ, 48);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new BR(z, interfaceC6289nN0, c1, i, 2);
        }
    }

    public static final void c(YQ0 yq0, C7639sQ c7639sQ, int i) {
        int i2;
        FillElement fillElement;
        c7639sQ.d0(2074158660);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(yq0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            BA0 ba0H = AbstractC9048xf3.h(0, c7639sQ, "lock");
            C5407k5 c5407k5 = AbstractC6207n40.d;
            C9184yA0 c9184yA0C = AbstractC9048xf3.c(ba0H, 0.0f, 1.0f, Ea3.d(Ea3.h(2000, 0, c5407k5, 2), 1, 4), "sweep", c7639sQ, 29112, 0);
            C9184yA0 c9184yA0C2 = AbstractC9048xf3.c(ba0H, 0.0f, 1.0f, Ea3.d(Ea3.h(1100, 0, c5407k5, 2), 1, 4), "arrows", c7639sQ, 29112, 0);
            InterfaceC2232Vl2 interfaceC2232Vl2B = AbstractC3143bd.b(yq0.c, Ea3.h(180, 0, null, 6), "progress", null, c7639sQ, 3120, 20);
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            long j = C4506gi.c().k;
            c4506gi.a();
            long j2 = C4506gi.c().o;
            FillElement fillElement2 = d.c;
            c7639sQ.b0(-1113456089);
            boolean zF = c7639sQ.f(j2) | ((i2 & 14) == 4) | c7639sQ.f(j) | c7639sQ.g(c9184yA0C) | c7639sQ.g(interfaceC2232Vl2B) | c7639sQ.g(c9184yA0C2);
            Object objQ = c7639sQ.Q();
            if (zF || objQ == C6300nQ.a) {
                fillElement = fillElement2;
                Object c0315Da0 = new C0315Da0(yq0, j2, j, c9184yA0C, interfaceC2232Vl2B, c9184yA0C2);
                c7639sQ.l0(c0315Da0);
                objQ = c0315Da0;
            } else {
                fillElement = fillElement2;
            }
            c7639sQ.r(false);
            AbstractC6106mg3.a(fillElement, (InterfaceC0139Bi0) objQ, c7639sQ, 6);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7550s5(yq0, i, 7);
        }
    }

    public static final void d(String str, VQ0 vq0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, WU wu, Context context, String str2) {
        int i;
        if (((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
            return;
        }
        interfaceC6123mk2.setValue(Boolean.TRUE);
        File file = AbstractC3806e6.a;
        String strL0 = AbstractC5868ln2.l0(str, ':', str);
        synchronized (vq0.a) {
            i = vq0.b.h;
        }
        StringBuilder sbN = AbstractC0094Ax.n("FACELOCK open where=", strL0, " via=", str2, " frames=");
        sbN.append(i);
        AbstractC3806e6.c(sbN.toString());
        Long l = (Long) interfaceC6123mk3.getValue();
        if (l != null) {
            AbstractC5030if3.f(wu, AbstractC5651l00.b, 0, new C0107Ba0(context, l.longValue(), null), 2);
        }
        interfaceC6123mk3.setValue(null);
        ((InterfaceC0035Ai0) interfaceC6123mk1.getValue()).a();
    }

    public static final void e(InterfaceC2990b30 interfaceC2990b30, C6298nP1 c6298nP1, float f, long j, long j2) {
        long jC = c6298nP1.c();
        float fG = c6298nP1.g() / 2.0f;
        float fC = interfaceC2990b30.C(12);
        int i = 0;
        while (i < 3) {
            float f2 = ((i / 3.0f) + f) % 1.0f;
            long jI = C1935Sp1.i(jC, C1935Sp1.j((interfaceC2990b30.C(22) * f2) + interfaceC2990b30.C(10) + fG, j2));
            float f3 = (1.0f - f2) * 0.9f;
            long j3 = C1935Sp1.j(-fC, j2);
            long j4 = jC;
            long j5 = C1935Sp1.j(fC, R73.a(-C1935Sp1.f(j2), C1935Sp1.e(j2)));
            float f4 = 4;
            interfaceC2990b30.y(C8427vM.b(f3, j), jI, C1935Sp1.i(C1935Sp1.i(jI, j3), j5), interfaceC2990b30.C(f4), (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
            interfaceC2990b30.y(C8427vM.b(f3, j), jI, C1935Sp1.h(C1935Sp1.i(jI, j3), j5), interfaceC2990b30.C(f4), (496 & 16) != 0 ? 0 : 1, (496 & 32) != 0 ? null : null, 1.0f, null, 3);
            i++;
            jC = j4;
            fC = fC;
        }
    }
}
