package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.SystemClock;
import com.getmaya.android.MainActivity;
import com.getmaya.android.core.MayaForegroundService;
import com.getmaya.android.ui.facelock.WatchmanActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class I31 {
    public volatile C2020Tk2 a;
    public final /* synthetic */ MayaForegroundService b;

    public I31(MayaForegroundService mayaForegroundService) {
        this.b = mayaForegroundService;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0079  */
    /* JADX WARN: Code duplicated, block: B:22:0x0083  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:36:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00db  */
    /* JADX WARN: Code duplicated, block: B:43:0x00df  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:47:0x0105  */
    /* JADX WARN: Code duplicated, block: B:49:0x010d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0110  */
    /* JADX WARN: Code duplicated, block: B:53:0x012f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0135  */
    /* JADX WARN: Code duplicated, block: B:58:0x014a  */
    /* JADX WARN: Code duplicated, block: B:67:0x0166  */
    /* JADX WARN: Code duplicated, block: B:68:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x012d -> B:63:0x015b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x0133 -> B:63:0x015b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x014a -> B:59:0x014e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(defpackage.I31 r19, long r20, java.lang.String r22, defpackage.InterfaceC4174fU r23) {
        /*
            Method dump skipped, instruction units count: 362
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.I31.a(I31, long, java.lang.String, fU):java.lang.Object");
    }

    public static C0111Bb0 g(I31 i31, boolean z, String str) {
        i31.getClass();
        return new C0111Bb0(str, null, z);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0371  */
    /* JADX WARN: Code duplicated, block: B:106:0x0388 A[LOOP:0: B:100:0x036b->B:106:0x0388, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:111:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:117:0x03de  */
    /* JADX WARN: Code duplicated, block: B:119:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:120:0x03ec A[PHI: r28 r29 r30 r36
  0x03ec: PHI (r28v2 java.lang.String) = (r28v1 java.lang.String), (r28v5 java.lang.String) binds: [B:119:0x03e4, B:254:0x0700] A[DONT_GENERATE, DONT_INLINE]
  0x03ec: PHI (r29v2 XU) = (r29v1 XU), (r29v4 XU) binds: [B:119:0x03e4, B:254:0x0700] A[DONT_GENERATE, DONT_INLINE]
  0x03ec: PHI (r30v2 java.util.List) = (r30v1 java.util.List), (r30v4 java.util.List) binds: [B:119:0x03e4, B:254:0x0700] A[DONT_GENERATE, DONT_INLINE]
  0x03ec: PHI (r36v6 Wf0) = (r36v5 Wf0), (r36v8 Wf0) binds: [B:119:0x03e4, B:254:0x0700] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:124:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:126:0x0423  */
    /* JADX WARN: Code duplicated, block: B:130:0x043f  */
    /* JADX WARN: Code duplicated, block: B:132:0x0447  */
    /* JADX WARN: Code duplicated, block: B:135:0x0456  */
    /* JADX WARN: Code duplicated, block: B:140:0x0471  */
    /* JADX WARN: Code duplicated, block: B:141:0x0476  */
    /* JADX WARN: Code duplicated, block: B:144:0x0491  */
    /* JADX WARN: Code duplicated, block: B:150:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:156:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:160:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:166:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:168:0x0511  */
    /* JADX WARN: Code duplicated, block: B:175:0x052b  */
    /* JADX WARN: Code duplicated, block: B:181:0x0542  */
    /* JADX WARN: Code duplicated, block: B:182:0x0549  */
    /* JADX WARN: Code duplicated, block: B:183:0x054f  */
    /* JADX WARN: Code duplicated, block: B:187:0x0561  */
    /* JADX WARN: Code duplicated, block: B:189:0x0583 A[PHI: r10
  0x0583: PHI (r10v37 java.util.Iterator) = (r10v17 java.util.Iterator), (r10v31 java.util.Iterator) binds: [B:188:0x0581, B:371:0x0583] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:190:0x0586  */
    /* JADX WARN: Code duplicated, block: B:193:0x0590  */
    /* JADX WARN: Code duplicated, block: B:196:0x05a6 A[LOOP:10: B:191:0x058a->B:196:0x05a6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:200:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:203:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:205:0x05d3 A[PHI: r8 r11
  0x05d3: PHI (r8v65 java.util.ArrayList) = (r8v55 java.util.ArrayList), (r8v59 java.util.ArrayList) binds: [B:204:0x05d1, B:375:0x05d3] A[DONT_GENERATE, DONT_INLINE]
  0x05d3: PHI (r11v40 java.util.Iterator) = (r11v34 java.util.Iterator), (r11v35 java.util.Iterator) binds: [B:204:0x05d1, B:375:0x05d3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:206:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:209:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:212:0x0604 A[LOOP:12: B:207:0x05dc->B:212:0x0604, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:216:0x0617  */
    /* JADX WARN: Code duplicated, block: B:217:0x061a  */
    /* JADX WARN: Code duplicated, block: B:219:0x0621  */
    /* JADX WARN: Code duplicated, block: B:222:0x0630  */
    /* JADX WARN: Code duplicated, block: B:225:0x0664 A[LOOP:14: B:223:0x065e->B:225:0x0664, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:229:0x0681  */
    /* JADX WARN: Code duplicated, block: B:231:0x0694  */
    /* JADX WARN: Code duplicated, block: B:235:0x06a9  */
    /* JADX WARN: Code duplicated, block: B:238:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:241:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:244:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:247:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:250:0x06e9 A[LOOP:17: B:245:0x06cb->B:250:0x06e9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:251:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:255:0x0702  */
    /* JADX WARN: Code duplicated, block: B:258:0x070a  */
    /* JADX WARN: Code duplicated, block: B:260:0x0712  */
    /* JADX WARN: Code duplicated, block: B:262:0x0732  */
    /* JADX WARN: Code duplicated, block: B:264:0x0764  */
    /* JADX WARN: Code duplicated, block: B:267:0x07a2  */
    /* JADX WARN: Code duplicated, block: B:269:0x07df  */
    /* JADX WARN: Code duplicated, block: B:272:0x07fd  */
    /* JADX WARN: Code duplicated, block: B:280:0x0838  */
    /* JADX WARN: Code duplicated, block: B:282:0x083e  */
    /* JADX WARN: Code duplicated, block: B:287:0x0881  */
    /* JADX WARN: Code duplicated, block: B:288:0x08ad  */
    /* JADX WARN: Code duplicated, block: B:290:0x08d8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:291:0x08d9  */
    /* JADX WARN: Code duplicated, block: B:293:0x08e3  */
    /* JADX WARN: Code duplicated, block: B:294:0x08e5  */
    /* JADX WARN: Code duplicated, block: B:297:0x08fd  */
    /* JADX WARN: Code duplicated, block: B:298:0x0900  */
    /* JADX WARN: Code duplicated, block: B:300:0x0927  */
    /* JADX WARN: Code duplicated, block: B:302:0x092d  */
    /* JADX WARN: Code duplicated, block: B:303:0x0987  */
    /* JADX WARN: Code duplicated, block: B:305:0x098d  */
    /* JADX WARN: Code duplicated, block: B:307:0x09a5  */
    /* JADX WARN: Code duplicated, block: B:309:0x09c0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:310:0x09c1  */
    /* JADX WARN: Code duplicated, block: B:313:0x09e1  */
    /* JADX WARN: Code duplicated, block: B:314:0x09e3  */
    /* JADX WARN: Code duplicated, block: B:316:0x0a18  */
    /* JADX WARN: Code duplicated, block: B:317:0x0a2c  */
    /* JADX WARN: Code duplicated, block: B:319:0x0a3d  */
    /* JADX WARN: Code duplicated, block: B:321:0x0a41  */
    /* JADX WARN: Code duplicated, block: B:323:0x0a62  */
    /* JADX WARN: Code duplicated, block: B:325:0x0a6c  */
    /* JADX WARN: Code duplicated, block: B:327:0x0a89  */
    /* JADX WARN: Code duplicated, block: B:331:0x038b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:332:0x0380 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:333:0x03c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:336:0x03ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:340:0x0426 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:342:0x0465 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:344:0x0450 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:346:0x04a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:349:0x048b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:352:0x04c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:354:0x04ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:356:0x04e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:357:0x0552 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:358:0x0521 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:360:0x04d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:364:0x0514 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:366:0x053d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:369:0x05a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:371:0x0583 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:373:0x05ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:375:0x05d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:378:0x06f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:379:0x06f0 A[EDGE_INSN: B:379:0x06f0->B:252:0x06f0 BREAK  A[LOOP:16: B:239:0x06b4->B:249:0x06e5], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:380:0x06f0 A[EDGE_INSN: B:380:0x06f0->B:252:0x06f0 BREAK  A[LOOP:16: B:239:0x06b4->B:249:0x06e5], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:384:0x0697 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:385:0x06ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:387:0x0256 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:388:0x0255 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:41:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:43:0x01e5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:47:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:49:0x0201  */
    /* JADX WARN: Code duplicated, block: B:51:0x0214  */
    /* JADX WARN: Code duplicated, block: B:55:0x021e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0226  */
    /* JADX WARN: Code duplicated, block: B:61:0x0232  */
    /* JADX WARN: Code duplicated, block: B:64:0x023e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0252 A[LOOP:18: B:62:0x0238->B:67:0x0252, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:70:0x025a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0260 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x0262  */
    /* JADX WARN: Code duplicated, block: B:76:0x026f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0286 A[LOOP:19: B:77:0x0280->B:79:0x0286, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:83:0x029c  */
    /* JADX WARN: Code duplicated, block: B:87:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:89:0x0301 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:90:0x0302  */
    /* JADX WARN: Code duplicated, block: B:93:0x030c  */
    /* JADX WARN: Code duplicated, block: B:95:0x031b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0321  */
    /* JADX WARN: Code duplicated, block: B:99:0x0345  */
    /* JADX WARN: Instruction removed from duplicated block: B:260:0x0712, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:97:0x0321, please report this as an issue */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:275:0x081e -> B:277:0x0821). Please report as a decompilation issue!!! */
    public final Object b(String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        C2991b31 c2991b31;
        Context applicationContext;
        String str3;
        String str4;
        E8 e8;
        C9561zb0 c9561zb0;
        I31 i31;
        String str5;
        Object objH;
        E8 e9;
        Context context;
        C9561zb0 c9561zb1;
        String str6;
        I31 i32;
        C2991b31 c2991b32;
        XU xu;
        String str7;
        boolean z;
        C1404Nm2 c1404Nm2B;
        C2991b31 c2991b33;
        String str8;
        E8 e10;
        ArrayList arrayList;
        Iterator it;
        Iterator it2;
        Object next;
        Iterator it3;
        String strD;
        List list;
        C2991b31 c2991b34;
        String lowerCase;
        Iterator it4;
        int i;
        ArrayList arrayList2;
        String strQ;
        int length;
        C2310Wf0 c2310Wf0;
        List list2;
        XU xu2;
        String str9;
        C2310Wf0 c2310Wf1;
        InterfaceC2622Zf0 interfaceC2622Zf0A;
        String str10;
        C2206Vf0 c2206Vf0;
        C3426cg0 c3426cg0;
        String strP0;
        InterfaceC4497gg0 interfaceC4497gg0E;
        long jElapsedRealtime;
        InterfaceC5835lg0 interfaceC5835lg0;
        E8 e11;
        C1404Nm2 c1404Nm2;
        C2206Vf0 c2206Vf1;
        C3426cg0 c3426cg1;
        ArrayList arrayList3;
        Iterator it5;
        boolean z2;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        Iterator it6;
        ArrayList arrayList7;
        Iterator it7;
        ArrayList arrayList8;
        Iterator it8;
        Object next2;
        ArrayList arrayList9;
        Iterator it9;
        ArrayList arrayList10;
        Iterator it10;
        Iterator it11;
        String str11;
        Iterator it12;
        ArrayList arrayList11;
        Object next3;
        ArrayList arrayList12;
        Iterator it13;
        ArrayList arrayList13;
        ArrayList arrayList14;
        Object next4;
        C2206Vf0 c2206Vf2;
        Iterator it14;
        ArrayList arrayList15;
        Iterator it15;
        C2206Vf0 c2206Vf3;
        Object next5;
        String lowerCase2;
        Iterator it16;
        Iterator it17;
        Iterator it18;
        C2102Uf0 c2102Uf0;
        ArrayList arrayList16;
        Iterator it19;
        Iterator it20;
        Iterator it21;
        Object next6;
        C2206Vf0 c2206Vf4;
        Object next7;
        Object next8;
        String str12;
        Iterator it22;
        boolean z3;
        XU xu3;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        C5567kg0 c5567kg0;
        MayaForegroundService mayaForegroundService;
        String str18;
        I31 i33;
        C4765hg0 c4765hg0;
        int i2;
        int i3;
        String str19;
        int i4;
        Object objT3;
        String str20;
        E8 e12;
        int i5;
        C2206Vf0 c2206Vf5;
        int i6;
        int i7;
        I31 i34;
        XU xu4;
        boolean z4;
        boolean zBooleanValue;
        String str21;
        int i8;
        int i9;
        if (interfaceC4174fU instanceof C2991b31) {
            c2991b31 = (C2991b31) interfaceC4174fU;
            int i10 = c2991b31.e0;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2991b31.e0 = i10 - Integer.MIN_VALUE;
            } else {
                c2991b31 = new C2991b31(this, interfaceC4174fU);
            }
        } else {
            c2991b31 = new C2991b31(this, interfaceC4174fU);
        }
        Object objH2 = c2991b31.c0;
        XU xu5 = XU.O;
        String str22 = " me mili, ";
        String str23 = " me se ";
        String str24 = " photos dekh li: ";
        String str25 = "' ki ";
        switch (c2991b31.e0) {
            case 0:
                Gg3.i(objH2);
                applicationContext = this.b.getApplicationContext();
                E8 e13 = E8.a;
                Set set = AbstractC7318rC2.a;
                int i11 = Build.VERSION.SDK_INT;
                if (i11 < 34 ? i11 < 33 ? AbstractC4986iW.d(applicationContext, "android.permission.READ_EXTERNAL_STORAGE") != 0 : AbstractC4986iW.d(applicationContext, "android.permission.READ_MEDIA_IMAGES") != 0 : !(AbstractC4986iW.d(applicationContext, "android.permission.READ_MEDIA_IMAGES") == 0 || AbstractC4986iW.d(applicationContext, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") == 0)) {
                    return new C0111Bb0("Gallery/files ki permission OFF hai, isliye gallery ki photos nahi padh paayi (Maya app ki Settings → Advanced → Permissions → 'Gallery aur files' → Allow karo).", "needs_permission", false);
                }
                C9561zb0 c9561zb2 = C9561zb0.a;
                ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                C3258c31 c3258c31 = new C3258c31(applicationContext, null);
                c2991b31.R = this;
                str3 = str;
                c2991b31.S = str3;
                c2991b31.T = str2;
                c2991b31.U = applicationContext;
                c2991b31.V = e13;
                c2991b31.W = c9561zb2;
                c2991b31.e0 = 1;
                if (AbstractC5030if3.h(executorC8203uX, c3258c31, c2991b31) == xu5) {
                    return xu5;
                }
                str4 = str2;
                e8 = e13;
                c9561zb0 = c9561zb2;
                i31 = this;
                if (!AbstractC6078mb0.g(applicationContext)) {
                    AbstractC6078mb0.c(applicationContext);
                    e8.getClass();
                    i31.getClass();
                    return new C0111Bb0("Chehra pehchanne ka model abhi download ho raha hai — ek-do minute me dobara poochhna.", "needs_input", false);
                }
                c2991b31.R = i31;
                c2991b31.S = str3;
                c2991b31.T = str4;
                c2991b31.U = applicationContext;
                c2991b31.V = e8;
                c2991b31.W = c9561zb0;
                str5 = str4;
                c2991b31.e0 = 2;
                objH = i31.h(c2991b31, str3, false);
                if (objH == xu5) {
                    return xu5;
                }
                e9 = e8;
                context = applicationContext;
                c9561zb1 = c9561zb0;
                str6 = str5;
                I31 i35 = i31;
                objH2 = objH;
                i32 = i35;
                if (!((Boolean) objH2).booleanValue()) {
                    c9561zb1.getClass();
                    if (C9561zb0.b(str3) == null) {
                        LQ1 lq1 = AbstractC5269ja0.a;
                        c2991b32 = c2991b31;
                        xu = xu5;
                        str7 = "' ki ";
                        strD = UH0.d(UH0.a, 0L, 3);
                        if (strD == null) {
                            strD = "";
                        }
                        if (AbstractC5269ja0.a(str3, strD, MayaForegroundService.H6)) {
                        }
                        c9561zb1.getClass();
                        if (z) {
                            it2 = C9561zb0.j.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    it3 = it2;
                                    if (!AbstractC2894ag3.b(((C1404Nm2) next).c, "boss")) {
                                        it2 = it3;
                                    }
                                } else {
                                    next = null;
                                }
                            }
                            c1404Nm2B = (C1404Nm2) next;
                        } else {
                            c1404Nm2B = C9561zb0.b(str3);
                        }
                        if (c1404Nm2B == null) {
                            if (!z) {
                                c9561zb1.getClass();
                                if (!C9561zb0.j.isEmpty()) {
                                    List list3 = C9561zb0.j;
                                    arrayList = new ArrayList(AbstractC7088qM.r(list3, 10));
                                    it = list3.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(((C1404Nm2) it.next()).b);
                                    }
                                    e9.getClass();
                                    StringBuilder sbN = AbstractC0094Ax.n("'", str3, "' naam se koi chehra saved nahi hai, isliye folder me unhe dhoondh nahi sakti.", arrayList.isEmpty() ? "" : AbstractC6079mb1.e(" Saved: ", AbstractC6552oM.Q(arrayList, null, null, null, null, 63), "."), " Unka chehra save karne ke liye: '");
                                    sbN.append(str3);
                                    sbN.append(" ka chehra save karo' (wo saamne hon).");
                                    String string = sbN.toString();
                                    i32.getClass();
                                    return new C0111Bb0(string, "not_found", false);
                                }
                            }
                            e9.getClass();
                            i32.getClass();
                            return new C0111Bb0("User ka apna chehra abhi saved nahi hai, isliye folder me use dhoondh nahi sakti. Bolo: pehle 'mera chehra save karo' (1 minute, 5 views), phir ye kaam hoga.", "needs_input", false);
                        }
                        ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
                        C3526d31 c3526d31 = new C3526d31(context, null);
                        c2991b33 = c2991b32;
                        c2991b33.R = i32;
                        c2991b33.S = str6;
                        c2991b33.T = context;
                        c2991b33.U = e9;
                        c2991b33.V = c1404Nm2B;
                        c2991b33.W = null;
                        c2991b33.e0 = 3;
                        objH2 = AbstractC5030if3.h(executorC8203uX2, c3526d31, c2991b33);
                        xu5 = xu;
                        if (objH2 == xu5) {
                            return xu5;
                        }
                        str8 = str6;
                        e10 = e9;
                        list = (List) objH2;
                        if (list.isEmpty()) {
                            e10.getClass();
                            i32.getClass();
                            return new C0111Bb0("Gallery me koi photo folder nahi mila (ya photos padhne ki permission nahi hai). Kuch copy nahi kiya.", "not_found", false);
                        }
                        if (AbstractC8011tn2.o(str8)) {
                            e10.getClass();
                            String str26 = "Kaunse folder se? User ne folder nahi bataya. Is phone pe photo folders: " + E8.a(e10, list) + ". User se poochho kaunsa, aur `folder` me uska naam ya path deke dobara call karo. Poori gallery (nayi photos) ke liye photos_of_person hai.";
                            i32.getClass();
                            return new C0111Bb0(str26, "needs_input", false);
                        }
                        HashMap map = C3159bg0.a;
                        c2991b34 = c2991b33;
                        lowerCase = AbstractC5868ln2.X("file://", AbstractC5868ln2.s0(str8).toString().replace('\\', '/')).toLowerCase(Locale.ROOT);
                        it4 = C3159bg0.c.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                str12 = (String) it4.next();
                                it22 = it4;
                                i = 0;
                                if (AbstractC8011tn2.u(lowerCase, str12, false)) {
                                    lowerCase = AbstractC5868ln2.X(str12, lowerCase);
                                } else {
                                    it4 = it22;
                                }
                            } else {
                                i = 0;
                            }
                        }
                        char[] cArr = new char[1];
                        cArr[i] = '/';
                        List listO = AbstractC0094Ax.o("\\s+", i, AbstractC5868ln2.s0(AbstractC5868ln2.t0(lowerCase, cArr)).toString());
                        arrayList2 = new ArrayList();
                        for (Object obj : listO) {
                            if (((String) obj).length() > 0) {
                                arrayList2.add(obj);
                            }
                        }
                        strQ = AbstractC6552oM.Q(arrayList2, " ", null, null, null, 62);
                        length = strQ.length();
                        c2310Wf0 = C2310Wf0.a;
                        if (length == 0 && !list.isEmpty()) {
                            arrayList3 = new ArrayList();
                            it5 = list.iterator();
                            while (it5.hasNext()) {
                                C2310Wf0 c2310Wf2 = c2310Wf0;
                                next8 = it5.next();
                                Iterator it23 = it5;
                                XU xu6 = xu5;
                                String str27 = str8;
                                if (AbstractC8011tn2.n(AbstractC5868ln2.v0(((C2206Vf0) next8).c, '/'), strQ)) {
                                    arrayList3.add(next8);
                                }
                                c2310Wf0 = c2310Wf2;
                                it5 = it23;
                                str8 = str27;
                                xu5 = xu6;
                            }
                            xu2 = xu5;
                            str9 = str8;
                            c2310Wf1 = c2310Wf0;
                            z2 = !arrayList3.isEmpty();
                            HashMap map2 = C3159bg0.a;
                            if (z2) {
                                interfaceC2622Zf0A = C3159bg0.a(arrayList3);
                            } else {
                                arrayList4 = new ArrayList();
                                for (Object obj2 : list) {
                                    if (AbstractC8011tn2.n(((C2206Vf0) obj2).b, strQ)) {
                                        arrayList4.add(obj2);
                                    }
                                }
                                if (!(!arrayList4.isEmpty())) {
                                    List listD0 = AbstractC5868ln2.d0(strQ, new char[]{' '}, 0, 6);
                                    arrayList5 = new ArrayList();
                                    for (Object obj3 : listD0) {
                                        if (!AbstractC8011tn2.o((String) obj3)) {
                                            arrayList5.add(obj3);
                                        }
                                    }
                                    arrayList6 = new ArrayList();
                                    for (Object obj4 : arrayList5) {
                                        if (!C3159bg0.b.contains((String) obj4)) {
                                            arrayList6.add(obj4);
                                        }
                                    }
                                    if (!arrayList6.isEmpty()) {
                                        arrayList5 = arrayList6;
                                    }
                                    it6 = arrayList5.iterator();
                                    while (true) {
                                        if (it6.hasNext()) {
                                            c2102Uf0 = (C2102Uf0) C3159bg0.a.get((String) it6.next());
                                            if (c2102Uf0 == null) {
                                                arrayList16 = new ArrayList();
                                                it19 = list.iterator();
                                                while (it19.hasNext()) {
                                                    next7 = it19.next();
                                                    Iterator it24 = it6;
                                                    Iterator it25 = it19;
                                                    if (((Boolean) c2102Uf0.b.k((C2206Vf0) next7)).booleanValue()) {
                                                        arrayList16.add(next7);
                                                    }
                                                    it6 = it24;
                                                    it19 = it25;
                                                }
                                                it20 = it6;
                                                if (arrayList16.isEmpty()) {
                                                    it6 = it20;
                                                } else {
                                                    it21 = arrayList16.iterator();
                                                    do {
                                                        if (it21.hasNext()) {
                                                            next6 = it21.next();
                                                        } else {
                                                            next6 = null;
                                                        }
                                                        c2206Vf4 = (C2206Vf0) next6;
                                                        if (c2206Vf4 != null) {
                                                            interfaceC2622Zf0A = new C2414Xf0(c2206Vf4);
                                                        } else {
                                                            interfaceC2622Zf0A = C3159bg0.a(arrayList16);
                                                        }
                                                    } while (!AbstractC8011tn2.n(((C2206Vf0) next6).b, c2102Uf0.a));
                                                    c2206Vf4 = (C2206Vf0) next6;
                                                    if (c2206Vf4 != null) {
                                                        interfaceC2622Zf0A = new C2414Xf0(c2206Vf4);
                                                    } else {
                                                        interfaceC2622Zf0A = C3159bg0.a(arrayList16);
                                                    }
                                                }
                                            }
                                        } else {
                                            arrayList7 = new ArrayList();
                                            it7 = list.iterator();
                                            while (it7.hasNext()) {
                                                next5 = it7.next();
                                                C2206Vf0 c2206Vf6 = (C2206Vf0) next5;
                                                StringBuilder sbI = AbstractC6079mb1.i(c2206Vf6.b, " ");
                                                sbI.append(c2206Vf6.c);
                                                lowerCase2 = sbI.toString().toLowerCase(Locale.ROOT);
                                                if (arrayList5.isEmpty()) {
                                                    it17 = it7;
                                                    arrayList7.add(next5);
                                                } else {
                                                    it16 = arrayList5.iterator();
                                                    while (true) {
                                                        if (it16.hasNext()) {
                                                            it17 = it7;
                                                            it18 = it16;
                                                            if (!AbstractC5868ln2.x(lowerCase2, (String) it16.next(), false)) {
                                                                it7 = it17;
                                                                it16 = it18;
                                                            }
                                                        } else {
                                                            it17 = it7;
                                                            arrayList7.add(next5);
                                                        }
                                                    }
                                                }
                                                it7 = it17;
                                            }
                                            if (!arrayList7.isEmpty()) {
                                                arrayList12 = new ArrayList();
                                                it13 = arrayList7.iterator();
                                                while (it13.hasNext()) {
                                                    next4 = it13.next();
                                                    c2206Vf2 = (C2206Vf0) next4;
                                                    if (arrayList5.isEmpty()) {
                                                        arrayList15 = arrayList7;
                                                        it15 = it13;
                                                        arrayList12.add(next4);
                                                    } else {
                                                        it14 = arrayList5.iterator();
                                                        while (true) {
                                                            if (it14.hasNext()) {
                                                                arrayList15 = arrayList7;
                                                                it15 = it13;
                                                                c2206Vf3 = c2206Vf2;
                                                                if (!AbstractC5868ln2.x(c2206Vf2.b.toLowerCase(Locale.ROOT), (String) it14.next(), false)) {
                                                                    arrayList7 = arrayList15;
                                                                    it13 = it15;
                                                                    c2206Vf2 = c2206Vf3;
                                                                }
                                                            } else {
                                                                arrayList15 = arrayList7;
                                                                it15 = it13;
                                                                arrayList12.add(next4);
                                                            }
                                                        }
                                                    }
                                                    arrayList7 = arrayList15;
                                                    it13 = it15;
                                                }
                                                arrayList13 = arrayList7;
                                                if (arrayList12.isEmpty()) {
                                                    arrayList14 = arrayList13;
                                                } else {
                                                    arrayList14 = arrayList12;
                                                }
                                                interfaceC2622Zf0A = C3159bg0.a(arrayList14);
                                            } else {
                                                arrayList8 = new ArrayList();
                                                it8 = list.iterator();
                                                while (it8.hasNext()) {
                                                    next2 = it8.next();
                                                    Iterator it26 = it8;
                                                    List list4 = list;
                                                    List listD1 = AbstractC5868ln2.d0(((C2206Vf0) next2).b.toLowerCase(Locale.ROOT), new char[]{' ', '_', '-'}, 0, 6);
                                                    arrayList9 = new ArrayList(AbstractC7088qM.r(listD1, 10));
                                                    it9 = listD1.iterator();
                                                    while (it9.hasNext()) {
                                                        arrayList9.add(C3159bg0.b((String) it9.next()));
                                                    }
                                                    arrayList10 = new ArrayList();
                                                    it10 = arrayList5.iterator();
                                                    while (it10.hasNext()) {
                                                        next3 = it10.next();
                                                        ArrayList arrayList17 = arrayList5;
                                                        Iterator it27 = it10;
                                                        if (((String) next3).length() >= 3) {
                                                            arrayList10.add(next3);
                                                        }
                                                        it10 = it27;
                                                        arrayList5 = arrayList17;
                                                    }
                                                    ArrayList arrayList18 = arrayList5;
                                                    if (!(!arrayList10.isEmpty())) {
                                                        if (arrayList10.isEmpty()) {
                                                            arrayList8.add(next2);
                                                        }
                                                        it11 = arrayList10.iterator();
                                                        while (true) {
                                                            if (it11.hasNext()) {
                                                                arrayList8.add(next2);
                                                            }
                                                            str11 = (String) it11.next();
                                                            if (arrayList9.isEmpty()) {
                                                            }
                                                            it12 = arrayList9.iterator();
                                                            while (true) {
                                                                if (it12.hasNext()) {
                                                                }
                                                                arrayList11 = arrayList9;
                                                                if (AbstractC2894ag3.b((String) it12.next(), C3159bg0.b(str11))) {
                                                                }
                                                                arrayList9 = arrayList11;
                                                                break;
                                                                break;
                                                            }
                                                            arrayList9 = arrayList11;
                                                            break;
                                                            break;
                                                        }
                                                        break;
                                                    }
                                                    it8 = it26;
                                                    list = list4;
                                                    arrayList5 = arrayList18;
                                                }
                                                list2 = list;
                                                if (!arrayList8.isEmpty()) {
                                                    interfaceC2622Zf0A = C3159bg0.a(arrayList8);
                                                }
                                            }
                                        }
                                    }
                                    if (interfaceC2622Zf0A instanceof C2414Xf0) {
                                        if (interfaceC2622Zf0A instanceof C2518Yf0) {
                                            List list5 = ((C2518Yf0) interfaceC2622Zf0A).a;
                                            e10.getClass();
                                            String strF = AbstractC6079mb1.f("'", str9, "' se ek se zyada folder milte hain: ", E8.a(e10, list5), ". Kaunsa? User se poochho aur poore naam ya path ke saath dobara call karo. Abhi kuch copy nahi kiya.");
                                            i32.getClass();
                                            return new C0111Bb0(strF, "ambiguous", false);
                                        }
                                        str10 = str9;
                                        if (interfaceC2622Zf0A.equals(c2310Wf1)) {
                                            throw new C6288nN();
                                        }
                                        e10.getClass();
                                        String strF2 = AbstractC6079mb1.f("'", str10, "' naam ka koi photo folder is phone pe nahi mila. Jo folders hain: ", E8.a(e10, list2), ". User se poochho kaunsa folder, phir usi naam/path ke saath dobara call karo. Abhi kuch copy nahi kiya.");
                                        i32.getClass();
                                        return new C0111Bb0(strF2, "not_found", false);
                                    }
                                    c2206Vf0 = ((C2414Xf0) interfaceC2622Zf0A).a;
                                    if (c2206Vf0.d == 0) {
                                        e10.getClass();
                                        String str28 = "'" + c2206Vf0.b + "' folder me koi photo hi nahi hai. Kuch copy nahi kiya.";
                                        i32.getClass();
                                        return new C0111Bb0(str28, "nothing_to_do", false);
                                    }
                                    String str29 = c1404Nm2B.a;
                                    String str30 = c1404Nm2B.b;
                                    HashMap map3 = C3159bg0.a;
                                    strP0 = AbstractC5868ln2.p0(40, AbstractC5868ln2.s0(Pattern.compile("[^A-Za-z0-9 _\\-]+").matcher(AbstractC5868ln2.s0(str30).toString()).replaceAll("")).toString());
                                    if (AbstractC8011tn2.o(strP0)) {
                                        strP0 = "Person";
                                    }
                                    c3426cg0 = new C3426cg0(c2206Vf0, str29, str30, AbstractC6079mb1.e("Pictures/Maya/", strP0, "/"));
                                    C6639og0 c6639og0 = C6639og0.a;
                                    interfaceC4497gg0E = C6639og0.e(context, c3426cg0, Z80.t0);
                                    File file = AbstractC3806e6.a;
                                    AbstractC3806e6.c("FACE copy-folder start=" + interfaceC4497gg0E.getClass().getSimpleName() + " photos=" + c2206Vf0.d);
                                    if (interfaceC4497gg0E instanceof C3694dg0) {
                                        C5567kg0 c5567kg1 = ((C3694dg0) interfaceC4497gg0E).a;
                                        C3426cg0 c3426cg2 = c5567kg1.a;
                                        int i12 = c5567kg1.b;
                                        int i13 = c5567kg1.c;
                                        e10.getClass();
                                        String str31 = c3426cg2.a.b;
                                        StringBuilder sb = new StringBuilder("Ek folder scan pehle se chal raha hai (");
                                        AbstractC0707Gu0.p(sb, c3426cg2.c, ", '", str31, "': ");
                                        sb.append(i12);
                                        sb.append("/");
                                        sb.append(i13);
                                        sb.append(" ho gayi). Pehle use poora hone do, ya user 'rok do' bole to cancel hoga. Doosra abhi shuru NAHI kiya.");
                                        String string2 = sb.toString();
                                        i32.getClass();
                                        return new C0111Bb0(string2, "needs_input", false);
                                    }
                                    jElapsedRealtime = SystemClock.elapsedRealtime() + 8000;
                                    interfaceC5835lg0 = (InterfaceC5835lg0) C6639og0.c.O.getValue();
                                    e11 = e10;
                                    c1404Nm2 = c1404Nm2B;
                                    c2991b31 = c2991b34;
                                    c2206Vf1 = c2206Vf0;
                                    c3426cg1 = c3426cg0;
                                    z3 = interfaceC5835lg0 instanceof C5567kg0;
                                    if (z3 || SystemClock.elapsedRealtime() >= jElapsedRealtime) {
                                        xu3 = xu2;
                                        str13 = c3426cg1.d;
                                        if (interfaceC5835lg0 instanceof C4765hg0) {
                                            c4765hg0 = (C4765hg0) interfaceC5835lg0;
                                            i2 = c4765hg0.c;
                                            if (i2 <= 0 && c4765hg0.d == 0) {
                                                String str32 = c1404Nm2.b;
                                                e11.getClass();
                                                String str33 = str32 + " " + i2 + " photos me mili par " + AbstractC5868ln2.v0(str13, '/') + " me copy nahi ho payi (storage ne mana kiya). User ko sach batao; photos_of_person se gallery wali dikha sakti ho.";
                                                i32.getClass();
                                                return new C0111Bb0(str33, "error", false);
                                            }
                                            i3 = c4765hg0.d;
                                            if (i3 == 0) {
                                                String str34 = c1404Nm2.b;
                                                int i14 = c4765hg0.b;
                                                e11.getClass();
                                                StringBuilder sb2 = new StringBuilder("'");
                                                NK.i(i14, c2206Vf1.b, str7, " photos dekh li, ", sb2);
                                                sb2.append(str34);
                                                sb2.append(" kisi me nahi mili. Kuch copy nahi hua. (Chehra chhota ya andhere me ho to nahi milta.)");
                                                String string3 = sb2.toString();
                                                i32.getClass();
                                                return new C0111Bb0(string3, "nothing_to_do", true);
                                            }
                                            str25 = str7;
                                            str19 = c1404Nm2.b;
                                            i4 = c4765hg0.b;
                                            MayaForegroundService mayaForegroundService2 = i32.b;
                                            String str35 = c1404Nm2.a;
                                            c2991b31.R = i32;
                                            c2991b31.S = e11;
                                            c2991b31.T = str19;
                                            c2991b31.U = c2206Vf1;
                                            c2991b31.V = str13;
                                            c2991b31.W = null;
                                            c2991b31.Y = 1;
                                            c2991b31.Z = i4;
                                            c2991b31.a0 = i2;
                                            c2991b31.b0 = i3;
                                            c2991b31.e0 = 5;
                                            GD0 gd0 = MayaForegroundService.T5;
                                            objT3 = mayaForegroundService2.t3(str35, str13, c2991b31);
                                            if (objT3 == xu3) {
                                                return xu3;
                                            }
                                            str20 = str13;
                                            e12 = e11;
                                            i5 = i3;
                                            objH2 = objT3;
                                            c2206Vf5 = c2206Vf1;
                                            i6 = i4;
                                            i7 = 1;
                                            i34 = i32;
                                            if (i7 != 0) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            zBooleanValue = ((Boolean) objH2).booleanValue();
                                            e12.getClass();
                                            String strV0 = AbstractC5868ln2.v0(str20, '/');
                                            if (zBooleanValue) {
                                                str21 = " — album screen pe khul gaya.";
                                            } else {
                                                str21 = " — screen nahi khul payi; user Maya app me Settings → Advanced → Faces → Photos me dekh sakta hai.";
                                            }
                                            StringBuilder sb3 = new StringBuilder("'");
                                            NK.i(i6, c2206Vf5.b, str25, str24, sb3);
                                            NK.i(i2, str19, " ", " photos me mili, ", sb3);
                                            NK.i(i5, strV0, " me ab ", " photos hain", sb3);
                                            sb3.append(str21);
                                            return g(i34, z4, sb3.toString());
                                        }
                                        str14 = str7;
                                        if (interfaceC5835lg0 instanceof C5032ig0) {
                                            String str36 = c1404Nm2.b;
                                            C5032ig0 c5032ig0 = (C5032ig0) interfaceC5835lg0;
                                            int i15 = c5032ig0.c;
                                            int i16 = c5032ig0.d;
                                            int i17 = c5032ig0.e;
                                            int i18 = c5032ig0.f;
                                            int i19 = c5032ig0.b;
                                            e11.getClass();
                                            String strB = E8.b(i19);
                                            String strV1 = AbstractC5868ln2.v0(str13, '/');
                                            StringBuilder sb4 = new StringBuilder("'");
                                            AbstractC0707Gu0.p(sb4, c2206Vf1.b, "' ka scan beech me ruk gaya (", strB, "): ");
                                            AbstractC0094Ax.x(sb4, i16, str23, i15, " photos dekhi, ");
                                            NK.i(i17, str36, " ", str22, sb4);
                                            sb4.append(strV1);
                                            sb4.append(" me ");
                                            sb4.append(i18);
                                            sb4.append(" photos hain. Baaki abhi NAHI dekhi ja rahi — user ko sach batao; dobara bole to wahin se aage chalega.");
                                            String string4 = sb4.toString();
                                            i32.getClass();
                                            return new C0111Bb0(string4, "error", false);
                                        }
                                        str15 = str22;
                                        str16 = str23;
                                        if (z3) {
                                            String str37 = c1404Nm2.b;
                                            int i20 = c2206Vf1.d;
                                            e11.getClass();
                                            return g(i32, true, E8.c(str37, c2206Vf1, i20, str13));
                                        }
                                        C6639og0 c6639og1 = C6639og0.a;
                                        str17 = str15;
                                        C6639og0.e(context, c3426cg1, new C11(i32.b, 5));
                                        c5567kg0 = (C5567kg0) interfaceC5835lg0;
                                        if (c5567kg0.e > 0) {
                                            String str38 = c1404Nm2.b;
                                            int i21 = c5567kg0.c;
                                            e11.getClass();
                                            return new C0111Bb0(E8.c(str38, c2206Vf1, i21, str13), null, true);
                                        }
                                        mayaForegroundService = i32.b;
                                        str18 = c1404Nm2.a;
                                        c2991b31.R = i32;
                                        c2991b31.S = e11;
                                        c2991b31.T = c1404Nm2;
                                        c2991b31.U = c2206Vf1;
                                        c2991b31.V = interfaceC5835lg0;
                                        c2991b31.W = str13;
                                        c2991b31.e0 = 6;
                                        GD0 gd1 = MayaForegroundService.T5;
                                        if (mayaForegroundService.t3(str18, str13, c2991b31) == xu3) {
                                            return xu3;
                                        }
                                        i33 = i32;
                                        String str39 = c1404Nm2.b;
                                        C5567kg0 c5567kg2 = (C5567kg0) interfaceC5835lg0;
                                        int i22 = c5567kg2.b;
                                        int i23 = c5567kg2.c;
                                        int i24 = c5567kg2.d;
                                        int i25 = c5567kg2.e;
                                        e11.getClass();
                                        String strV2 = AbstractC5868ln2.v0(str13, '/');
                                        i8 = i23 - i22;
                                        if (i8 < 0) {
                                            i9 = 0;
                                        } else {
                                            i9 = i8;
                                        }
                                        StringBuilder sb5 = new StringBuilder("'");
                                        NK.i(i23, c2206Vf1.b, str14, str16, sb5);
                                        AbstractC0094Ax.s(i22, str24, str39, " ", sb5);
                                        AbstractC0094Ax.x(sb5, i24, str17, i25, " photos ");
                                        NK.i(i9, strV2, " me hain. Baaki ", " abhi check ho rahi hain (~", sb5);
                                        sb5.append((i8 / 240) + 1);
                                        sb5.append(" min) — poora hone pe main khud bata dungi. Abhi tak ka album screen pe khul gaya.");
                                        return g(i33, true, sb5.toString());
                                    }
                                    c2991b31.R = i32;
                                    c2991b31.S = context;
                                    c2991b31.T = e11;
                                    c2991b31.U = c1404Nm2;
                                    c2991b31.V = c2206Vf1;
                                    c2991b31.W = c3426cg1;
                                    c2991b31.X = jElapsedRealtime;
                                    c2991b31.e0 = 4;
                                    xu4 = xu2;
                                    if (R03.b(250L, c2991b31) == xu4) {
                                        return xu4;
                                    }
                                    interfaceC5835lg0 = (InterfaceC5835lg0) C6639og0.c.O.getValue();
                                    xu2 = xu4;
                                    z3 = interfaceC5835lg0 instanceof C5567kg0;
                                    if (z3) {
                                    }
                                    xu3 = xu2;
                                    str13 = c3426cg1.d;
                                    if (interfaceC5835lg0 instanceof C4765hg0) {
                                        c4765hg0 = (C4765hg0) interfaceC5835lg0;
                                        i2 = c4765hg0.c;
                                        if (i2 <= 0) {
                                        }
                                        i3 = c4765hg0.d;
                                        if (i3 == 0) {
                                            String str310 = c1404Nm2.b;
                                            int i110 = c4765hg0.b;
                                            e11.getClass();
                                            StringBuilder sb6 = new StringBuilder("'");
                                            NK.i(i110, c2206Vf1.b, str7, " photos dekh li, ", sb6);
                                            sb6.append(str310);
                                            sb6.append(" kisi me nahi mili. Kuch copy nahi hua. (Chehra chhota ya andhere me ho to nahi milta.)");
                                            String string5 = sb6.toString();
                                            i32.getClass();
                                            return new C0111Bb0(string5, "nothing_to_do", true);
                                        }
                                        str25 = str7;
                                        str19 = c1404Nm2.b;
                                        i4 = c4765hg0.b;
                                        MayaForegroundService mayaForegroundService3 = i32.b;
                                        String str311 = c1404Nm2.a;
                                        c2991b31.R = i32;
                                        c2991b31.S = e11;
                                        c2991b31.T = str19;
                                        c2991b31.U = c2206Vf1;
                                        c2991b31.V = str13;
                                        c2991b31.W = null;
                                        c2991b31.Y = 1;
                                        c2991b31.Z = i4;
                                        c2991b31.a0 = i2;
                                        c2991b31.b0 = i3;
                                        c2991b31.e0 = 5;
                                        GD0 gd2 = MayaForegroundService.T5;
                                        objT3 = mayaForegroundService3.t3(str311, str13, c2991b31);
                                        if (objT3 == xu3) {
                                            return xu3;
                                        }
                                        str20 = str13;
                                        e12 = e11;
                                        i5 = i3;
                                        objH2 = objT3;
                                        c2206Vf5 = c2206Vf1;
                                        i6 = i4;
                                        i7 = 1;
                                        i34 = i32;
                                        if (i7 != 0) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        zBooleanValue = ((Boolean) objH2).booleanValue();
                                        e12.getClass();
                                        String strV3 = AbstractC5868ln2.v0(str20, '/');
                                        if (zBooleanValue) {
                                            str21 = " — album screen pe khul gaya.";
                                        } else {
                                            str21 = " — screen nahi khul payi; user Maya app me Settings → Advanced → Faces → Photos me dekh sakta hai.";
                                        }
                                        StringBuilder sb7 = new StringBuilder("'");
                                        NK.i(i6, c2206Vf5.b, str25, str24, sb7);
                                        NK.i(i2, str19, " ", " photos me mili, ", sb7);
                                        NK.i(i5, strV3, " me ab ", " photos hain", sb7);
                                        sb7.append(str21);
                                        return g(i34, z4, sb7.toString());
                                    }
                                    str14 = str7;
                                    if (interfaceC5835lg0 instanceof C5032ig0) {
                                        String str312 = c1404Nm2.b;
                                        C5032ig0 c5032ig1 = (C5032ig0) interfaceC5835lg0;
                                        int i111 = c5032ig1.c;
                                        int i112 = c5032ig1.d;
                                        int i113 = c5032ig1.e;
                                        int i114 = c5032ig1.f;
                                        int i115 = c5032ig1.b;
                                        e11.getClass();
                                        String strB2 = E8.b(i115);
                                        String strV4 = AbstractC5868ln2.v0(str13, '/');
                                        StringBuilder sb8 = new StringBuilder("'");
                                        AbstractC0707Gu0.p(sb8, c2206Vf1.b, "' ka scan beech me ruk gaya (", strB2, "): ");
                                        AbstractC0094Ax.x(sb8, i112, str23, i111, " photos dekhi, ");
                                        NK.i(i113, str312, " ", str22, sb8);
                                        sb8.append(strV4);
                                        sb8.append(" me ");
                                        sb8.append(i114);
                                        sb8.append(" photos hain. Baaki abhi NAHI dekhi ja rahi — user ko sach batao; dobara bole to wahin se aage chalega.");
                                        String string6 = sb8.toString();
                                        i32.getClass();
                                        return new C0111Bb0(string6, "error", false);
                                    }
                                    str15 = str22;
                                    str16 = str23;
                                    if (z3) {
                                        String str313 = c1404Nm2.b;
                                        int i26 = c2206Vf1.d;
                                        e11.getClass();
                                        return g(i32, true, E8.c(str313, c2206Vf1, i26, str13));
                                    }
                                    C6639og0 c6639og2 = C6639og0.a;
                                    str17 = str15;
                                    C6639og0.e(context, c3426cg1, new C11(i32.b, 5));
                                    c5567kg0 = (C5567kg0) interfaceC5835lg0;
                                    if (c5567kg0.e > 0) {
                                        String str314 = c1404Nm2.b;
                                        int i27 = c5567kg0.c;
                                        e11.getClass();
                                        return new C0111Bb0(E8.c(str314, c2206Vf1, i27, str13), null, true);
                                    }
                                    mayaForegroundService = i32.b;
                                    str18 = c1404Nm2.a;
                                    c2991b31.R = i32;
                                    c2991b31.S = e11;
                                    c2991b31.T = c1404Nm2;
                                    c2991b31.U = c2206Vf1;
                                    c2991b31.V = interfaceC5835lg0;
                                    c2991b31.W = str13;
                                    c2991b31.e0 = 6;
                                    GD0 gd3 = MayaForegroundService.T5;
                                    if (mayaForegroundService.t3(str18, str13, c2991b31) == xu3) {
                                        return xu3;
                                    }
                                    i33 = i32;
                                    String str315 = c1404Nm2.b;
                                    C5567kg0 c5567kg3 = (C5567kg0) interfaceC5835lg0;
                                    int i28 = c5567kg3.b;
                                    int i29 = c5567kg3.c;
                                    int i210 = c5567kg3.d;
                                    int i211 = c5567kg3.e;
                                    e11.getClass();
                                    String strV5 = AbstractC5868ln2.v0(str13, '/');
                                    i8 = i29 - i28;
                                    if (i8 < 0) {
                                        i9 = 0;
                                    } else {
                                        i9 = i8;
                                    }
                                    StringBuilder sb9 = new StringBuilder("'");
                                    NK.i(i29, c2206Vf1.b, str14, str16, sb9);
                                    AbstractC0094Ax.s(i28, str24, str315, " ", sb9);
                                    AbstractC0094Ax.x(sb9, i210, str17, i211, " photos ");
                                    NK.i(i9, strV5, " me hain. Baaki ", " abhi check ho rahi hain (~", sb9);
                                    sb9.append((i8 / 240) + 1);
                                    sb9.append(" min) — poora hone pe main khud bata dungi. Abhi tak ka album screen pe khul gaya.");
                                    return g(i33, true, sb9.toString());
                                }
                                interfaceC2622Zf0A = C3159bg0.a(arrayList4);
                            }
                            list2 = list;
                            if (interfaceC2622Zf0A instanceof C2414Xf0) {
                                if (interfaceC2622Zf0A instanceof C2518Yf0) {
                                    List list6 = ((C2518Yf0) interfaceC2622Zf0A).a;
                                    e10.getClass();
                                    String strF3 = AbstractC6079mb1.f("'", str9, "' se ek se zyada folder milte hain: ", E8.a(e10, list6), ". Kaunsa? User se poochho aur poore naam ya path ke saath dobara call karo. Abhi kuch copy nahi kiya.");
                                    i32.getClass();
                                    return new C0111Bb0(strF3, "ambiguous", false);
                                }
                                str10 = str9;
                                if (interfaceC2622Zf0A.equals(c2310Wf1)) {
                                    throw new C6288nN();
                                }
                                e10.getClass();
                                String strF4 = AbstractC6079mb1.f("'", str10, "' naam ka koi photo folder is phone pe nahi mila. Jo folders hain: ", E8.a(e10, list2), ". User se poochho kaunsa folder, phir usi naam/path ke saath dobara call karo. Abhi kuch copy nahi kiya.");
                                i32.getClass();
                                return new C0111Bb0(strF4, "not_found", false);
                            }
                            c2206Vf0 = ((C2414Xf0) interfaceC2622Zf0A).a;
                            if (c2206Vf0.d == 0) {
                                e10.getClass();
                                String str210 = "'" + c2206Vf0.b + "' folder me koi photo hi nahi hai. Kuch copy nahi kiya.";
                                i32.getClass();
                                return new C0111Bb0(str210, "nothing_to_do", false);
                            }
                            String str211 = c1404Nm2B.a;
                            String str316 = c1404Nm2B.b;
                            HashMap map4 = C3159bg0.a;
                            strP0 = AbstractC5868ln2.p0(40, AbstractC5868ln2.s0(Pattern.compile("[^A-Za-z0-9 _\\-]+").matcher(AbstractC5868ln2.s0(str316).toString()).replaceAll("")).toString());
                            if (AbstractC8011tn2.o(strP0)) {
                                strP0 = "Person";
                            }
                            c3426cg0 = new C3426cg0(c2206Vf0, str211, str316, AbstractC6079mb1.e("Pictures/Maya/", strP0, "/"));
                            C6639og0 c6639og3 = C6639og0.a;
                            interfaceC4497gg0E = C6639og0.e(context, c3426cg0, Z80.t0);
                            File file2 = AbstractC3806e6.a;
                            AbstractC3806e6.c("FACE copy-folder start=" + interfaceC4497gg0E.getClass().getSimpleName() + " photos=" + c2206Vf0.d);
                            if (interfaceC4497gg0E instanceof C3694dg0) {
                                C5567kg0 c5567kg4 = ((C3694dg0) interfaceC4497gg0E).a;
                                C3426cg0 c3426cg3 = c5567kg4.a;
                                int i116 = c5567kg4.b;
                                int i117 = c5567kg4.c;
                                e10.getClass();
                                String str317 = c3426cg3.a.b;
                                StringBuilder sb10 = new StringBuilder("Ek folder scan pehle se chal raha hai (");
                                AbstractC0707Gu0.p(sb10, c3426cg3.c, ", '", str317, "': ");
                                sb10.append(i116);
                                sb10.append("/");
                                sb10.append(i117);
                                sb10.append(" ho gayi). Pehle use poora hone do, ya user 'rok do' bole to cancel hoga. Doosra abhi shuru NAHI kiya.");
                                String string7 = sb10.toString();
                                i32.getClass();
                                return new C0111Bb0(string7, "needs_input", false);
                            }
                            jElapsedRealtime = SystemClock.elapsedRealtime() + 8000;
                            interfaceC5835lg0 = (InterfaceC5835lg0) C6639og0.c.O.getValue();
                            e11 = e10;
                            c1404Nm2 = c1404Nm2B;
                            c2991b31 = c2991b34;
                            c2206Vf1 = c2206Vf0;
                            c3426cg1 = c3426cg0;
                            z3 = interfaceC5835lg0 instanceof C5567kg0;
                            if (z3) {
                            }
                            xu3 = xu2;
                            str13 = c3426cg1.d;
                            if (interfaceC5835lg0 instanceof C4765hg0) {
                                c4765hg0 = (C4765hg0) interfaceC5835lg0;
                                i2 = c4765hg0.c;
                                if (i2 <= 0) {
                                }
                                i3 = c4765hg0.d;
                                if (i3 == 0) {
                                    String str318 = c1404Nm2.b;
                                    int i118 = c4765hg0.b;
                                    e11.getClass();
                                    StringBuilder sb11 = new StringBuilder("'");
                                    NK.i(i118, c2206Vf1.b, str7, " photos dekh li, ", sb11);
                                    sb11.append(str318);
                                    sb11.append(" kisi me nahi mili. Kuch copy nahi hua. (Chehra chhota ya andhere me ho to nahi milta.)");
                                    String string8 = sb11.toString();
                                    i32.getClass();
                                    return new C0111Bb0(string8, "nothing_to_do", true);
                                }
                                str25 = str7;
                                str19 = c1404Nm2.b;
                                i4 = c4765hg0.b;
                                MayaForegroundService mayaForegroundService4 = i32.b;
                                String str319 = c1404Nm2.a;
                                c2991b31.R = i32;
                                c2991b31.S = e11;
                                c2991b31.T = str19;
                                c2991b31.U = c2206Vf1;
                                c2991b31.V = str13;
                                c2991b31.W = null;
                                c2991b31.Y = 1;
                                c2991b31.Z = i4;
                                c2991b31.a0 = i2;
                                c2991b31.b0 = i3;
                                c2991b31.e0 = 5;
                                GD0 gd4 = MayaForegroundService.T5;
                                objT3 = mayaForegroundService4.t3(str319, str13, c2991b31);
                                if (objT3 == xu3) {
                                    return xu3;
                                }
                                str20 = str13;
                                e12 = e11;
                                i5 = i3;
                                objH2 = objT3;
                                c2206Vf5 = c2206Vf1;
                                i6 = i4;
                                i7 = 1;
                                i34 = i32;
                                if (i7 != 0) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                zBooleanValue = ((Boolean) objH2).booleanValue();
                                e12.getClass();
                                String strV6 = AbstractC5868ln2.v0(str20, '/');
                                if (zBooleanValue) {
                                    str21 = " — album screen pe khul gaya.";
                                } else {
                                    str21 = " — screen nahi khul payi; user Maya app me Settings → Advanced → Faces → Photos me dekh sakta hai.";
                                }
                                StringBuilder sb12 = new StringBuilder("'");
                                NK.i(i6, c2206Vf5.b, str25, str24, sb12);
                                NK.i(i2, str19, " ", " photos me mili, ", sb12);
                                NK.i(i5, strV6, " me ab ", " photos hain", sb12);
                                sb12.append(str21);
                                return g(i34, z4, sb12.toString());
                            }
                            str14 = str7;
                            if (interfaceC5835lg0 instanceof C5032ig0) {
                                String str3110 = c1404Nm2.b;
                                C5032ig0 c5032ig2 = (C5032ig0) interfaceC5835lg0;
                                int i119 = c5032ig2.c;
                                int i1110 = c5032ig2.d;
                                int i1111 = c5032ig2.e;
                                int i1112 = c5032ig2.f;
                                int i1113 = c5032ig2.b;
                                e11.getClass();
                                String strB3 = E8.b(i1113);
                                String strV7 = AbstractC5868ln2.v0(str13, '/');
                                StringBuilder sb13 = new StringBuilder("'");
                                AbstractC0707Gu0.p(sb13, c2206Vf1.b, "' ka scan beech me ruk gaya (", strB3, "): ");
                                AbstractC0094Ax.x(sb13, i1110, str23, i119, " photos dekhi, ");
                                NK.i(i1111, str3110, " ", str22, sb13);
                                sb13.append(strV7);
                                sb13.append(" me ");
                                sb13.append(i1112);
                                sb13.append(" photos hain. Baaki abhi NAHI dekhi ja rahi — user ko sach batao; dobara bole to wahin se aage chalega.");
                                String string9 = sb13.toString();
                                i32.getClass();
                                return new C0111Bb0(string9, "error", false);
                            }
                            str15 = str22;
                            str16 = str23;
                            if (z3) {
                                String str3111 = c1404Nm2.b;
                                int i212 = c2206Vf1.d;
                                e11.getClass();
                                return g(i32, true, E8.c(str3111, c2206Vf1, i212, str13));
                            }
                            C6639og0 c6639og4 = C6639og0.a;
                            str17 = str15;
                            C6639og0.e(context, c3426cg1, new C11(i32.b, 5));
                            c5567kg0 = (C5567kg0) interfaceC5835lg0;
                            if (c5567kg0.e > 0) {
                                String str3112 = c1404Nm2.b;
                                int i213 = c5567kg0.c;
                                e11.getClass();
                                return new C0111Bb0(E8.c(str3112, c2206Vf1, i213, str13), null, true);
                            }
                            mayaForegroundService = i32.b;
                            str18 = c1404Nm2.a;
                            c2991b31.R = i32;
                            c2991b31.S = e11;
                            c2991b31.T = c1404Nm2;
                            c2991b31.U = c2206Vf1;
                            c2991b31.V = interfaceC5835lg0;
                            c2991b31.W = str13;
                            c2991b31.e0 = 6;
                            GD0 gd5 = MayaForegroundService.T5;
                            if (mayaForegroundService.t3(str18, str13, c2991b31) == xu3) {
                                return xu3;
                            }
                            i33 = i32;
                            String str3113 = c1404Nm2.b;
                            C5567kg0 c5567kg5 = (C5567kg0) interfaceC5835lg0;
                            int i214 = c5567kg5.b;
                            int i215 = c5567kg5.c;
                            int i216 = c5567kg5.d;
                            int i217 = c5567kg5.e;
                            e11.getClass();
                            String strV8 = AbstractC5868ln2.v0(str13, '/');
                            i8 = i215 - i214;
                            if (i8 < 0) {
                                i9 = 0;
                            } else {
                                i9 = i8;
                            }
                            StringBuilder sb14 = new StringBuilder("'");
                            NK.i(i215, c2206Vf1.b, str14, str16, sb14);
                            AbstractC0094Ax.s(i214, str24, str3113, " ", sb14);
                            AbstractC0094Ax.x(sb14, i216, str17, i217, " photos ");
                            NK.i(i9, strV8, " me hain. Baaki ", " abhi check ho rahi hain (~", sb14);
                            sb14.append((i8 / 240) + 1);
                            sb14.append(" min) — poora hone pe main khud bata dungi. Abhi tak ka album screen pe khul gaya.");
                            return g(i33, true, sb14.toString());
                        }
                        list2 = list;
                        xu2 = xu5;
                        str9 = str8;
                        c2310Wf1 = c2310Wf0;
                        interfaceC2622Zf0A = c2310Wf1;
                        if (interfaceC2622Zf0A instanceof C2414Xf0) {
                            if (interfaceC2622Zf0A instanceof C2518Yf0) {
                                List list7 = ((C2518Yf0) interfaceC2622Zf0A).a;
                                e10.getClass();
                                String strF5 = AbstractC6079mb1.f("'", str9, "' se ek se zyada folder milte hain: ", E8.a(e10, list7), ". Kaunsa? User se poochho aur poore naam ya path ke saath dobara call karo. Abhi kuch copy nahi kiya.");
                                i32.getClass();
                                return new C0111Bb0(strF5, "ambiguous", false);
                            }
                            str10 = str9;
                            if (interfaceC2622Zf0A.equals(c2310Wf1)) {
                                throw new C6288nN();
                            }
                            e10.getClass();
                            String strF6 = AbstractC6079mb1.f("'", str10, "' naam ka koi photo folder is phone pe nahi mila. Jo folders hain: ", E8.a(e10, list2), ". User se poochho kaunsa folder, phir usi naam/path ke saath dobara call karo. Abhi kuch copy nahi kiya.");
                            i32.getClass();
                            return new C0111Bb0(strF6, "not_found", false);
                        }
                        c2206Vf0 = ((C2414Xf0) interfaceC2622Zf0A).a;
                        if (c2206Vf0.d == 0) {
                            e10.getClass();
                            String str212 = "'" + c2206Vf0.b + "' folder me koi photo hi nahi hai. Kuch copy nahi kiya.";
                            i32.getClass();
                            return new C0111Bb0(str212, "nothing_to_do", false);
                        }
                        String str213 = c1404Nm2B.a;
                        String str3114 = c1404Nm2B.b;
                        HashMap map5 = C3159bg0.a;
                        strP0 = AbstractC5868ln2.p0(40, AbstractC5868ln2.s0(Pattern.compile("[^A-Za-z0-9 _\\-]+").matcher(AbstractC5868ln2.s0(str3114).toString()).replaceAll("")).toString());
                        if (AbstractC8011tn2.o(strP0)) {
                            strP0 = "Person";
                        }
                        c3426cg0 = new C3426cg0(c2206Vf0, str213, str3114, AbstractC6079mb1.e("Pictures/Maya/", strP0, "/"));
                        C6639og0 c6639og5 = C6639og0.a;
                        interfaceC4497gg0E = C6639og0.e(context, c3426cg0, Z80.t0);
                        File file3 = AbstractC3806e6.a;
                        AbstractC3806e6.c("FACE copy-folder start=" + interfaceC4497gg0E.getClass().getSimpleName() + " photos=" + c2206Vf0.d);
                        if (interfaceC4497gg0E instanceof C3694dg0) {
                            C5567kg0 c5567kg6 = ((C3694dg0) interfaceC4497gg0E).a;
                            C3426cg0 c3426cg4 = c5567kg6.a;
                            int i1114 = c5567kg6.b;
                            int i1115 = c5567kg6.c;
                            e10.getClass();
                            String str3115 = c3426cg4.a.b;
                            StringBuilder sb15 = new StringBuilder("Ek folder scan pehle se chal raha hai (");
                            AbstractC0707Gu0.p(sb15, c3426cg4.c, ", '", str3115, "': ");
                            sb15.append(i1114);
                            sb15.append("/");
                            sb15.append(i1115);
                            sb15.append(" ho gayi). Pehle use poora hone do, ya user 'rok do' bole to cancel hoga. Doosra abhi shuru NAHI kiya.");
                            String string10 = sb15.toString();
                            i32.getClass();
                            return new C0111Bb0(string10, "needs_input", false);
                        }
                        jElapsedRealtime = SystemClock.elapsedRealtime() + 8000;
                        interfaceC5835lg0 = (InterfaceC5835lg0) C6639og0.c.O.getValue();
                        e11 = e10;
                        c1404Nm2 = c1404Nm2B;
                        c2991b31 = c2991b34;
                        c2206Vf1 = c2206Vf0;
                        c3426cg1 = c3426cg0;
                        z3 = interfaceC5835lg0 instanceof C5567kg0;
                        if (z3) {
                        }
                        xu3 = xu2;
                        str13 = c3426cg1.d;
                        if (interfaceC5835lg0 instanceof C4765hg0) {
                            c4765hg0 = (C4765hg0) interfaceC5835lg0;
                            i2 = c4765hg0.c;
                            if (i2 <= 0) {
                            }
                            i3 = c4765hg0.d;
                            if (i3 == 0) {
                                String str3116 = c1404Nm2.b;
                                int i1116 = c4765hg0.b;
                                e11.getClass();
                                StringBuilder sb16 = new StringBuilder("'");
                                NK.i(i1116, c2206Vf1.b, str7, " photos dekh li, ", sb16);
                                sb16.append(str3116);
                                sb16.append(" kisi me nahi mili. Kuch copy nahi hua. (Chehra chhota ya andhere me ho to nahi milta.)");
                                String string11 = sb16.toString();
                                i32.getClass();
                                return new C0111Bb0(string11, "nothing_to_do", true);
                            }
                            str25 = str7;
                            str19 = c1404Nm2.b;
                            i4 = c4765hg0.b;
                            MayaForegroundService mayaForegroundService5 = i32.b;
                            String str3117 = c1404Nm2.a;
                            c2991b31.R = i32;
                            c2991b31.S = e11;
                            c2991b31.T = str19;
                            c2991b31.U = c2206Vf1;
                            c2991b31.V = str13;
                            c2991b31.W = null;
                            c2991b31.Y = 1;
                            c2991b31.Z = i4;
                            c2991b31.a0 = i2;
                            c2991b31.b0 = i3;
                            c2991b31.e0 = 5;
                            GD0 gd6 = MayaForegroundService.T5;
                            objT3 = mayaForegroundService5.t3(str3117, str13, c2991b31);
                            if (objT3 == xu3) {
                                return xu3;
                            }
                            str20 = str13;
                            e12 = e11;
                            i5 = i3;
                            objH2 = objT3;
                            c2206Vf5 = c2206Vf1;
                            i6 = i4;
                            i7 = 1;
                            i34 = i32;
                            if (i7 != 0) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            zBooleanValue = ((Boolean) objH2).booleanValue();
                            e12.getClass();
                            String strV9 = AbstractC5868ln2.v0(str20, '/');
                            if (zBooleanValue) {
                                str21 = " — album screen pe khul gaya.";
                            } else {
                                str21 = " — screen nahi khul payi; user Maya app me Settings → Advanced → Faces → Photos me dekh sakta hai.";
                            }
                            StringBuilder sb17 = new StringBuilder("'");
                            NK.i(i6, c2206Vf5.b, str25, str24, sb17);
                            NK.i(i2, str19, " ", " photos me mili, ", sb17);
                            NK.i(i5, strV9, " me ab ", " photos hain", sb17);
                            sb17.append(str21);
                            return g(i34, z4, sb17.toString());
                        }
                        str14 = str7;
                        if (interfaceC5835lg0 instanceof C5032ig0) {
                            String str3118 = c1404Nm2.b;
                            C5032ig0 c5032ig3 = (C5032ig0) interfaceC5835lg0;
                            int i1117 = c5032ig3.c;
                            int i1118 = c5032ig3.d;
                            int i1119 = c5032ig3.e;
                            int i11110 = c5032ig3.f;
                            int i11111 = c5032ig3.b;
                            e11.getClass();
                            String strB4 = E8.b(i11111);
                            String strV10 = AbstractC5868ln2.v0(str13, '/');
                            StringBuilder sb18 = new StringBuilder("'");
                            AbstractC0707Gu0.p(sb18, c2206Vf1.b, "' ka scan beech me ruk gaya (", strB4, "): ");
                            AbstractC0094Ax.x(sb18, i1118, str23, i1117, " photos dekhi, ");
                            NK.i(i1119, str3118, " ", str22, sb18);
                            sb18.append(strV10);
                            sb18.append(" me ");
                            sb18.append(i11110);
                            sb18.append(" photos hain. Baaki abhi NAHI dekhi ja rahi — user ko sach batao; dobara bole to wahin se aage chalega.");
                            String string12 = sb18.toString();
                            i32.getClass();
                            return new C0111Bb0(string12, "error", false);
                        }
                        str15 = str22;
                        str16 = str23;
                        if (z3) {
                            String str3119 = c1404Nm2.b;
                            int i218 = c2206Vf1.d;
                            e11.getClass();
                            return g(i32, true, E8.c(str3119, c2206Vf1, i218, str13));
                        }
                        C6639og0 c6639og6 = C6639og0.a;
                        str17 = str15;
                        C6639og0.e(context, c3426cg1, new C11(i32.b, 5));
                        c5567kg0 = (C5567kg0) interfaceC5835lg0;
                        if (c5567kg0.e > 0) {
                            String str31110 = c1404Nm2.b;
                            int i219 = c5567kg0.c;
                            e11.getClass();
                            return new C0111Bb0(E8.c(str31110, c2206Vf1, i219, str13), null, true);
                        }
                        mayaForegroundService = i32.b;
                        str18 = c1404Nm2.a;
                        c2991b31.R = i32;
                        c2991b31.S = e11;
                        c2991b31.T = c1404Nm2;
                        c2991b31.U = c2206Vf1;
                        c2991b31.V = interfaceC5835lg0;
                        c2991b31.W = str13;
                        c2991b31.e0 = 6;
                        GD0 gd7 = MayaForegroundService.T5;
                        if (mayaForegroundService.t3(str18, str13, c2991b31) == xu3) {
                            return xu3;
                        }
                        i33 = i32;
                        String str31111 = c1404Nm2.b;
                        C5567kg0 c5567kg7 = (C5567kg0) interfaceC5835lg0;
                        int i2110 = c5567kg7.b;
                        int i2111 = c5567kg7.c;
                        int i2112 = c5567kg7.d;
                        int i2113 = c5567kg7.e;
                        e11.getClass();
                        String strV11 = AbstractC5868ln2.v0(str13, '/');
                        i8 = i2111 - i2110;
                        if (i8 < 0) {
                            i9 = 0;
                        } else {
                            i9 = i8;
                        }
                        StringBuilder sb19 = new StringBuilder("'");
                        NK.i(i2111, c2206Vf1.b, str14, str16, sb19);
                        AbstractC0094Ax.s(i2110, str24, str31111, " ", sb19);
                        AbstractC0094Ax.x(sb19, i2112, str17, i2113, " photos ");
                        NK.i(i9, strV11, " me hain. Baaki ", " abhi check ho rahi hain (~", sb19);
                        sb19.append((i8 / 240) + 1);
                        sb19.append(" min) — poora hone pe main khud bata dungi. Abhi tak ka album screen pe khul gaya.");
                        return g(i33, true, sb19.toString());
                    }
                    c2991b32 = c2991b31;
                    xu = xu5;
                    str7 = "' ki ";
                    z = false;
                    c9561zb1.getClass();
                    if (z) {
                        it2 = C9561zb0.j.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                it3 = it2;
                                if (!AbstractC2894ag3.b(((C1404Nm2) next).c, "boss")) {
                                    it2 = it3;
                                }
                            } else {
                                next = null;
                            }
                        }
                        c1404Nm2B = (C1404Nm2) next;
                    } else {
                        c1404Nm2B = C9561zb0.b(str3);
                    }
                    if (c1404Nm2B == null) {
                        if (!z) {
                            c9561zb1.getClass();
                            if (!C9561zb0.j.isEmpty()) {
                                List list8 = C9561zb0.j;
                                arrayList = new ArrayList(AbstractC7088qM.r(list8, 10));
                                it = list8.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(((C1404Nm2) it.next()).b);
                                }
                                e9.getClass();
                                StringBuilder sbN2 = AbstractC0094Ax.n("'", str3, "' naam se koi chehra saved nahi hai, isliye folder me unhe dhoondh nahi sakti.", arrayList.isEmpty() ? "" : AbstractC6079mb1.e(" Saved: ", AbstractC6552oM.Q(arrayList, null, null, null, null, 63), "."), " Unka chehra save karne ke liye: '");
                                sbN2.append(str3);
                                sbN2.append(" ka chehra save karo' (wo saamne hon).");
                                String string13 = sbN2.toString();
                                i32.getClass();
                                return new C0111Bb0(string13, "not_found", false);
                            }
                        }
                        e9.getClass();
                        i32.getClass();
                        return new C0111Bb0("User ka apna chehra abhi saved nahi hai, isliye folder me use dhoondh nahi sakti. Bolo: pehle 'mera chehra save karo' (1 minute, 5 views), phir ye kaam hoga.", "needs_input", false);
                    }
                    ExecutorC8203uX executorC8203uX3 = AbstractC5651l00.b;
                    C3526d31 c3526d32 = new C3526d31(context, null);
                    c2991b33 = c2991b32;
                    c2991b33.R = i32;
                    c2991b33.S = str6;
                    c2991b33.T = context;
                    c2991b33.U = e9;
                    c2991b33.V = c1404Nm2B;
                    c2991b33.W = null;
                    c2991b33.e0 = 3;
                    objH2 = AbstractC5030if3.h(executorC8203uX3, c3526d32, c2991b33);
                    xu5 = xu;
                    if (objH2 == xu5) {
                        return xu5;
                    }
                    str8 = str6;
                    e10 = e9;
                    list = (List) objH2;
                    if (list.isEmpty()) {
                        e10.getClass();
                        i32.getClass();
                        return new C0111Bb0("Gallery me koi photo folder nahi mila (ya photos padhne ki permission nahi hai). Kuch copy nahi kiya.", "not_found", false);
                    }
                    if (AbstractC8011tn2.o(str8)) {
                        e10.getClass();
                        String str214 = "Kaunse folder se? User ne folder nahi bataya. Is phone pe photo folders: " + E8.a(e10, list) + ". User se poochho kaunsa, aur `folder` me uska naam ya path deke dobara call karo. Poori gallery (nayi photos) ke liye photos_of_person hai.";
                        i32.getClass();
                        return new C0111Bb0(str214, "needs_input", false);
                    }
                    HashMap map6 = C3159bg0.a;
                    c2991b34 = c2991b33;
                    lowerCase = AbstractC5868ln2.X("file://", AbstractC5868ln2.s0(str8).toString().replace('\\', '/')).toLowerCase(Locale.ROOT);
                    it4 = C3159bg0.c.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            str12 = (String) it4.next();
                            it22 = it4;
                            i = 0;
                            if (AbstractC8011tn2.u(lowerCase, str12, false)) {
                                lowerCase = AbstractC5868ln2.X(str12, lowerCase);
                            } else {
                                it4 = it22;
                            }
                        } else {
                            i = 0;
                        }
                    }
                    char[] cArr2 = new char[1];
                    cArr2[i] = '/';
                    List listO2 = AbstractC0094Ax.o("\\s+", i, AbstractC5868ln2.s0(AbstractC5868ln2.t0(lowerCase, cArr2)).toString());
                    arrayList2 = new ArrayList();
                    while (r10.hasNext()) {
                        if (((String) obj).length() > 0) {
                            arrayList2.add(obj);
                        }
                    }
                    strQ = AbstractC6552oM.Q(arrayList2, " ", null, null, null, 62);
                    length = strQ.length();
                    c2310Wf0 = C2310Wf0.a;
                    if (length == 0) {
                        list2 = list;
                        xu2 = xu5;
                        str9 = str8;
                        c2310Wf1 = c2310Wf0;
                        interfaceC2622Zf0A = c2310Wf1;
                    } else {
                        arrayList3 = new ArrayList();
                        it5 = list.iterator();
                        while (it5.hasNext()) {
                            C2310Wf0 c2310Wf3 = c2310Wf0;
                            next8 = it5.next();
                            Iterator it28 = it5;
                            XU xu7 = xu5;
                            String str215 = str8;
                            if (AbstractC8011tn2.n(AbstractC5868ln2.v0(((C2206Vf0) next8).c, '/'), strQ)) {
                                arrayList3.add(next8);
                            }
                            c2310Wf0 = c2310Wf3;
                            it5 = it28;
                            str8 = str215;
                            xu5 = xu7;
                        }
                        xu2 = xu5;
                        str9 = str8;
                        c2310Wf1 = c2310Wf0;
                        z2 = !arrayList3.isEmpty();
                        HashMap map7 = C3159bg0.a;
                        if (z2) {
                            interfaceC2622Zf0A = C3159bg0.a(arrayList3);
                        } else {
                            arrayList4 = new ArrayList();
                            while (r8.hasNext()) {
                                if (AbstractC8011tn2.n(((C2206Vf0) obj2).b, strQ)) {
                                    arrayList4.add(obj2);
                                }
                            }
                            if (!(!arrayList4.isEmpty())) {
                                interfaceC2622Zf0A = C3159bg0.a(arrayList4);
                            } else {
                                List listD2 = AbstractC5868ln2.d0(strQ, new char[]{' '}, 0, 6);
                                arrayList5 = new ArrayList();
                                while (r8.hasNext()) {
                                    if (!AbstractC8011tn2.o((String) obj3)) {
                                        arrayList5.add(obj3);
                                    }
                                }
                                arrayList6 = new ArrayList();
                                while (r10.hasNext()) {
                                    if (!C3159bg0.b.contains((String) obj4)) {
                                        arrayList6.add(obj4);
                                    }
                                }
                                if (!arrayList6.isEmpty()) {
                                    arrayList5 = arrayList6;
                                }
                                it6 = arrayList5.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        c2102Uf0 = (C2102Uf0) C3159bg0.a.get((String) it6.next());
                                        if (c2102Uf0 == null) {
                                            arrayList16 = new ArrayList();
                                            it19 = list.iterator();
                                            while (it19.hasNext()) {
                                                next7 = it19.next();
                                                Iterator it29 = it6;
                                                Iterator it210 = it19;
                                                if (((Boolean) c2102Uf0.b.k((C2206Vf0) next7)).booleanValue()) {
                                                    arrayList16.add(next7);
                                                }
                                                it6 = it29;
                                                it19 = it210;
                                            }
                                            it20 = it6;
                                            if (arrayList16.isEmpty()) {
                                                it21 = arrayList16.iterator();
                                                do {
                                                    if (it21.hasNext()) {
                                                        next6 = it21.next();
                                                    } else {
                                                        next6 = null;
                                                    }
                                                    c2206Vf4 = (C2206Vf0) next6;
                                                    if (c2206Vf4 != null) {
                                                        interfaceC2622Zf0A = new C2414Xf0(c2206Vf4);
                                                    } else {
                                                        interfaceC2622Zf0A = C3159bg0.a(arrayList16);
                                                    }
                                                } while (!AbstractC8011tn2.n(((C2206Vf0) next6).b, c2102Uf0.a));
                                                c2206Vf4 = (C2206Vf0) next6;
                                                if (c2206Vf4 != null) {
                                                    interfaceC2622Zf0A = new C2414Xf0(c2206Vf4);
                                                } else {
                                                    interfaceC2622Zf0A = C3159bg0.a(arrayList16);
                                                }
                                            } else {
                                                it6 = it20;
                                            }
                                        }
                                    } else {
                                        arrayList7 = new ArrayList();
                                        it7 = list.iterator();
                                        while (it7.hasNext()) {
                                            next5 = it7.next();
                                            C2206Vf0 c2206Vf7 = (C2206Vf0) next5;
                                            StringBuilder sbI2 = AbstractC6079mb1.i(c2206Vf7.b, " ");
                                            sbI2.append(c2206Vf7.c);
                                            lowerCase2 = sbI2.toString().toLowerCase(Locale.ROOT);
                                            if (arrayList5.isEmpty()) {
                                                it17 = it7;
                                                arrayList7.add(next5);
                                            } else {
                                                it16 = arrayList5.iterator();
                                                while (true) {
                                                    if (it16.hasNext()) {
                                                        it17 = it7;
                                                        it18 = it16;
                                                        if (!AbstractC5868ln2.x(lowerCase2, (String) it16.next(), false)) {
                                                            it7 = it17;
                                                            it16 = it18;
                                                        }
                                                    } else {
                                                        it17 = it7;
                                                        arrayList7.add(next5);
                                                    }
                                                }
                                            }
                                            it7 = it17;
                                        }
                                        if (!arrayList7.isEmpty()) {
                                            arrayList12 = new ArrayList();
                                            it13 = arrayList7.iterator();
                                            while (it13.hasNext()) {
                                                next4 = it13.next();
                                                c2206Vf2 = (C2206Vf0) next4;
                                                if (arrayList5.isEmpty()) {
                                                    arrayList15 = arrayList7;
                                                    it15 = it13;
                                                    arrayList12.add(next4);
                                                } else {
                                                    it14 = arrayList5.iterator();
                                                    while (true) {
                                                        if (it14.hasNext()) {
                                                            arrayList15 = arrayList7;
                                                            it15 = it13;
                                                            c2206Vf3 = c2206Vf2;
                                                            if (!AbstractC5868ln2.x(c2206Vf2.b.toLowerCase(Locale.ROOT), (String) it14.next(), false)) {
                                                                arrayList7 = arrayList15;
                                                                it13 = it15;
                                                                c2206Vf2 = c2206Vf3;
                                                            }
                                                        } else {
                                                            arrayList15 = arrayList7;
                                                            it15 = it13;
                                                            arrayList12.add(next4);
                                                        }
                                                    }
                                                }
                                                arrayList7 = arrayList15;
                                                it13 = it15;
                                            }
                                            arrayList13 = arrayList7;
                                            if (arrayList12.isEmpty()) {
                                                arrayList14 = arrayList13;
                                            } else {
                                                arrayList14 = arrayList12;
                                            }
                                            interfaceC2622Zf0A = C3159bg0.a(arrayList14);
                                        } else {
                                            arrayList8 = new ArrayList();
                                            it8 = list.iterator();
                                            while (it8.hasNext()) {
                                                next2 = it8.next();
                                                Iterator it211 = it8;
                                                List list9 = list;
                                                List listD3 = AbstractC5868ln2.d0(((C2206Vf0) next2).b.toLowerCase(Locale.ROOT), new char[]{' ', '_', '-'}, 0, 6);
                                                arrayList9 = new ArrayList(AbstractC7088qM.r(listD3, 10));
                                                it9 = listD3.iterator();
                                                while (it9.hasNext()) {
                                                    arrayList9.add(C3159bg0.b((String) it9.next()));
                                                }
                                                arrayList10 = new ArrayList();
                                                it10 = arrayList5.iterator();
                                                while (it10.hasNext()) {
                                                    next3 = it10.next();
                                                    ArrayList arrayList19 = arrayList5;
                                                    Iterator it212 = it10;
                                                    if (((String) next3).length() >= 3) {
                                                        arrayList10.add(next3);
                                                    }
                                                    it10 = it212;
                                                    arrayList5 = arrayList19;
                                                }
                                                ArrayList arrayList110 = arrayList5;
                                                if (!(!arrayList10.isEmpty())) {
                                                    if (arrayList10.isEmpty()) {
                                                        arrayList8.add(next2);
                                                    }
                                                    it11 = arrayList10.iterator();
                                                    while (true) {
                                                        if (it11.hasNext()) {
                                                            arrayList8.add(next2);
                                                        }
                                                        str11 = (String) it11.next();
                                                        if (arrayList9.isEmpty()) {
                                                        }
                                                        it12 = arrayList9.iterator();
                                                        while (true) {
                                                            if (it12.hasNext()) {
                                                            }
                                                            arrayList11 = arrayList9;
                                                            if (AbstractC2894ag3.b((String) it12.next(), C3159bg0.b(str11))) {
                                                            }
                                                            arrayList9 = arrayList11;
                                                            break;
                                                            break;
                                                        }
                                                        arrayList9 = arrayList11;
                                                        break;
                                                        break;
                                                    }
                                                    break;
                                                }
                                                it8 = it211;
                                                list = list9;
                                                arrayList5 = arrayList110;
                                            }
                                            list2 = list;
                                            if (!arrayList8.isEmpty()) {
                                                interfaceC2622Zf0A = C3159bg0.a(arrayList8);
                                            } else {
                                                interfaceC2622Zf0A = c2310Wf1;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        list2 = list;
                    }
                    if (interfaceC2622Zf0A instanceof C2414Xf0) {
                        if (interfaceC2622Zf0A instanceof C2518Yf0) {
                            List list10 = ((C2518Yf0) interfaceC2622Zf0A).a;
                            e10.getClass();
                            String strF7 = AbstractC6079mb1.f("'", str9, "' se ek se zyada folder milte hain: ", E8.a(e10, list10), ". Kaunsa? User se poochho aur poore naam ya path ke saath dobara call karo. Abhi kuch copy nahi kiya.");
                            i32.getClass();
                            return new C0111Bb0(strF7, "ambiguous", false);
                        }
                        str10 = str9;
                        if (interfaceC2622Zf0A.equals(c2310Wf1)) {
                            throw new C6288nN();
                        }
                        e10.getClass();
                        String strF8 = AbstractC6079mb1.f("'", str10, "' naam ka koi photo folder is phone pe nahi mila. Jo folders hain: ", E8.a(e10, list2), ". User se poochho kaunsa folder, phir usi naam/path ke saath dobara call karo. Abhi kuch copy nahi kiya.");
                        i32.getClass();
                        return new C0111Bb0(strF8, "not_found", false);
                    }
                    c2206Vf0 = ((C2414Xf0) interfaceC2622Zf0A).a;
                    if (c2206Vf0.d == 0) {
                        e10.getClass();
                        String str216 = "'" + c2206Vf0.b + "' folder me koi photo hi nahi hai. Kuch copy nahi kiya.";
                        i32.getClass();
                        return new C0111Bb0(str216, "nothing_to_do", false);
                    }
                    String str217 = c1404Nm2B.a;
                    String str31112 = c1404Nm2B.b;
                    HashMap map8 = C3159bg0.a;
                    strP0 = AbstractC5868ln2.p0(40, AbstractC5868ln2.s0(Pattern.compile("[^A-Za-z0-9 _\\-]+").matcher(AbstractC5868ln2.s0(str31112).toString()).replaceAll("")).toString());
                    if (AbstractC8011tn2.o(strP0)) {
                        strP0 = "Person";
                    }
                    c3426cg0 = new C3426cg0(c2206Vf0, str217, str31112, AbstractC6079mb1.e("Pictures/Maya/", strP0, "/"));
                    C6639og0 c6639og7 = C6639og0.a;
                    interfaceC4497gg0E = C6639og0.e(context, c3426cg0, Z80.t0);
                    File file4 = AbstractC3806e6.a;
                    AbstractC3806e6.c("FACE copy-folder start=" + interfaceC4497gg0E.getClass().getSimpleName() + " photos=" + c2206Vf0.d);
                    if (interfaceC4497gg0E instanceof C3694dg0) {
                        C5567kg0 c5567kg8 = ((C3694dg0) interfaceC4497gg0E).a;
                        C3426cg0 c3426cg5 = c5567kg8.a;
                        int i11112 = c5567kg8.b;
                        int i11113 = c5567kg8.c;
                        e10.getClass();
                        String str31113 = c3426cg5.a.b;
                        StringBuilder sb110 = new StringBuilder("Ek folder scan pehle se chal raha hai (");
                        AbstractC0707Gu0.p(sb110, c3426cg5.c, ", '", str31113, "': ");
                        sb110.append(i11112);
                        sb110.append("/");
                        sb110.append(i11113);
                        sb110.append(" ho gayi). Pehle use poora hone do, ya user 'rok do' bole to cancel hoga. Doosra abhi shuru NAHI kiya.");
                        String string14 = sb110.toString();
                        i32.getClass();
                        return new C0111Bb0(string14, "needs_input", false);
                    }
                    jElapsedRealtime = SystemClock.elapsedRealtime() + 8000;
                    interfaceC5835lg0 = (InterfaceC5835lg0) C6639og0.c.O.getValue();
                    e11 = e10;
                    c1404Nm2 = c1404Nm2B;
                    c2991b31 = c2991b34;
                    c2206Vf1 = c2206Vf0;
                    c3426cg1 = c3426cg0;
                    z3 = interfaceC5835lg0 instanceof C5567kg0;
                    if (z3) {
                    }
                    xu3 = xu2;
                    str13 = c3426cg1.d;
                    if (interfaceC5835lg0 instanceof C4765hg0) {
                        c4765hg0 = (C4765hg0) interfaceC5835lg0;
                        i2 = c4765hg0.c;
                        if (i2 <= 0) {
                        }
                        i3 = c4765hg0.d;
                        if (i3 == 0) {
                            String str31114 = c1404Nm2.b;
                            int i11114 = c4765hg0.b;
                            e11.getClass();
                            StringBuilder sb111 = new StringBuilder("'");
                            NK.i(i11114, c2206Vf1.b, str7, " photos dekh li, ", sb111);
                            sb111.append(str31114);
                            sb111.append(" kisi me nahi mili. Kuch copy nahi hua. (Chehra chhota ya andhere me ho to nahi milta.)");
                            String string15 = sb111.toString();
                            i32.getClass();
                            return new C0111Bb0(string15, "nothing_to_do", true);
                        }
                        str25 = str7;
                        str19 = c1404Nm2.b;
                        i4 = c4765hg0.b;
                        MayaForegroundService mayaForegroundService6 = i32.b;
                        String str31115 = c1404Nm2.a;
                        c2991b31.R = i32;
                        c2991b31.S = e11;
                        c2991b31.T = str19;
                        c2991b31.U = c2206Vf1;
                        c2991b31.V = str13;
                        c2991b31.W = null;
                        c2991b31.Y = 1;
                        c2991b31.Z = i4;
                        c2991b31.a0 = i2;
                        c2991b31.b0 = i3;
                        c2991b31.e0 = 5;
                        GD0 gd8 = MayaForegroundService.T5;
                        objT3 = mayaForegroundService6.t3(str31115, str13, c2991b31);
                        if (objT3 == xu3) {
                            return xu3;
                        }
                        str20 = str13;
                        e12 = e11;
                        i5 = i3;
                        objH2 = objT3;
                        c2206Vf5 = c2206Vf1;
                        i6 = i4;
                        i7 = 1;
                        i34 = i32;
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        zBooleanValue = ((Boolean) objH2).booleanValue();
                        e12.getClass();
                        String strV12 = AbstractC5868ln2.v0(str20, '/');
                        if (zBooleanValue) {
                            str21 = " — album screen pe khul gaya.";
                        } else {
                            str21 = " — screen nahi khul payi; user Maya app me Settings → Advanced → Faces → Photos me dekh sakta hai.";
                        }
                        StringBuilder sb112 = new StringBuilder("'");
                        NK.i(i6, c2206Vf5.b, str25, str24, sb112);
                        NK.i(i2, str19, " ", " photos me mili, ", sb112);
                        NK.i(i5, strV12, " me ab ", " photos hain", sb112);
                        sb112.append(str21);
                        return g(i34, z4, sb112.toString());
                    }
                    str14 = str7;
                    if (interfaceC5835lg0 instanceof C5032ig0) {
                        String str31116 = c1404Nm2.b;
                        C5032ig0 c5032ig4 = (C5032ig0) interfaceC5835lg0;
                        int i11115 = c5032ig4.c;
                        int i11116 = c5032ig4.d;
                        int i11117 = c5032ig4.e;
                        int i11118 = c5032ig4.f;
                        int i11119 = c5032ig4.b;
                        e11.getClass();
                        String strB5 = E8.b(i11119);
                        String strV13 = AbstractC5868ln2.v0(str13, '/');
                        StringBuilder sb113 = new StringBuilder("'");
                        AbstractC0707Gu0.p(sb113, c2206Vf1.b, "' ka scan beech me ruk gaya (", strB5, "): ");
                        AbstractC0094Ax.x(sb113, i11116, str23, i11115, " photos dekhi, ");
                        NK.i(i11117, str31116, " ", str22, sb113);
                        sb113.append(strV13);
                        sb113.append(" me ");
                        sb113.append(i11118);
                        sb113.append(" photos hain. Baaki abhi NAHI dekhi ja rahi — user ko sach batao; dobara bole to wahin se aage chalega.");
                        String string16 = sb113.toString();
                        i32.getClass();
                        return new C0111Bb0(string16, "error", false);
                    }
                    str15 = str22;
                    str16 = str23;
                    if (z3) {
                        String str31117 = c1404Nm2.b;
                        int i2114 = c2206Vf1.d;
                        e11.getClass();
                        return g(i32, true, E8.c(str31117, c2206Vf1, i2114, str13));
                    }
                    C6639og0 c6639og8 = C6639og0.a;
                    str17 = str15;
                    C6639og0.e(context, c3426cg1, new C11(i32.b, 5));
                    c5567kg0 = (C5567kg0) interfaceC5835lg0;
                    if (c5567kg0.e > 0) {
                        String str31118 = c1404Nm2.b;
                        int i2115 = c5567kg0.c;
                        e11.getClass();
                        return new C0111Bb0(E8.c(str31118, c2206Vf1, i2115, str13), null, true);
                    }
                    mayaForegroundService = i32.b;
                    str18 = c1404Nm2.a;
                    c2991b31.R = i32;
                    c2991b31.S = e11;
                    c2991b31.T = c1404Nm2;
                    c2991b31.U = c2206Vf1;
                    c2991b31.V = interfaceC5835lg0;
                    c2991b31.W = str13;
                    c2991b31.e0 = 6;
                    GD0 gd9 = MayaForegroundService.T5;
                    if (mayaForegroundService.t3(str18, str13, c2991b31) == xu3) {
                        return xu3;
                    }
                    i33 = i32;
                    String str31119 = c1404Nm2.b;
                    C5567kg0 c5567kg9 = (C5567kg0) interfaceC5835lg0;
                    int i2116 = c5567kg9.b;
                    int i2117 = c5567kg9.c;
                    int i2118 = c5567kg9.d;
                    int i2119 = c5567kg9.e;
                    e11.getClass();
                    String strV14 = AbstractC5868ln2.v0(str13, '/');
                    i8 = i2117 - i2116;
                    if (i8 < 0) {
                        i9 = 0;
                    } else {
                        i9 = i8;
                    }
                    StringBuilder sb114 = new StringBuilder("'");
                    NK.i(i2117, c2206Vf1.b, str14, str16, sb114);
                    AbstractC0094Ax.s(i2116, str24, str31119, " ", sb114);
                    AbstractC0094Ax.x(sb114, i2118, str17, i2119, " photos ");
                    NK.i(i9, strV14, " me hain. Baaki ", " abhi check ho rahi hain (~", sb114);
                    sb114.append((i8 / 240) + 1);
                    sb114.append(" min) — poora hone pe main khud bata dungi. Abhi tak ka album screen pe khul gaya.");
                    return g(i33, true, sb114.toString());
                }
                c2991b32 = c2991b31;
                xu = xu5;
                str7 = "' ki ";
                z = true;
                c9561zb1.getClass();
                if (z) {
                    it2 = C9561zb0.j.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            it3 = it2;
                            if (!AbstractC2894ag3.b(((C1404Nm2) next).c, "boss")) {
                                it2 = it3;
                            }
                        } else {
                            next = null;
                        }
                    }
                    c1404Nm2B = (C1404Nm2) next;
                } else {
                    c1404Nm2B = C9561zb0.b(str3);
                }
                if (c1404Nm2B == null) {
                    if (!z) {
                        c9561zb1.getClass();
                        if (!C9561zb0.j.isEmpty()) {
                            List list11 = C9561zb0.j;
                            arrayList = new ArrayList(AbstractC7088qM.r(list11, 10));
                            it = list11.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((C1404Nm2) it.next()).b);
                            }
                            e9.getClass();
                            StringBuilder sbN3 = AbstractC0094Ax.n("'", str3, "' naam se koi chehra saved nahi hai, isliye folder me unhe dhoondh nahi sakti.", arrayList.isEmpty() ? "" : AbstractC6079mb1.e(" Saved: ", AbstractC6552oM.Q(arrayList, null, null, null, null, 63), "."), " Unka chehra save karne ke liye: '");
                            sbN3.append(str3);
                            sbN3.append(" ka chehra save karo' (wo saamne hon).");
                            String string17 = sbN3.toString();
                            i32.getClass();
                            return new C0111Bb0(string17, "not_found", false);
                        }
                    }
                    e9.getClass();
                    i32.getClass();
                    return new C0111Bb0("User ka apna chehra abhi saved nahi hai, isliye folder me use dhoondh nahi sakti. Bolo: pehle 'mera chehra save karo' (1 minute, 5 views), phir ye kaam hoga.", "needs_input", false);
                }
                ExecutorC8203uX executorC8203uX4 = AbstractC5651l00.b;
                C3526d31 c3526d33 = new C3526d31(context, null);
                c2991b33 = c2991b32;
                c2991b33.R = i32;
                c2991b33.S = str6;
                c2991b33.T = context;
                c2991b33.U = e9;
                c2991b33.V = c1404Nm2B;
                c2991b33.W = null;
                c2991b33.e0 = 3;
                objH2 = AbstractC5030if3.h(executorC8203uX4, c3526d33, c2991b33);
                xu5 = xu;
                if (objH2 == xu5) {
                    return xu5;
                }
                str8 = str6;
                e10 = e9;
                list = (List) objH2;
                if (list.isEmpty()) {
                    e10.getClass();
                    i32.getClass();
                    return new C0111Bb0("Gallery me koi photo folder nahi mila (ya photos padhne ki permission nahi hai). Kuch copy nahi kiya.", "not_found", false);
                }
                if (AbstractC8011tn2.o(str8)) {
                    e10.getClass();
                    String str218 = "Kaunse folder se? User ne folder nahi bataya. Is phone pe photo folders: " + E8.a(e10, list) + ". User se poochho kaunsa, aur `folder` me uska naam ya path deke dobara call karo. Poori gallery (nayi photos) ke liye photos_of_person hai.";
                    i32.getClass();
                    return new C0111Bb0(str218, "needs_input", false);
                }
                HashMap map9 = C3159bg0.a;
                c2991b34 = c2991b33;
                lowerCase = AbstractC5868ln2.X("file://", AbstractC5868ln2.s0(str8).toString().replace('\\', '/')).toLowerCase(Locale.ROOT);
                it4 = C3159bg0.c.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        str12 = (String) it4.next();
                        it22 = it4;
                        i = 0;
                        if (AbstractC8011tn2.u(lowerCase, str12, false)) {
                            lowerCase = AbstractC5868ln2.X(str12, lowerCase);
                        } else {
                            it4 = it22;
                        }
                    } else {
                        i = 0;
                    }
                }
                char[] cArr3 = new char[1];
                cArr3[i] = '/';
                List listO3 = AbstractC0094Ax.o("\\s+", i, AbstractC5868ln2.s0(AbstractC5868ln2.t0(lowerCase, cArr3)).toString());
                arrayList2 = new ArrayList();
                while (r10.hasNext()) {
                    if (((String) obj).length() > 0) {
                        arrayList2.add(obj);
                    }
                }
                strQ = AbstractC6552oM.Q(arrayList2, " ", null, null, null, 62);
                length = strQ.length();
                c2310Wf0 = C2310Wf0.a;
                if (length == 0) {
                    list2 = list;
                    xu2 = xu5;
                    str9 = str8;
                    c2310Wf1 = c2310Wf0;
                    interfaceC2622Zf0A = c2310Wf1;
                } else {
                    arrayList3 = new ArrayList();
                    it5 = list.iterator();
                    while (it5.hasNext()) {
                        C2310Wf0 c2310Wf4 = c2310Wf0;
                        next8 = it5.next();
                        Iterator it213 = it5;
                        XU xu8 = xu5;
                        String str219 = str8;
                        if (AbstractC8011tn2.n(AbstractC5868ln2.v0(((C2206Vf0) next8).c, '/'), strQ)) {
                            arrayList3.add(next8);
                        }
                        c2310Wf0 = c2310Wf4;
                        it5 = it213;
                        str8 = str219;
                        xu5 = xu8;
                    }
                    xu2 = xu5;
                    str9 = str8;
                    c2310Wf1 = c2310Wf0;
                    z2 = !arrayList3.isEmpty();
                    HashMap map10 = C3159bg0.a;
                    if (z2) {
                        interfaceC2622Zf0A = C3159bg0.a(arrayList3);
                    } else {
                        arrayList4 = new ArrayList();
                        while (r8.hasNext()) {
                            if (AbstractC8011tn2.n(((C2206Vf0) obj2).b, strQ)) {
                                arrayList4.add(obj2);
                            }
                        }
                        if (!(!arrayList4.isEmpty())) {
                            interfaceC2622Zf0A = C3159bg0.a(arrayList4);
                        } else {
                            List listD4 = AbstractC5868ln2.d0(strQ, new char[]{' '}, 0, 6);
                            arrayList5 = new ArrayList();
                            while (r8.hasNext()) {
                                if (!AbstractC8011tn2.o((String) obj3)) {
                                    arrayList5.add(obj3);
                                }
                            }
                            arrayList6 = new ArrayList();
                            while (r10.hasNext()) {
                                if (!C3159bg0.b.contains((String) obj4)) {
                                    arrayList6.add(obj4);
                                }
                            }
                            if (!arrayList6.isEmpty()) {
                                arrayList5 = arrayList6;
                            }
                            it6 = arrayList5.iterator();
                            while (true) {
                                if (it6.hasNext()) {
                                    c2102Uf0 = (C2102Uf0) C3159bg0.a.get((String) it6.next());
                                    if (c2102Uf0 == null) {
                                        arrayList16 = new ArrayList();
                                        it19 = list.iterator();
                                        while (it19.hasNext()) {
                                            next7 = it19.next();
                                            Iterator it214 = it6;
                                            Iterator it215 = it19;
                                            if (((Boolean) c2102Uf0.b.k((C2206Vf0) next7)).booleanValue()) {
                                                arrayList16.add(next7);
                                            }
                                            it6 = it214;
                                            it19 = it215;
                                        }
                                        it20 = it6;
                                        if (arrayList16.isEmpty()) {
                                            it21 = arrayList16.iterator();
                                            do {
                                                if (it21.hasNext()) {
                                                    next6 = it21.next();
                                                } else {
                                                    next6 = null;
                                                }
                                                c2206Vf4 = (C2206Vf0) next6;
                                                if (c2206Vf4 != null) {
                                                    interfaceC2622Zf0A = new C2414Xf0(c2206Vf4);
                                                } else {
                                                    interfaceC2622Zf0A = C3159bg0.a(arrayList16);
                                                }
                                            } while (!AbstractC8011tn2.n(((C2206Vf0) next6).b, c2102Uf0.a));
                                            c2206Vf4 = (C2206Vf0) next6;
                                            if (c2206Vf4 != null) {
                                                interfaceC2622Zf0A = new C2414Xf0(c2206Vf4);
                                            } else {
                                                interfaceC2622Zf0A = C3159bg0.a(arrayList16);
                                            }
                                        } else {
                                            it6 = it20;
                                        }
                                    }
                                } else {
                                    arrayList7 = new ArrayList();
                                    it7 = list.iterator();
                                    while (it7.hasNext()) {
                                        next5 = it7.next();
                                        C2206Vf0 c2206Vf8 = (C2206Vf0) next5;
                                        StringBuilder sbI3 = AbstractC6079mb1.i(c2206Vf8.b, " ");
                                        sbI3.append(c2206Vf8.c);
                                        lowerCase2 = sbI3.toString().toLowerCase(Locale.ROOT);
                                        if (arrayList5.isEmpty()) {
                                            it17 = it7;
                                            arrayList7.add(next5);
                                        } else {
                                            it16 = arrayList5.iterator();
                                            while (true) {
                                                if (it16.hasNext()) {
                                                    it17 = it7;
                                                    it18 = it16;
                                                    if (!AbstractC5868ln2.x(lowerCase2, (String) it16.next(), false)) {
                                                        it7 = it17;
                                                        it16 = it18;
                                                    }
                                                } else {
                                                    it17 = it7;
                                                    arrayList7.add(next5);
                                                }
                                            }
                                        }
                                        it7 = it17;
                                    }
                                    if (!arrayList7.isEmpty()) {
                                        arrayList12 = new ArrayList();
                                        it13 = arrayList7.iterator();
                                        while (it13.hasNext()) {
                                            next4 = it13.next();
                                            c2206Vf2 = (C2206Vf0) next4;
                                            if (arrayList5.isEmpty()) {
                                                arrayList15 = arrayList7;
                                                it15 = it13;
                                                arrayList12.add(next4);
                                            } else {
                                                it14 = arrayList5.iterator();
                                                while (true) {
                                                    if (it14.hasNext()) {
                                                        arrayList15 = arrayList7;
                                                        it15 = it13;
                                                        c2206Vf3 = c2206Vf2;
                                                        if (!AbstractC5868ln2.x(c2206Vf2.b.toLowerCase(Locale.ROOT), (String) it14.next(), false)) {
                                                            arrayList7 = arrayList15;
                                                            it13 = it15;
                                                            c2206Vf2 = c2206Vf3;
                                                        }
                                                    } else {
                                                        arrayList15 = arrayList7;
                                                        it15 = it13;
                                                        arrayList12.add(next4);
                                                    }
                                                }
                                            }
                                            arrayList7 = arrayList15;
                                            it13 = it15;
                                        }
                                        arrayList13 = arrayList7;
                                        if (arrayList12.isEmpty()) {
                                            arrayList14 = arrayList13;
                                        } else {
                                            arrayList14 = arrayList12;
                                        }
                                        interfaceC2622Zf0A = C3159bg0.a(arrayList14);
                                    } else {
                                        arrayList8 = new ArrayList();
                                        it8 = list.iterator();
                                        while (it8.hasNext()) {
                                            next2 = it8.next();
                                            Iterator it216 = it8;
                                            List list12 = list;
                                            List listD5 = AbstractC5868ln2.d0(((C2206Vf0) next2).b.toLowerCase(Locale.ROOT), new char[]{' ', '_', '-'}, 0, 6);
                                            arrayList9 = new ArrayList(AbstractC7088qM.r(listD5, 10));
                                            it9 = listD5.iterator();
                                            while (it9.hasNext()) {
                                                arrayList9.add(C3159bg0.b((String) it9.next()));
                                            }
                                            arrayList10 = new ArrayList();
                                            it10 = arrayList5.iterator();
                                            while (it10.hasNext()) {
                                                next3 = it10.next();
                                                ArrayList arrayList111 = arrayList5;
                                                Iterator it217 = it10;
                                                if (((String) next3).length() >= 3) {
                                                    arrayList10.add(next3);
                                                }
                                                it10 = it217;
                                                arrayList5 = arrayList111;
                                            }
                                            ArrayList arrayList112 = arrayList5;
                                            if (!(!arrayList10.isEmpty())) {
                                                if (arrayList10.isEmpty()) {
                                                    arrayList8.add(next2);
                                                }
                                                it11 = arrayList10.iterator();
                                                while (true) {
                                                    if (it11.hasNext()) {
                                                        arrayList8.add(next2);
                                                    }
                                                    str11 = (String) it11.next();
                                                    if (arrayList9.isEmpty()) {
                                                    }
                                                    it12 = arrayList9.iterator();
                                                    while (true) {
                                                        if (it12.hasNext()) {
                                                        }
                                                        arrayList11 = arrayList9;
                                                        if (AbstractC2894ag3.b((String) it12.next(), C3159bg0.b(str11))) {
                                                        }
                                                        arrayList9 = arrayList11;
                                                        break;
                                                        break;
                                                    }
                                                    arrayList9 = arrayList11;
                                                    break;
                                                    break;
                                                }
                                                break;
                                            }
                                            it8 = it216;
                                            list = list12;
                                            arrayList5 = arrayList112;
                                        }
                                        list2 = list;
                                        if (!arrayList8.isEmpty()) {
                                            interfaceC2622Zf0A = C3159bg0.a(arrayList8);
                                        } else {
                                            interfaceC2622Zf0A = c2310Wf1;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    list2 = list;
                }
                if (interfaceC2622Zf0A instanceof C2414Xf0) {
                    if (interfaceC2622Zf0A instanceof C2518Yf0) {
                        List list13 = ((C2518Yf0) interfaceC2622Zf0A).a;
                        e10.getClass();
                        String strF9 = AbstractC6079mb1.f("'", str9, "' se ek se zyada folder milte hain: ", E8.a(e10, list13), ". Kaunsa? User se poochho aur poore naam ya path ke saath dobara call karo. Abhi kuch copy nahi kiya.");
                        i32.getClass();
                        return new C0111Bb0(strF9, "ambiguous", false);
                    }
                    str10 = str9;
                    if (interfaceC2622Zf0A.equals(c2310Wf1)) {
                        throw new C6288nN();
                    }
                    e10.getClass();
                    String strF10 = AbstractC6079mb1.f("'", str10, "' naam ka koi photo folder is phone pe nahi mila. Jo folders hain: ", E8.a(e10, list2), ". User se poochho kaunsa folder, phir usi naam/path ke saath dobara call karo. Abhi kuch copy nahi kiya.");
                    i32.getClass();
                    return new C0111Bb0(strF10, "not_found", false);
                }
                c2206Vf0 = ((C2414Xf0) interfaceC2622Zf0A).a;
                if (c2206Vf0.d == 0) {
                    e10.getClass();
                    String str2110 = "'" + c2206Vf0.b + "' folder me koi photo hi nahi hai. Kuch copy nahi kiya.";
                    i32.getClass();
                    return new C0111Bb0(str2110, "nothing_to_do", false);
                }
                String str2111 = c1404Nm2B.a;
                String str311110 = c1404Nm2B.b;
                HashMap map11 = C3159bg0.a;
                strP0 = AbstractC5868ln2.p0(40, AbstractC5868ln2.s0(Pattern.compile("[^A-Za-z0-9 _\\-]+").matcher(AbstractC5868ln2.s0(str311110).toString()).replaceAll("")).toString());
                if (AbstractC8011tn2.o(strP0)) {
                    strP0 = "Person";
                }
                c3426cg0 = new C3426cg0(c2206Vf0, str2111, str311110, AbstractC6079mb1.e("Pictures/Maya/", strP0, "/"));
                C6639og0 c6639og9 = C6639og0.a;
                interfaceC4497gg0E = C6639og0.e(context, c3426cg0, Z80.t0);
                File file5 = AbstractC3806e6.a;
                AbstractC3806e6.c("FACE copy-folder start=" + interfaceC4497gg0E.getClass().getSimpleName() + " photos=" + c2206Vf0.d);
                if (interfaceC4497gg0E instanceof C3694dg0) {
                    C5567kg0 c5567kg10 = ((C3694dg0) interfaceC4497gg0E).a;
                    C3426cg0 c3426cg6 = c5567kg10.a;
                    int i111110 = c5567kg10.b;
                    int i111111 = c5567kg10.c;
                    e10.getClass();
                    String str311111 = c3426cg6.a.b;
                    StringBuilder sb115 = new StringBuilder("Ek folder scan pehle se chal raha hai (");
                    AbstractC0707Gu0.p(sb115, c3426cg6.c, ", '", str311111, "': ");
                    sb115.append(i111110);
                    sb115.append("/");
                    sb115.append(i111111);
                    sb115.append(" ho gayi). Pehle use poora hone do, ya user 'rok do' bole to cancel hoga. Doosra abhi shuru NAHI kiya.");
                    String string18 = sb115.toString();
                    i32.getClass();
                    return new C0111Bb0(string18, "needs_input", false);
                }
                jElapsedRealtime = SystemClock.elapsedRealtime() + 8000;
                interfaceC5835lg0 = (InterfaceC5835lg0) C6639og0.c.O.getValue();
                e11 = e10;
                c1404Nm2 = c1404Nm2B;
                c2991b31 = c2991b34;
                c2206Vf1 = c2206Vf0;
                c3426cg1 = c3426cg0;
                z3 = interfaceC5835lg0 instanceof C5567kg0;
                if (z3) {
                }
                xu3 = xu2;
                str13 = c3426cg1.d;
                if (interfaceC5835lg0 instanceof C4765hg0) {
                    c4765hg0 = (C4765hg0) interfaceC5835lg0;
                    i2 = c4765hg0.c;
                    if (i2 <= 0) {
                    }
                    i3 = c4765hg0.d;
                    if (i3 == 0) {
                        String str311112 = c1404Nm2.b;
                        int i111112 = c4765hg0.b;
                        e11.getClass();
                        StringBuilder sb116 = new StringBuilder("'");
                        NK.i(i111112, c2206Vf1.b, str7, " photos dekh li, ", sb116);
                        sb116.append(str311112);
                        sb116.append(" kisi me nahi mili. Kuch copy nahi hua. (Chehra chhota ya andhere me ho to nahi milta.)");
                        String string19 = sb116.toString();
                        i32.getClass();
                        return new C0111Bb0(string19, "nothing_to_do", true);
                    }
                    str25 = str7;
                    str19 = c1404Nm2.b;
                    i4 = c4765hg0.b;
                    MayaForegroundService mayaForegroundService7 = i32.b;
                    String str311113 = c1404Nm2.a;
                    c2991b31.R = i32;
                    c2991b31.S = e11;
                    c2991b31.T = str19;
                    c2991b31.U = c2206Vf1;
                    c2991b31.V = str13;
                    c2991b31.W = null;
                    c2991b31.Y = 1;
                    c2991b31.Z = i4;
                    c2991b31.a0 = i2;
                    c2991b31.b0 = i3;
                    c2991b31.e0 = 5;
                    GD0 gd10 = MayaForegroundService.T5;
                    objT3 = mayaForegroundService7.t3(str311113, str13, c2991b31);
                    if (objT3 == xu3) {
                        return xu3;
                    }
                    str20 = str13;
                    e12 = e11;
                    i5 = i3;
                    objH2 = objT3;
                    c2206Vf5 = c2206Vf1;
                    i6 = i4;
                    i7 = 1;
                    i34 = i32;
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    zBooleanValue = ((Boolean) objH2).booleanValue();
                    e12.getClass();
                    String strV15 = AbstractC5868ln2.v0(str20, '/');
                    if (zBooleanValue) {
                        str21 = " — album screen pe khul gaya.";
                    } else {
                        str21 = " — screen nahi khul payi; user Maya app me Settings → Advanced → Faces → Photos me dekh sakta hai.";
                    }
                    StringBuilder sb117 = new StringBuilder("'");
                    NK.i(i6, c2206Vf5.b, str25, str24, sb117);
                    NK.i(i2, str19, " ", " photos me mili, ", sb117);
                    NK.i(i5, strV15, " me ab ", " photos hain", sb117);
                    sb117.append(str21);
                    return g(i34, z4, sb117.toString());
                }
                str14 = str7;
                if (interfaceC5835lg0 instanceof C5032ig0) {
                    String str311114 = c1404Nm2.b;
                    C5032ig0 c5032ig5 = (C5032ig0) interfaceC5835lg0;
                    int i111113 = c5032ig5.c;
                    int i111114 = c5032ig5.d;
                    int i111115 = c5032ig5.e;
                    int i111116 = c5032ig5.f;
                    int i111117 = c5032ig5.b;
                    e11.getClass();
                    String strB6 = E8.b(i111117);
                    String strV16 = AbstractC5868ln2.v0(str13, '/');
                    StringBuilder sb118 = new StringBuilder("'");
                    AbstractC0707Gu0.p(sb118, c2206Vf1.b, "' ka scan beech me ruk gaya (", strB6, "): ");
                    AbstractC0094Ax.x(sb118, i111114, str23, i111113, " photos dekhi, ");
                    NK.i(i111115, str311114, " ", str22, sb118);
                    sb118.append(strV16);
                    sb118.append(" me ");
                    sb118.append(i111116);
                    sb118.append(" photos hain. Baaki abhi NAHI dekhi ja rahi — user ko sach batao; dobara bole to wahin se aage chalega.");
                    String string110 = sb118.toString();
                    i32.getClass();
                    return new C0111Bb0(string110, "error", false);
                }
                str15 = str22;
                str16 = str23;
                if (z3) {
                    String str311115 = c1404Nm2.b;
                    int i21110 = c2206Vf1.d;
                    e11.getClass();
                    return g(i32, true, E8.c(str311115, c2206Vf1, i21110, str13));
                }
                C6639og0 c6639og10 = C6639og0.a;
                str17 = str15;
                C6639og0.e(context, c3426cg1, new C11(i32.b, 5));
                c5567kg0 = (C5567kg0) interfaceC5835lg0;
                if (c5567kg0.e > 0) {
                    String str311116 = c1404Nm2.b;
                    int i21111 = c5567kg0.c;
                    e11.getClass();
                    return new C0111Bb0(E8.c(str311116, c2206Vf1, i21111, str13), null, true);
                }
                mayaForegroundService = i32.b;
                str18 = c1404Nm2.a;
                c2991b31.R = i32;
                c2991b31.S = e11;
                c2991b31.T = c1404Nm2;
                c2991b31.U = c2206Vf1;
                c2991b31.V = interfaceC5835lg0;
                c2991b31.W = str13;
                c2991b31.e0 = 6;
                GD0 gd11 = MayaForegroundService.T5;
                if (mayaForegroundService.t3(str18, str13, c2991b31) == xu3) {
                    return xu3;
                }
                i33 = i32;
                String str311117 = c1404Nm2.b;
                C5567kg0 c5567kg11 = (C5567kg0) interfaceC5835lg0;
                int i21112 = c5567kg11.b;
                int i21113 = c5567kg11.c;
                int i21114 = c5567kg11.d;
                int i21115 = c5567kg11.e;
                e11.getClass();
                String strV17 = AbstractC5868ln2.v0(str13, '/');
                i8 = i21113 - i21112;
                if (i8 < 0) {
                    i9 = 0;
                } else {
                    i9 = i8;
                }
                StringBuilder sb119 = new StringBuilder("'");
                NK.i(i21113, c2206Vf1.b, str14, str16, sb119);
                AbstractC0094Ax.s(i21112, str24, str311117, " ", sb119);
                AbstractC0094Ax.x(sb119, i21114, str17, i21115, " photos ");
                NK.i(i9, strV17, " me hain. Baaki ", " abhi check ho rahi hain (~", sb119);
                sb119.append((i8 / 240) + 1);
                sb119.append(" min) — poora hone pe main khud bata dungi. Abhi tak ka album screen pe khul gaya.");
                return g(i33, true, sb119.toString());
            case 1:
                C9561zb0 c9561zb3 = (C9561zb0) c2991b31.W;
                E8 e14 = (E8) c2991b31.V;
                Context context2 = (Context) c2991b31.U;
                String str40 = (String) c2991b31.T;
                String str41 = (String) c2991b31.S;
                I31 i36 = c2991b31.R;
                Gg3.i(objH2);
                i31 = i36;
                str4 = str40;
                str3 = str41;
                applicationContext = context2;
                e8 = e14;
                c9561zb0 = c9561zb3;
                if (!AbstractC6078mb0.g(applicationContext)) {
                    AbstractC6078mb0.c(applicationContext);
                    e8.getClass();
                    i31.getClass();
                    return new C0111Bb0("Chehra pehchanne ka model abhi download ho raha hai — ek-do minute me dobara poochhna.", "needs_input", false);
                }
                c2991b31.R = i31;
                c2991b31.S = str3;
                c2991b31.T = str4;
                c2991b31.U = applicationContext;
                c2991b31.V = e8;
                c2991b31.W = c9561zb0;
                str5 = str4;
                c2991b31.e0 = 2;
                objH = i31.h(c2991b31, str3, false);
                if (objH == xu5) {
                    return xu5;
                }
                e9 = e8;
                context = applicationContext;
                c9561zb1 = c9561zb0;
                str6 = str5;
                I31 i37 = i31;
                objH2 = objH;
                i32 = i37;
                if (!((Boolean) objH2).booleanValue()) {
                    c9561zb1.getClass();
                    if (C9561zb0.b(str3) == null) {
                        LQ1 lq2 = AbstractC5269ja0.a;
                        c2991b32 = c2991b31;
                        xu = xu5;
                        str7 = "' ki ";
                        strD = UH0.d(UH0.a, 0L, 3);
                        if (strD == null) {
                            strD = "";
                        }
                        if (AbstractC5269ja0.a(str3, strD, MayaForegroundService.H6)) {
                        }
                        c9561zb1.getClass();
                        if (z) {
                            it2 = C9561zb0.j.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    it3 = it2;
                                    if (!AbstractC2894ag3.b(((C1404Nm2) next).c, "boss")) {
                                        it2 = it3;
                                    }
                                } else {
                                    next = null;
                                }
                            }
                            c1404Nm2B = (C1404Nm2) next;
                        } else {
                            c1404Nm2B = C9561zb0.b(str3);
                        }
                        if (c1404Nm2B == null) {
                            if (!z) {
                                c9561zb1.getClass();
                                if (!C9561zb0.j.isEmpty()) {
                                    List list14 = C9561zb0.j;
                                    arrayList = new ArrayList(AbstractC7088qM.r(list14, 10));
                                    it = list14.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(((C1404Nm2) it.next()).b);
                                    }
                                    e9.getClass();
                                    StringBuilder sbN4 = AbstractC0094Ax.n("'", str3, "' naam se koi chehra saved nahi hai, isliye folder me unhe dhoondh nahi sakti.", arrayList.isEmpty() ? "" : AbstractC6079mb1.e(" Saved: ", AbstractC6552oM.Q(arrayList, null, null, null, null, 63), "."), " Unka chehra save karne ke liye: '");
                                    sbN4.append(str3);
                                    sbN4.append(" ka chehra save karo' (wo saamne hon).");
                                    String string111 = sbN4.toString();
                                    i32.getClass();
                                    return new C0111Bb0(string111, "not_found", false);
                                }
                            }
                            e9.getClass();
                            i32.getClass();
                            return new C0111Bb0("User ka apna chehra abhi saved nahi hai, isliye folder me use dhoondh nahi sakti. Bolo: pehle 'mera chehra save karo' (1 minute, 5 views), phir ye kaam hoga.", "needs_input", false);
                        }
                        ExecutorC8203uX executorC8203uX5 = AbstractC5651l00.b;
                        C3526d31 c3526d34 = new C3526d31(context, null);
                        c2991b33 = c2991b32;
                        c2991b33.R = i32;
                        c2991b33.S = str6;
                        c2991b33.T = context;
                        c2991b33.U = e9;
                        c2991b33.V = c1404Nm2B;
                        c2991b33.W = null;
                        c2991b33.e0 = 3;
                        objH2 = AbstractC5030if3.h(executorC8203uX5, c3526d34, c2991b33);
                        xu5 = xu;
                        if (objH2 == xu5) {
                            return xu5;
                        }
                        str8 = str6;
                        e10 = e9;
                        list = (List) objH2;
                        if (list.isEmpty()) {
                            e10.getClass();
                            i32.getClass();
                            return new C0111Bb0("Gallery me koi photo folder nahi mila (ya photos padhne ki permission nahi hai). Kuch copy nahi kiya.", "not_found", false);
                        }
                        if (AbstractC8011tn2.o(str8)) {
                            e10.getClass();
                            String str2112 = "Kaunse folder se? User ne folder nahi bataya. Is phone pe photo folders: " + E8.a(e10, list) + ". User se poochho kaunsa, aur `folder` me uska naam ya path deke dobara call karo. Poori gallery (nayi photos) ke liye photos_of_person hai.";
                            i32.getClass();
                            return new C0111Bb0(str2112, "needs_input", false);
                        }
                        HashMap map12 = C3159bg0.a;
                        c2991b34 = c2991b33;
                        lowerCase = AbstractC5868ln2.X("file://", AbstractC5868ln2.s0(str8).toString().replace('\\', '/')).toLowerCase(Locale.ROOT);
                        it4 = C3159bg0.c.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                str12 = (String) it4.next();
                                it22 = it4;
                                i = 0;
                                if (AbstractC8011tn2.u(lowerCase, str12, false)) {
                                    lowerCase = AbstractC5868ln2.X(str12, lowerCase);
                                } else {
                                    it4 = it22;
                                }
                            } else {
                                i = 0;
                            }
                        }
                        char[] cArr4 = new char[1];
                        cArr4[i] = '/';
                        List listO4 = AbstractC0094Ax.o("\\s+", i, AbstractC5868ln2.s0(AbstractC5868ln2.t0(lowerCase, cArr4)).toString());
                        arrayList2 = new ArrayList();
                        while (r10.hasNext()) {
                            if (((String) obj).length() > 0) {
                                arrayList2.add(obj);
                            }
                        }
                        strQ = AbstractC6552oM.Q(arrayList2, " ", null, null, null, 62);
                        length = strQ.length();
                        c2310Wf0 = C2310Wf0.a;
                        if (length == 0) {
                            list2 = list;
                            xu2 = xu5;
                            str9 = str8;
                            c2310Wf1 = c2310Wf0;
                            interfaceC2622Zf0A = c2310Wf1;
                        } else {
                            arrayList3 = new ArrayList();
                            it5 = list.iterator();
                            while (it5.hasNext()) {
                                C2310Wf0 c2310Wf5 = c2310Wf0;
                                next8 = it5.next();
                                Iterator it218 = it5;
                                XU xu9 = xu5;
                                String str2113 = str8;
                                if (AbstractC8011tn2.n(AbstractC5868ln2.v0(((C2206Vf0) next8).c, '/'), strQ)) {
                                    arrayList3.add(next8);
                                }
                                c2310Wf0 = c2310Wf5;
                                it5 = it218;
                                str8 = str2113;
                                xu5 = xu9;
                            }
                            xu2 = xu5;
                            str9 = str8;
                            c2310Wf1 = c2310Wf0;
                            z2 = !arrayList3.isEmpty();
                            HashMap map13 = C3159bg0.a;
                            if (z2) {
                                interfaceC2622Zf0A = C3159bg0.a(arrayList3);
                            } else {
                                arrayList4 = new ArrayList();
                                while (r8.hasNext()) {
                                    if (AbstractC8011tn2.n(((C2206Vf0) obj2).b, strQ)) {
                                        arrayList4.add(obj2);
                                    }
                                }
                                if (!(!arrayList4.isEmpty())) {
                                    interfaceC2622Zf0A = C3159bg0.a(arrayList4);
                                } else {
                                    List listD6 = AbstractC5868ln2.d0(strQ, new char[]{' '}, 0, 6);
                                    arrayList5 = new ArrayList();
                                    while (r8.hasNext()) {
                                        if (!AbstractC8011tn2.o((String) obj3)) {
                                            arrayList5.add(obj3);
                                        }
                                    }
                                    arrayList6 = new ArrayList();
                                    while (r10.hasNext()) {
                                        if (!C3159bg0.b.contains((String) obj4)) {
                                            arrayList6.add(obj4);
                                        }
                                    }
                                    if (!arrayList6.isEmpty()) {
                                        arrayList5 = arrayList6;
                                    }
                                    it6 = arrayList5.iterator();
                                    while (true) {
                                        if (it6.hasNext()) {
                                            c2102Uf0 = (C2102Uf0) C3159bg0.a.get((String) it6.next());
                                            if (c2102Uf0 == null) {
                                                arrayList16 = new ArrayList();
                                                it19 = list.iterator();
                                                while (it19.hasNext()) {
                                                    next7 = it19.next();
                                                    Iterator it219 = it6;
                                                    Iterator it2110 = it19;
                                                    if (((Boolean) c2102Uf0.b.k((C2206Vf0) next7)).booleanValue()) {
                                                        arrayList16.add(next7);
                                                    }
                                                    it6 = it219;
                                                    it19 = it2110;
                                                }
                                                it20 = it6;
                                                if (arrayList16.isEmpty()) {
                                                    it21 = arrayList16.iterator();
                                                    do {
                                                        if (it21.hasNext()) {
                                                            next6 = it21.next();
                                                        } else {
                                                            next6 = null;
                                                        }
                                                        c2206Vf4 = (C2206Vf0) next6;
                                                        if (c2206Vf4 != null) {
                                                            interfaceC2622Zf0A = new C2414Xf0(c2206Vf4);
                                                        } else {
                                                            interfaceC2622Zf0A = C3159bg0.a(arrayList16);
                                                        }
                                                    } while (!AbstractC8011tn2.n(((C2206Vf0) next6).b, c2102Uf0.a));
                                                    c2206Vf4 = (C2206Vf0) next6;
                                                    if (c2206Vf4 != null) {
                                                        interfaceC2622Zf0A = new C2414Xf0(c2206Vf4);
                                                    } else {
                                                        interfaceC2622Zf0A = C3159bg0.a(arrayList16);
                                                    }
                                                } else {
                                                    it6 = it20;
                                                }
                                            }
                                        } else {
                                            arrayList7 = new ArrayList();
                                            it7 = list.iterator();
                                            while (it7.hasNext()) {
                                                next5 = it7.next();
                                                C2206Vf0 c2206Vf9 = (C2206Vf0) next5;
                                                StringBuilder sbI4 = AbstractC6079mb1.i(c2206Vf9.b, " ");
                                                sbI4.append(c2206Vf9.c);
                                                lowerCase2 = sbI4.toString().toLowerCase(Locale.ROOT);
                                                if (arrayList5.isEmpty()) {
                                                    it17 = it7;
                                                    arrayList7.add(next5);
                                                } else {
                                                    it16 = arrayList5.iterator();
                                                    while (true) {
                                                        if (it16.hasNext()) {
                                                            it17 = it7;
                                                            it18 = it16;
                                                            if (!AbstractC5868ln2.x(lowerCase2, (String) it16.next(), false)) {
                                                                it7 = it17;
                                                                it16 = it18;
                                                            }
                                                        } else {
                                                            it17 = it7;
                                                            arrayList7.add(next5);
                                                        }
                                                    }
                                                }
                                                it7 = it17;
                                            }
                                            if (!arrayList7.isEmpty()) {
                                                arrayList12 = new ArrayList();
                                                it13 = arrayList7.iterator();
                                                while (it13.hasNext()) {
                                                    next4 = it13.next();
                                                    c2206Vf2 = (C2206Vf0) next4;
                                                    if (arrayList5.isEmpty()) {
                                                        arrayList15 = arrayList7;
                                                        it15 = it13;
                                                        arrayList12.add(next4);
                                                    } else {
                                                        it14 = arrayList5.iterator();
                                                        while (true) {
                                                            if (it14.hasNext()) {
                                                                arrayList15 = arrayList7;
                                                                it15 = it13;
                                                                c2206Vf3 = c2206Vf2;
                                                                if (!AbstractC5868ln2.x(c2206Vf2.b.toLowerCase(Locale.ROOT), (String) it14.next(), false)) {
                                                                    arrayList7 = arrayList15;
                                                                    it13 = it15;
                                                                    c2206Vf2 = c2206Vf3;
                                                                }
                                                            } else {
                                                                arrayList15 = arrayList7;
                                                                it15 = it13;
                                                                arrayList12.add(next4);
                                                            }
                                                        }
                                                    }
                                                    arrayList7 = arrayList15;
                                                    it13 = it15;
                                                }
                                                arrayList13 = arrayList7;
                                                if (arrayList12.isEmpty()) {
                                                    arrayList14 = arrayList13;
                                                } else {
                                                    arrayList14 = arrayList12;
                                                }
                                                interfaceC2622Zf0A = C3159bg0.a(arrayList14);
                                            } else {
                                                arrayList8 = new ArrayList();
                                                it8 = list.iterator();
                                                while (it8.hasNext()) {
                                                    next2 = it8.next();
                                                    Iterator it2111 = it8;
                                                    List list15 = list;
                                                    List listD7 = AbstractC5868ln2.d0(((C2206Vf0) next2).b.toLowerCase(Locale.ROOT), new char[]{' ', '_', '-'}, 0, 6);
                                                    arrayList9 = new ArrayList(AbstractC7088qM.r(listD7, 10));
                                                    it9 = listD7.iterator();
                                                    while (it9.hasNext()) {
                                                        arrayList9.add(C3159bg0.b((String) it9.next()));
                                                    }
                                                    arrayList10 = new ArrayList();
                                                    it10 = arrayList5.iterator();
                                                    while (it10.hasNext()) {
                                                        next3 = it10.next();
                                                        ArrayList arrayList113 = arrayList5;
                                                        Iterator it2112 = it10;
                                                        if (((String) next3).length() >= 3) {
                                                            arrayList10.add(next3);
                                                        }
                                                        it10 = it2112;
                                                        arrayList5 = arrayList113;
                                                    }
                                                    ArrayList arrayList114 = arrayList5;
                                                    if (!(!arrayList10.isEmpty())) {
                                                        if (arrayList10.isEmpty()) {
                                                            arrayList8.add(next2);
                                                        }
                                                        it11 = arrayList10.iterator();
                                                        while (true) {
                                                            if (it11.hasNext()) {
                                                                arrayList8.add(next2);
                                                            }
                                                            str11 = (String) it11.next();
                                                            if (arrayList9.isEmpty()) {
                                                            }
                                                            it12 = arrayList9.iterator();
                                                            while (true) {
                                                                if (it12.hasNext()) {
                                                                }
                                                                arrayList11 = arrayList9;
                                                                if (AbstractC2894ag3.b((String) it12.next(), C3159bg0.b(str11))) {
                                                                }
                                                                arrayList9 = arrayList11;
                                                                break;
                                                                break;
                                                            }
                                                            arrayList9 = arrayList11;
                                                            break;
                                                            break;
                                                        }
                                                        break;
                                                    }
                                                    it8 = it2111;
                                                    list = list15;
                                                    arrayList5 = arrayList114;
                                                }
                                                list2 = list;
                                                if (!arrayList8.isEmpty()) {
                                                    interfaceC2622Zf0A = C3159bg0.a(arrayList8);
                                                } else {
                                                    interfaceC2622Zf0A = c2310Wf1;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            list2 = list;
                        }
                        if (interfaceC2622Zf0A instanceof C2414Xf0) {
                            if (interfaceC2622Zf0A instanceof C2518Yf0) {
                                List list16 = ((C2518Yf0) interfaceC2622Zf0A).a;
                                e10.getClass();
                                String strF11 = AbstractC6079mb1.f("'", str9, "' se ek se zyada folder milte hain: ", E8.a(e10, list16), ". Kaunsa? User se poochho aur poore naam ya path ke saath dobara call karo. Abhi kuch copy nahi kiya.");
                                i32.getClass();
                                return new C0111Bb0(strF11, "ambiguous", false);
                            }
                            str10 = str9;
                            if (interfaceC2622Zf0A.equals(c2310Wf1)) {
                                throw new C6288nN();
                            }
                            e10.getClass();
                            String strF12 = AbstractC6079mb1.f("'", str10, "' naam ka koi photo folder is phone pe nahi mila. Jo folders hain: ", E8.a(e10, list2), ". User se poochho kaunsa folder, phir usi naam/path ke saath dobara call karo. Abhi kuch copy nahi kiya.");
                            i32.getClass();
                            return new C0111Bb0(strF12, "not_found", false);
                        }
                        c2206Vf0 = ((C2414Xf0) interfaceC2622Zf0A).a;
                        if (c2206Vf0.d == 0) {
                            e10.getClass();
                            String str2114 = "'" + c2206Vf0.b + "' folder me koi photo hi nahi hai. Kuch copy nahi kiya.";
                            i32.getClass();
                            return new C0111Bb0(str2114, "nothing_to_do", false);
                        }
                        String str2115 = c1404Nm2B.a;
                        String str311118 = c1404Nm2B.b;
                        HashMap map14 = C3159bg0.a;
                        strP0 = AbstractC5868ln2.p0(40, AbstractC5868ln2.s0(Pattern.compile("[^A-Za-z0-9 _\\-]+").matcher(AbstractC5868ln2.s0(str311118).toString()).replaceAll("")).toString());
                        if (AbstractC8011tn2.o(strP0)) {
                            strP0 = "Person";
                        }
                        c3426cg0 = new C3426cg0(c2206Vf0, str2115, str311118, AbstractC6079mb1.e("Pictures/Maya/", strP0, "/"));
                        C6639og0 c6639og11 = C6639og0.a;
                        interfaceC4497gg0E = C6639og0.e(context, c3426cg0, Z80.t0);
                        File file6 = AbstractC3806e6.a;
                        AbstractC3806e6.c("FACE copy-folder start=" + interfaceC4497gg0E.getClass().getSimpleName() + " photos=" + c2206Vf0.d);
                        if (interfaceC4497gg0E instanceof C3694dg0) {
                            C5567kg0 c5567kg12 = ((C3694dg0) interfaceC4497gg0E).a;
                            C3426cg0 c3426cg7 = c5567kg12.a;
                            int i111118 = c5567kg12.b;
                            int i111119 = c5567kg12.c;
                            e10.getClass();
                            String str311119 = c3426cg7.a.b;
                            StringBuilder sb1110 = new StringBuilder("Ek folder scan pehle se chal raha hai (");
                            AbstractC0707Gu0.p(sb1110, c3426cg7.c, ", '", str311119, "': ");
                            sb1110.append(i111118);
                            sb1110.append("/");
                            sb1110.append(i111119);
                            sb1110.append(" ho gayi). Pehle use poora hone do, ya user 'rok do' bole to cancel hoga. Doosra abhi shuru NAHI kiya.");
                            String string112 = sb1110.toString();
                            i32.getClass();
                            return new C0111Bb0(string112, "needs_input", false);
                        }
                        jElapsedRealtime = SystemClock.elapsedRealtime() + 8000;
                        interfaceC5835lg0 = (InterfaceC5835lg0) C6639og0.c.O.getValue();
                        e11 = e10;
                        c1404Nm2 = c1404Nm2B;
                        c2991b31 = c2991b34;
                        c2206Vf1 = c2206Vf0;
                        c3426cg1 = c3426cg0;
                        z3 = interfaceC5835lg0 instanceof C5567kg0;
                        if (z3) {
                            break;
                        }
                        xu3 = xu2;
                        str13 = c3426cg1.d;
                        if (interfaceC5835lg0 instanceof C4765hg0) {
                            c4765hg0 = (C4765hg0) interfaceC5835lg0;
                            i2 = c4765hg0.c;
                            if (i2 <= 0) {
                                break;
                            }
                            i3 = c4765hg0.d;
                            if (i3 == 0) {
                                String str3111110 = c1404Nm2.b;
                                int i1111110 = c4765hg0.b;
                                e11.getClass();
                                StringBuilder sb1111 = new StringBuilder("'");
                                NK.i(i1111110, c2206Vf1.b, str7, " photos dekh li, ", sb1111);
                                sb1111.append(str3111110);
                                sb1111.append(" kisi me nahi mili. Kuch copy nahi hua. (Chehra chhota ya andhere me ho to nahi milta.)");
                                String string113 = sb1111.toString();
                                i32.getClass();
                                return new C0111Bb0(string113, "nothing_to_do", true);
                            }
                            str25 = str7;
                            str19 = c1404Nm2.b;
                            i4 = c4765hg0.b;
                            MayaForegroundService mayaForegroundService8 = i32.b;
                            String str3111111 = c1404Nm2.a;
                            c2991b31.R = i32;
                            c2991b31.S = e11;
                            c2991b31.T = str19;
                            c2991b31.U = c2206Vf1;
                            c2991b31.V = str13;
                            c2991b31.W = null;
                            c2991b31.Y = 1;
                            c2991b31.Z = i4;
                            c2991b31.a0 = i2;
                            c2991b31.b0 = i3;
                            c2991b31.e0 = 5;
                            GD0 gd12 = MayaForegroundService.T5;
                            objT3 = mayaForegroundService8.t3(str3111111, str13, c2991b31);
                            if (objT3 == xu3) {
                                return xu3;
                            }
                            str20 = str13;
                            e12 = e11;
                            i5 = i3;
                            objH2 = objT3;
                            c2206Vf5 = c2206Vf1;
                            i6 = i4;
                            i7 = 1;
                            i34 = i32;
                            if (i7 != 0) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            zBooleanValue = ((Boolean) objH2).booleanValue();
                            e12.getClass();
                            String strV18 = AbstractC5868ln2.v0(str20, '/');
                            if (zBooleanValue) {
                                str21 = " — album screen pe khul gaya.";
                            } else {
                                str21 = " — screen nahi khul payi; user Maya app me Settings → Advanced → Faces → Photos me dekh sakta hai.";
                            }
                            StringBuilder sb1112 = new StringBuilder("'");
                            NK.i(i6, c2206Vf5.b, str25, str24, sb1112);
                            NK.i(i2, str19, " ", " photos me mili, ", sb1112);
                            NK.i(i5, strV18, " me ab ", " photos hain", sb1112);
                            sb1112.append(str21);
                            return g(i34, z4, sb1112.toString());
                        }
                        str14 = str7;
                        if (interfaceC5835lg0 instanceof C5032ig0) {
                            String str3111112 = c1404Nm2.b;
                            C5032ig0 c5032ig6 = (C5032ig0) interfaceC5835lg0;
                            int i1111111 = c5032ig6.c;
                            int i1111112 = c5032ig6.d;
                            int i1111113 = c5032ig6.e;
                            int i1111114 = c5032ig6.f;
                            int i1111115 = c5032ig6.b;
                            e11.getClass();
                            String strB7 = E8.b(i1111115);
                            String strV19 = AbstractC5868ln2.v0(str13, '/');
                            StringBuilder sb1113 = new StringBuilder("'");
                            AbstractC0707Gu0.p(sb1113, c2206Vf1.b, "' ka scan beech me ruk gaya (", strB7, "): ");
                            AbstractC0094Ax.x(sb1113, i1111112, str23, i1111111, " photos dekhi, ");
                            NK.i(i1111113, str3111112, " ", str22, sb1113);
                            sb1113.append(strV19);
                            sb1113.append(" me ");
                            sb1113.append(i1111114);
                            sb1113.append(" photos hain. Baaki abhi NAHI dekhi ja rahi — user ko sach batao; dobara bole to wahin se aage chalega.");
                            String string114 = sb1113.toString();
                            i32.getClass();
                            return new C0111Bb0(string114, "error", false);
                        }
                        str15 = str22;
                        str16 = str23;
                        if (z3) {
                            String str3111113 = c1404Nm2.b;
                            int i21116 = c2206Vf1.d;
                            e11.getClass();
                            return g(i32, true, E8.c(str3111113, c2206Vf1, i21116, str13));
                        }
                        C6639og0 c6639og12 = C6639og0.a;
                        str17 = str15;
                        C6639og0.e(context, c3426cg1, new C11(i32.b, 5));
                        c5567kg0 = (C5567kg0) interfaceC5835lg0;
                        if (c5567kg0.e > 0) {
                            String str3111114 = c1404Nm2.b;
                            int i21117 = c5567kg0.c;
                            e11.getClass();
                            return new C0111Bb0(E8.c(str3111114, c2206Vf1, i21117, str13), null, true);
                        }
                        mayaForegroundService = i32.b;
                        str18 = c1404Nm2.a;
                        c2991b31.R = i32;
                        c2991b31.S = e11;
                        c2991b31.T = c1404Nm2;
                        c2991b31.U = c2206Vf1;
                        c2991b31.V = interfaceC5835lg0;
                        c2991b31.W = str13;
                        c2991b31.e0 = 6;
                        GD0 gd13 = MayaForegroundService.T5;
                        if (mayaForegroundService.t3(str18, str13, c2991b31) == xu3) {
                            return xu3;
                        }
                        i33 = i32;
                        String str3111115 = c1404Nm2.b;
                        C5567kg0 c5567kg13 = (C5567kg0) interfaceC5835lg0;
                        int i21118 = c5567kg13.b;
                        int i21119 = c5567kg13.c;
                        int i211110 = c5567kg13.d;
                        int i211111 = c5567kg13.e;
                        e11.getClass();
                        String strV110 = AbstractC5868ln2.v0(str13, '/');
                        i8 = i21119 - i21118;
                        if (i8 < 0) {
                            i9 = 0;
                        } else {
                            i9 = i8;
                        }
                        StringBuilder sb1114 = new StringBuilder("'");
                        NK.i(i21119, c2206Vf1.b, str14, str16, sb1114);
                        AbstractC0094Ax.s(i21118, str24, str3111115, " ", sb1114);
                        AbstractC0094Ax.x(sb1114, i211110, str17, i211111, " photos ");
                        NK.i(i9, strV110, " me hain. Baaki ", " abhi check ho rahi hain (~", sb1114);
                        sb1114.append((i8 / 240) + 1);
                        sb1114.append(" min) — poora hone pe main khud bata dungi. Abhi tak ka album screen pe khul gaya.");
                        return g(i33, true, sb1114.toString());
                    }
                    c2991b32 = c2991b31;
                    xu = xu5;
                    str7 = "' ki ";
                    z = false;
                    c9561zb1.getClass();
                    if (z) {
                        it2 = C9561zb0.j.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                it3 = it2;
                                if (!AbstractC2894ag3.b(((C1404Nm2) next).c, "boss")) {
                                    it2 = it3;
                                }
                            } else {
                                next = null;
                            }
                        }
                        c1404Nm2B = (C1404Nm2) next;
                    } else {
                        c1404Nm2B = C9561zb0.b(str3);
                    }
                    if (c1404Nm2B == null) {
                        if (!z) {
                            c9561zb1.getClass();
                            if (!C9561zb0.j.isEmpty()) {
                                List list17 = C9561zb0.j;
                                arrayList = new ArrayList(AbstractC7088qM.r(list17, 10));
                                it = list17.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(((C1404Nm2) it.next()).b);
                                }
                                e9.getClass();
                                StringBuilder sbN5 = AbstractC0094Ax.n("'", str3, "' naam se koi chehra saved nahi hai, isliye folder me unhe dhoondh nahi sakti.", arrayList.isEmpty() ? "" : AbstractC6079mb1.e(" Saved: ", AbstractC6552oM.Q(arrayList, null, null, null, null, 63), "."), " Unka chehra save karne ke liye: '");
                                sbN5.append(str3);
                                sbN5.append(" ka chehra save karo' (wo saamne hon).");
                                String string115 = sbN5.toString();
                                i32.getClass();
                                return new C0111Bb0(string115, "not_found", false);
                            }
                        }
                        e9.getClass();
                        i32.getClass();
                        return new C0111Bb0("User ka apna chehra abhi saved nahi hai, isliye folder me use dhoondh nahi sakti. Bolo: pehle 'mera chehra save karo' (1 minute, 5 views), phir ye kaam hoga.", "needs_input", false);
                    }
                    ExecutorC8203uX executorC8203uX6 = AbstractC5651l00.b;
                    C3526d31 c3526d35 = new C3526d31(context, null);
                    c2991b33 = c2991b32;
                    c2991b33.R = i32;
                    c2991b33.S = str6;
                    c2991b33.T = context;
                    c2991b33.U = e9;
                    c2991b33.V = c1404Nm2B;
                    c2991b33.W = null;
                    c2991b33.e0 = 3;
                    objH2 = AbstractC5030if3.h(executorC8203uX6, c3526d35, c2991b33);
                    xu5 = xu;
                    if (objH2 == xu5) {
                        return xu5;
                    }
                    str8 = str6;
                    e10 = e9;
                    list = (List) objH2;
                    if (list.isEmpty()) {
                        e10.getClass();
                        i32.getClass();
                        return new C0111Bb0("Gallery me koi photo folder nahi mila (ya photos padhne ki permission nahi hai). Kuch copy nahi kiya.", "not_found", false);
                    }
                    if (AbstractC8011tn2.o(str8)) {
                        e10.getClass();
                        String str2116 = "Kaunse folder se? User ne folder nahi bataya. Is phone pe photo folders: " + E8.a(e10, list) + ". User se poochho kaunsa, aur `folder` me uska naam ya path deke dobara call karo. Poori gallery (nayi photos) ke liye photos_of_person hai.";
                        i32.getClass();
                        return new C0111Bb0(str2116, "needs_input", false);
                    }
                    HashMap map15 = C3159bg0.a;
                    c2991b34 = c2991b33;
                    lowerCase = AbstractC5868ln2.X("file://", AbstractC5868ln2.s0(str8).toString().replace('\\', '/')).toLowerCase(Locale.ROOT);
                    it4 = C3159bg0.c.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            str12 = (String) it4.next();
                            it22 = it4;
                            i = 0;
                            if (AbstractC8011tn2.u(lowerCase, str12, false)) {
                                lowerCase = AbstractC5868ln2.X(str12, lowerCase);
                            } else {
                                it4 = it22;
                            }
                        } else {
                            i = 0;
                        }
                    }
                    char[] cArr5 = new char[1];
                    cArr5[i] = '/';
                    List listO5 = AbstractC0094Ax.o("\\s+", i, AbstractC5868ln2.s0(AbstractC5868ln2.t0(lowerCase, cArr5)).toString());
                    arrayList2 = new ArrayList();
                    while (r10.hasNext()) {
                        if (((String) obj).length() > 0) {
                            arrayList2.add(obj);
                        }
                    }
                    strQ = AbstractC6552oM.Q(arrayList2, " ", null, null, null, 62);
                    length = strQ.length();
                    c2310Wf0 = C2310Wf0.a;
                    if (length == 0) {
                        list2 = list;
                        xu2 = xu5;
                        str9 = str8;
                        c2310Wf1 = c2310Wf0;
                        interfaceC2622Zf0A = c2310Wf1;
                    } else {
                        arrayList3 = new ArrayList();
                        it5 = list.iterator();
                        while (it5.hasNext()) {
                            C2310Wf0 c2310Wf6 = c2310Wf0;
                            next8 = it5.next();
                            Iterator it2113 = it5;
                            XU xu10 = xu5;
                            String str2117 = str8;
                            if (AbstractC8011tn2.n(AbstractC5868ln2.v0(((C2206Vf0) next8).c, '/'), strQ)) {
                                arrayList3.add(next8);
                            }
                            c2310Wf0 = c2310Wf6;
                            it5 = it2113;
                            str8 = str2117;
                            xu5 = xu10;
                        }
                        xu2 = xu5;
                        str9 = str8;
                        c2310Wf1 = c2310Wf0;
                        z2 = !arrayList3.isEmpty();
                        HashMap map16 = C3159bg0.a;
                        if (z2) {
                            interfaceC2622Zf0A = C3159bg0.a(arrayList3);
                        } else {
                            arrayList4 = new ArrayList();
                            while (r8.hasNext()) {
                                if (AbstractC8011tn2.n(((C2206Vf0) obj2).b, strQ)) {
                                    arrayList4.add(obj2);
                                }
                            }
                            if (!(!arrayList4.isEmpty())) {
                                interfaceC2622Zf0A = C3159bg0.a(arrayList4);
                            } else {
                                List listD8 = AbstractC5868ln2.d0(strQ, new char[]{' '}, 0, 6);
                                arrayList5 = new ArrayList();
                                while (r8.hasNext()) {
                                    if (!AbstractC8011tn2.o((String) obj3)) {
                                        arrayList5.add(obj3);
                                    }
                                }
                                arrayList6 = new ArrayList();
                                while (r10.hasNext()) {
                                    if (!C3159bg0.b.contains((String) obj4)) {
                                        arrayList6.add(obj4);
                                    }
                                }
                                if (!arrayList6.isEmpty()) {
                                    arrayList5 = arrayList6;
                                }
                                it6 = arrayList5.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        c2102Uf0 = (C2102Uf0) C3159bg0.a.get((String) it6.next());
                                        if (c2102Uf0 == null) {
                                            arrayList16 = new ArrayList();
                                            it19 = list.iterator();
                                            while (it19.hasNext()) {
                                                next7 = it19.next();
                                                Iterator it2114 = it6;
                                                Iterator it2115 = it19;
                                                if (((Boolean) c2102Uf0.b.k((C2206Vf0) next7)).booleanValue()) {
                                                    arrayList16.add(next7);
                                                }
                                                it6 = it2114;
                                                it19 = it2115;
                                            }
                                            it20 = it6;
                                            if (arrayList16.isEmpty()) {
                                                it21 = arrayList16.iterator();
                                                do {
                                                    if (it21.hasNext()) {
                                                        next6 = it21.next();
                                                    } else {
                                                        next6 = null;
                                                    }
                                                    c2206Vf4 = (C2206Vf0) next6;
                                                    if (c2206Vf4 != null) {
                                                        interfaceC2622Zf0A = new C2414Xf0(c2206Vf4);
                                                    } else {
                                                        interfaceC2622Zf0A = C3159bg0.a(arrayList16);
                                                    }
                                                } while (!AbstractC8011tn2.n(((C2206Vf0) next6).b, c2102Uf0.a));
                                                c2206Vf4 = (C2206Vf0) next6;
                                                if (c2206Vf4 != null) {
                                                    interfaceC2622Zf0A = new C2414Xf0(c2206Vf4);
                                                } else {
                                                    interfaceC2622Zf0A = C3159bg0.a(arrayList16);
                                                }
                                            } else {
                                                it6 = it20;
                                            }
                                        }
                                    } else {
                                        arrayList7 = new ArrayList();
                                        it7 = list.iterator();
                                        while (it7.hasNext()) {
                                            next5 = it7.next();
                                            C2206Vf0 c2206Vf10 = (C2206Vf0) next5;
                                            StringBuilder sbI5 = AbstractC6079mb1.i(c2206Vf10.b, " ");
                                            sbI5.append(c2206Vf10.c);
                                            lowerCase2 = sbI5.toString().toLowerCase(Locale.ROOT);
                                            if (arrayList5.isEmpty()) {
                                                it17 = it7;
                                                arrayList7.add(next5);
                                            } else {
                                                it16 = arrayList5.iterator();
                                                while (true) {
                                                    if (it16.hasNext()) {
                                                        it17 = it7;
                                                        it18 = it16;
                                                        if (!AbstractC5868ln2.x(lowerCase2, (String) it16.next(), false)) {
                                                            it7 = it17;
                                                            it16 = it18;
                                                        }
                                                    } else {
                                                        it17 = it7;
                                                        arrayList7.add(next5);
                                                    }
                                                }
                                            }
                                            it7 = it17;
                                        }
                                        if (!arrayList7.isEmpty()) {
                                            arrayList12 = new ArrayList();
                                            it13 = arrayList7.iterator();
                                            while (it13.hasNext()) {
                                                next4 = it13.next();
                                                c2206Vf2 = (C2206Vf0) next4;
                                                if (arrayList5.isEmpty()) {
                                                    arrayList15 = arrayList7;
                                                    it15 = it13;
                                                    arrayList12.add(next4);
                                                } else {
                                                    it14 = arrayList5.iterator();
                                                    while (true) {
                                                        if (it14.hasNext()) {
                                                            arrayList15 = arrayList7;
                                                            it15 = it13;
                                                            c2206Vf3 = c2206Vf2;
                                                            if (!AbstractC5868ln2.x(c2206Vf2.b.toLowerCase(Locale.ROOT), (String) it14.next(), false)) {
                                                                arrayList7 = arrayList15;
                                                                it13 = it15;
                                                                c2206Vf2 = c2206Vf3;
                                                            }
                                                        } else {
                                                            arrayList15 = arrayList7;
                                                            it15 = it13;
                                                            arrayList12.add(next4);
                                                        }
                                                    }
                                                }
                                                arrayList7 = arrayList15;
                                                it13 = it15;
                                            }
                                            arrayList13 = arrayList7;
                                            if (arrayList12.isEmpty()) {
                                                arrayList14 = arrayList13;
                                            } else {
                                                arrayList14 = arrayList12;
                                            }
                                            interfaceC2622Zf0A = C3159bg0.a(arrayList14);
                                        } else {
                                            arrayList8 = new ArrayList();
                                            it8 = list.iterator();
                                            while (it8.hasNext()) {
                                                next2 = it8.next();
                                                Iterator it2116 = it8;
                                                List list18 = list;
                                                List listD9 = AbstractC5868ln2.d0(((C2206Vf0) next2).b.toLowerCase(Locale.ROOT), new char[]{' ', '_', '-'}, 0, 6);
                                                arrayList9 = new ArrayList(AbstractC7088qM.r(listD9, 10));
                                                it9 = listD9.iterator();
                                                while (it9.hasNext()) {
                                                    arrayList9.add(C3159bg0.b((String) it9.next()));
                                                }
                                                arrayList10 = new ArrayList();
                                                it10 = arrayList5.iterator();
                                                while (it10.hasNext()) {
                                                    next3 = it10.next();
                                                    ArrayList arrayList115 = arrayList5;
                                                    Iterator it2117 = it10;
                                                    if (((String) next3).length() >= 3) {
                                                        arrayList10.add(next3);
                                                    }
                                                    it10 = it2117;
                                                    arrayList5 = arrayList115;
                                                }
                                                ArrayList arrayList116 = arrayList5;
                                                if (!(!arrayList10.isEmpty())) {
                                                    if (arrayList10.isEmpty()) {
                                                        arrayList8.add(next2);
                                                    }
                                                    it11 = arrayList10.iterator();
                                                    while (true) {
                                                        if (it11.hasNext()) {
                                                            arrayList8.add(next2);
                                                        }
                                                        str11 = (String) it11.next();
                                                        if (arrayList9.isEmpty()) {
                                                        }
                                                        it12 = arrayList9.iterator();
                                                        while (true) {
                                                            if (it12.hasNext()) {
                                                            }
                                                            arrayList11 = arrayList9;
                                                            if (AbstractC2894ag3.b((String) it12.next(), C3159bg0.b(str11))) {
                                                            }
                                                            arrayList9 = arrayList11;
                                                            break;
                                                            break;
                                                        }
                                                        arrayList9 = arrayList11;
                                                        break;
                                                        break;
                                                    }
                                                    break;
                                                }
                                                it8 = it2116;
                                                list = list18;
                                                arrayList5 = arrayList116;
                                            }
                                            list2 = list;
                                            if (!arrayList8.isEmpty()) {
                                                interfaceC2622Zf0A = C3159bg0.a(arrayList8);
                                            } else {
                                                interfaceC2622Zf0A = c2310Wf1;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        list2 = list;
                    }
                    if (interfaceC2622Zf0A instanceof C2414Xf0) {
                        if (interfaceC2622Zf0A instanceof C2518Yf0) {
                            List list19 = ((C2518Yf0) interfaceC2622Zf0A).a;
                            e10.getClass();
                            String strF13 = AbstractC6079mb1.f("'", str9, "' se ek se zyada folder milte hain: ", E8.a(e10, list19), ". Kaunsa? User se poochho aur poore naam ya path ke saath dobara call karo. Abhi kuch copy nahi kiya.");
                            i32.getClass();
                            return new C0111Bb0(strF13, "ambiguous", false);
                        }
                        str10 = str9;
                        if (interfaceC2622Zf0A.equals(c2310Wf1)) {
                            throw new C6288nN();
                        }
                        e10.getClass();
                        String strF14 = AbstractC6079mb1.f("'", str10, "' naam ka koi photo folder is phone pe nahi mila. Jo folders hain: ", E8.a(e10, list2), ". User se poochho kaunsa folder, phir usi naam/path ke saath dobara call karo. Abhi kuch copy nahi kiya.");
                        i32.getClass();
                        return new C0111Bb0(strF14, "not_found", false);
                    }
                    c2206Vf0 = ((C2414Xf0) interfaceC2622Zf0A).a;
                    if (c2206Vf0.d == 0) {
                        e10.getClass();
                        String str2118 = "'" + c2206Vf0.b + "' folder me koi photo hi nahi hai. Kuch copy nahi kiya.";
                        i32.getClass();
                        return new C0111Bb0(str2118, "nothing_to_do", false);
                    }
                    String str2119 = c1404Nm2B.a;
                    String str3111116 = c1404Nm2B.b;
                    HashMap map17 = C3159bg0.a;
                    strP0 = AbstractC5868ln2.p0(40, AbstractC5868ln2.s0(Pattern.compile("[^A-Za-z0-9 _\\-]+").matcher(AbstractC5868ln2.s0(str3111116).toString()).replaceAll("")).toString());
                    if (AbstractC8011tn2.o(strP0)) {
                        strP0 = "Person";
                    }
                    c3426cg0 = new C3426cg0(c2206Vf0, str2119, str3111116, AbstractC6079mb1.e("Pictures/Maya/", strP0, "/"));
                    C6639og0 c6639og13 = C6639og0.a;
                    interfaceC4497gg0E = C6639og0.e(context, c3426cg0, Z80.t0);
                    File file7 = AbstractC3806e6.a;
                    AbstractC3806e6.c("FACE copy-folder start=" + interfaceC4497gg0E.getClass().getSimpleName() + " photos=" + c2206Vf0.d);
                    if (interfaceC4497gg0E instanceof C3694dg0) {
                        C5567kg0 c5567kg14 = ((C3694dg0) interfaceC4497gg0E).a;
                        C3426cg0 c3426cg8 = c5567kg14.a;
                        int i1111116 = c5567kg14.b;
                        int i1111117 = c5567kg14.c;
                        e10.getClass();
                        String str3111117 = c3426cg8.a.b;
                        StringBuilder sb1115 = new StringBuilder("Ek folder scan pehle se chal raha hai (");
                        AbstractC0707Gu0.p(sb1115, c3426cg8.c, ", '", str3111117, "': ");
                        sb1115.append(i1111116);
                        sb1115.append("/");
                        sb1115.append(i1111117);
                        sb1115.append(" ho gayi). Pehle use poora hone do, ya user 'rok do' bole to cancel hoga. Doosra abhi shuru NAHI kiya.");
                        String string116 = sb1115.toString();
                        i32.getClass();
                        return new C0111Bb0(string116, "needs_input", false);
                    }
                    jElapsedRealtime = SystemClock.elapsedRealtime() + 8000;
                    interfaceC5835lg0 = (InterfaceC5835lg0) C6639og0.c.O.getValue();
                    e11 = e10;
                    c1404Nm2 = c1404Nm2B;
                    c2991b31 = c2991b34;
                    c2206Vf1 = c2206Vf0;
                    c3426cg1 = c3426cg0;
                    z3 = interfaceC5835lg0 instanceof C5567kg0;
                    if (z3) {
                        break;
                    }
                    xu3 = xu2;
                    str13 = c3426cg1.d;
                    if (interfaceC5835lg0 instanceof C4765hg0) {
                        c4765hg0 = (C4765hg0) interfaceC5835lg0;
                        i2 = c4765hg0.c;
                        if (i2 <= 0) {
                            break;
                        }
                        i3 = c4765hg0.d;
                        if (i3 == 0) {
                            String str3111118 = c1404Nm2.b;
                            int i1111118 = c4765hg0.b;
                            e11.getClass();
                            StringBuilder sb1116 = new StringBuilder("'");
                            NK.i(i1111118, c2206Vf1.b, str7, " photos dekh li, ", sb1116);
                            sb1116.append(str3111118);
                            sb1116.append(" kisi me nahi mili. Kuch copy nahi hua. (Chehra chhota ya andhere me ho to nahi milta.)");
                            String string117 = sb1116.toString();
                            i32.getClass();
                            return new C0111Bb0(string117, "nothing_to_do", true);
                        }
                        str25 = str7;
                        str19 = c1404Nm2.b;
                        i4 = c4765hg0.b;
                        MayaForegroundService mayaForegroundService9 = i32.b;
                        String str3111119 = c1404Nm2.a;
                        c2991b31.R = i32;
                        c2991b31.S = e11;
                        c2991b31.T = str19;
                        c2991b31.U = c2206Vf1;
                        c2991b31.V = str13;
                        c2991b31.W = null;
                        c2991b31.Y = 1;
                        c2991b31.Z = i4;
                        c2991b31.a0 = i2;
                        c2991b31.b0 = i3;
                        c2991b31.e0 = 5;
                        GD0 gd14 = MayaForegroundService.T5;
                        objT3 = mayaForegroundService9.t3(str3111119, str13, c2991b31);
                        if (objT3 == xu3) {
                            return xu3;
                        }
                        str20 = str13;
                        e12 = e11;
                        i5 = i3;
                        objH2 = objT3;
                        c2206Vf5 = c2206Vf1;
                        i6 = i4;
                        i7 = 1;
                        i34 = i32;
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        zBooleanValue = ((Boolean) objH2).booleanValue();
                        e12.getClass();
                        String strV111 = AbstractC5868ln2.v0(str20, '/');
                        if (zBooleanValue) {
                            str21 = " — album screen pe khul gaya.";
                        } else {
                            str21 = " — screen nahi khul payi; user Maya app me Settings → Advanced → Faces → Photos me dekh sakta hai.";
                        }
                        StringBuilder sb1117 = new StringBuilder("'");
                        NK.i(i6, c2206Vf5.b, str25, str24, sb1117);
                        NK.i(i2, str19, " ", " photos me mili, ", sb1117);
                        NK.i(i5, strV111, " me ab ", " photos hain", sb1117);
                        sb1117.append(str21);
                        return g(i34, z4, sb1117.toString());
                    }
                    str14 = str7;
                    if (interfaceC5835lg0 instanceof C5032ig0) {
                        String str31111110 = c1404Nm2.b;
                        C5032ig0 c5032ig7 = (C5032ig0) interfaceC5835lg0;
                        int i1111119 = c5032ig7.c;
                        int i11111110 = c5032ig7.d;
                        int i11111111 = c5032ig7.e;
                        int i11111112 = c5032ig7.f;
                        int i11111113 = c5032ig7.b;
                        e11.getClass();
                        String strB8 = E8.b(i11111113);
                        String strV112 = AbstractC5868ln2.v0(str13, '/');
                        StringBuilder sb1118 = new StringBuilder("'");
                        AbstractC0707Gu0.p(sb1118, c2206Vf1.b, "' ka scan beech me ruk gaya (", strB8, "): ");
                        AbstractC0094Ax.x(sb1118, i11111110, str23, i1111119, " photos dekhi, ");
                        NK.i(i11111111, str31111110, " ", str22, sb1118);
                        sb1118.append(strV112);
                        sb1118.append(" me ");
                        sb1118.append(i11111112);
                        sb1118.append(" photos hain. Baaki abhi NAHI dekhi ja rahi — user ko sach batao; dobara bole to wahin se aage chalega.");
                        String string118 = sb1118.toString();
                        i32.getClass();
                        return new C0111Bb0(string118, "error", false);
                    }
                    str15 = str22;
                    str16 = str23;
                    if (z3) {
                        String str31111111 = c1404Nm2.b;
                        int i211112 = c2206Vf1.d;
                        e11.getClass();
                        return g(i32, true, E8.c(str31111111, c2206Vf1, i211112, str13));
                    }
                    C6639og0 c6639og14 = C6639og0.a;
                    str17 = str15;
                    C6639og0.e(context, c3426cg1, new C11(i32.b, 5));
                    c5567kg0 = (C5567kg0) interfaceC5835lg0;
                    if (c5567kg0.e > 0) {
                        String str31111112 = c1404Nm2.b;
                        int i211113 = c5567kg0.c;
                        e11.getClass();
                        return new C0111Bb0(E8.c(str31111112, c2206Vf1, i211113, str13), null, true);
                    }
                    mayaForegroundService = i32.b;
                    str18 = c1404Nm2.a;
                    c2991b31.R = i32;
                    c2991b31.S = e11;
                    c2991b31.T = c1404Nm2;
                    c2991b31.U = c2206Vf1;
                    c2991b31.V = interfaceC5835lg0;
                    c2991b31.W = str13;
                    c2991b31.e0 = 6;
                    GD0 gd15 = MayaForegroundService.T5;
                    if (mayaForegroundService.t3(str18, str13, c2991b31) == xu3) {
                        return xu3;
                    }
                    i33 = i32;
                    String str31111113 = c1404Nm2.b;
                    C5567kg0 c5567kg15 = (C5567kg0) interfaceC5835lg0;
                    int i211114 = c5567kg15.b;
                    int i211115 = c5567kg15.c;
                    int i211116 = c5567kg15.d;
                    int i211117 = c5567kg15.e;
                    e11.getClass();
                    String strV113 = AbstractC5868ln2.v0(str13, '/');
                    i8 = i211115 - i211114;
                    if (i8 < 0) {
                        i9 = 0;
                    } else {
                        i9 = i8;
                    }
                    StringBuilder sb1119 = new StringBuilder("'");
                    NK.i(i211115, c2206Vf1.b, str14, str16, sb1119);
                    AbstractC0094Ax.s(i211114, str24, str31111113, " ", sb1119);
                    AbstractC0094Ax.x(sb1119, i211116, str17, i211117, " photos ");
                    NK.i(i9, strV113, " me hain. Baaki ", " abhi check ho rahi hain (~", sb1119);
                    sb1119.append((i8 / 240) + 1);
                    sb1119.append(" min) — poora hone pe main khud bata dungi. Abhi tak ka album screen pe khul gaya.");
                    return g(i33, true, sb1119.toString());
                }
                c2991b32 = c2991b31;
                xu = xu5;
                str7 = "' ki ";
                z = true;
                c9561zb1.getClass();
                if (z) {
                    it2 = C9561zb0.j.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            it3 = it2;
                            if (!AbstractC2894ag3.b(((C1404Nm2) next).c, "boss")) {
                                it2 = it3;
                            }
                        } else {
                            next = null;
                        }
                    }
                    c1404Nm2B = (C1404Nm2) next;
                } else {
                    c1404Nm2B = C9561zb0.b(str3);
                }
                if (c1404Nm2B == null) {
                    if (!z) {
                        c9561zb1.getClass();
                        if (!C9561zb0.j.isEmpty()) {
                            List list110 = C9561zb0.j;
                            arrayList = new ArrayList(AbstractC7088qM.r(list110, 10));
                            it = list110.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((C1404Nm2) it.next()).b);
                            }
                            e9.getClass();
                            StringBuilder sbN6 = AbstractC0094Ax.n("'", str3, "' naam se koi chehra saved nahi hai, isliye folder me unhe dhoondh nahi sakti.", arrayList.isEmpty() ? "" : AbstractC6079mb1.e(" Saved: ", AbstractC6552oM.Q(arrayList, null, null, null, null, 63), "."), " Unka chehra save karne ke liye: '");
                            sbN6.append(str3);
                            sbN6.append(" ka chehra save karo' (wo saamne hon).");
                            String string119 = sbN6.toString();
                            i32.getClass();
                            return new C0111Bb0(string119, "not_found", false);
                        }
                    }
                    e9.getClass();
                    i32.getClass();
                    return new C0111Bb0("User ka apna chehra abhi saved nahi hai, isliye folder me use dhoondh nahi sakti. Bolo: pehle 'mera chehra save karo' (1 minute, 5 views), phir ye kaam hoga.", "needs_input", false);
                }
                ExecutorC8203uX executorC8203uX7 = AbstractC5651l00.b;
                C3526d31 c3526d36 = new C3526d31(context, null);
                c2991b33 = c2991b32;
                c2991b33.R = i32;
                c2991b33.S = str6;
                c2991b33.T = context;
                c2991b33.U = e9;
                c2991b33.V = c1404Nm2B;
                c2991b33.W = null;
                c2991b33.e0 = 3;
                objH2 = AbstractC5030if3.h(executorC8203uX7, c3526d36, c2991b33);
                xu5 = xu;
                if (objH2 == xu5) {
                    return xu5;
                }
                str8 = str6;
                e10 = e9;
                list = (List) objH2;
                if (list.isEmpty()) {
                    e10.getClass();
                    i32.getClass();
                    return new C0111Bb0("Gallery me koi photo folder nahi mila (ya photos padhne ki permission nahi hai). Kuch copy nahi kiya.", "not_found", false);
                }
                if (AbstractC8011tn2.o(str8)) {
                    e10.getClass();
                    String str21110 = "Kaunse folder se? User ne folder nahi bataya. Is phone pe photo folders: " + E8.a(e10, list) + ". User se poochho kaunsa, aur `folder` me uska naam ya path deke dobara call karo. Poori gallery (nayi photos) ke liye photos_of_person hai.";
                    i32.getClass();
                    return new C0111Bb0(str21110, "needs_input", false);
                }
                HashMap map18 = C3159bg0.a;
                c2991b34 = c2991b33;
                lowerCase = AbstractC5868ln2.X("file://", AbstractC5868ln2.s0(str8).toString().replace('\\', '/')).toLowerCase(Locale.ROOT);
                it4 = C3159bg0.c.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        str12 = (String) it4.next();
                        it22 = it4;
                        i = 0;
                        if (AbstractC8011tn2.u(lowerCase, str12, false)) {
                            lowerCase = AbstractC5868ln2.X(str12, lowerCase);
                        } else {
                            it4 = it22;
                        }
                    } else {
                        i = 0;
                    }
                }
                char[] cArr6 = new char[1];
                cArr6[i] = '/';
                List listO6 = AbstractC0094Ax.o("\\s+", i, AbstractC5868ln2.s0(AbstractC5868ln2.t0(lowerCase, cArr6)).toString());
                arrayList2 = new ArrayList();
                while (r10.hasNext()) {
                    if (((String) obj).length() > 0) {
                        arrayList2.add(obj);
                    }
                }
                strQ = AbstractC6552oM.Q(arrayList2, " ", null, null, null, 62);
                length = strQ.length();
                c2310Wf0 = C2310Wf0.a;
                if (length == 0) {
                    list2 = list;
                    xu2 = xu5;
                    str9 = str8;
                    c2310Wf1 = c2310Wf0;
                    interfaceC2622Zf0A = c2310Wf1;
                } else {
                    arrayList3 = new ArrayList();
                    it5 = list.iterator();
                    while (it5.hasNext()) {
                        C2310Wf0 c2310Wf7 = c2310Wf0;
                        next8 = it5.next();
                        Iterator it2118 = it5;
                        XU xu11 = xu5;
                        String str21111 = str8;
                        if (AbstractC8011tn2.n(AbstractC5868ln2.v0(((C2206Vf0) next8).c, '/'), strQ)) {
                            arrayList3.add(next8);
                        }
                        c2310Wf0 = c2310Wf7;
                        it5 = it2118;
                        str8 = str21111;
                        xu5 = xu11;
                    }
                    xu2 = xu5;
                    str9 = str8;
                    c2310Wf1 = c2310Wf0;
                    z2 = !arrayList3.isEmpty();
                    HashMap map19 = C3159bg0.a;
                    if (z2) {
                        interfaceC2622Zf0A = C3159bg0.a(arrayList3);
                    } else {
                        arrayList4 = new ArrayList();
                        while (r8.hasNext()) {
                            if (AbstractC8011tn2.n(((C2206Vf0) obj2).b, strQ)) {
                                arrayList4.add(obj2);
                            }
                        }
                        if (!(!arrayList4.isEmpty())) {
                            interfaceC2622Zf0A = C3159bg0.a(arrayList4);
                        } else {
                            List listD10 = AbstractC5868ln2.d0(strQ, new char[]{' '}, 0, 6);
                            arrayList5 = new ArrayList();
                            while (r8.hasNext()) {
                                if (!AbstractC8011tn2.o((String) obj3)) {
                                    arrayList5.add(obj3);
                                }
                            }
                            arrayList6 = new ArrayList();
                            while (r10.hasNext()) {
                                if (!C3159bg0.b.contains((String) obj4)) {
                                    arrayList6.add(obj4);
                                }
                            }
                            if (!arrayList6.isEmpty()) {
                                arrayList5 = arrayList6;
                            }
                            it6 = arrayList5.iterator();
                            while (true) {
                                if (it6.hasNext()) {
                                    c2102Uf0 = (C2102Uf0) C3159bg0.a.get((String) it6.next());
                                    if (c2102Uf0 == null) {
                                        arrayList16 = new ArrayList();
                                        it19 = list.iterator();
                                        while (it19.hasNext()) {
                                            next7 = it19.next();
                                            Iterator it2119 = it6;
                                            Iterator it21110 = it19;
                                            if (((Boolean) c2102Uf0.b.k((C2206Vf0) next7)).booleanValue()) {
                                                arrayList16.add(next7);
                                            }
                                            it6 = it2119;
                                            it19 = it21110;
                                        }
                                        it20 = it6;
                                        if (arrayList16.isEmpty()) {
                                            it21 = arrayList16.iterator();
                                            do {
                                                if (it21.hasNext()) {
                                                    next6 = it21.next();
                                                } else {
                                                    next6 = null;
                                                }
                                                c2206Vf4 = (C2206Vf0) next6;
                                                if (c2206Vf4 != null) {
                                                    interfaceC2622Zf0A = new C2414Xf0(c2206Vf4);
                                                } else {
                                                    interfaceC2622Zf0A = C3159bg0.a(arrayList16);
                                                }
                                            } while (!AbstractC8011tn2.n(((C2206Vf0) next6).b, c2102Uf0.a));
                                            c2206Vf4 = (C2206Vf0) next6;
                                            if (c2206Vf4 != null) {
                                                interfaceC2622Zf0A = new C2414Xf0(c2206Vf4);
                                            } else {
                                                interfaceC2622Zf0A = C3159bg0.a(arrayList16);
                                            }
                                        } else {
                                            it6 = it20;
                                        }
                                    }
                                } else {
                                    arrayList7 = new ArrayList();
                                    it7 = list.iterator();
                                    while (it7.hasNext()) {
                                        next5 = it7.next();
                                        C2206Vf0 c2206Vf11 = (C2206Vf0) next5;
                                        StringBuilder sbI6 = AbstractC6079mb1.i(c2206Vf11.b, " ");
                                        sbI6.append(c2206Vf11.c);
                                        lowerCase2 = sbI6.toString().toLowerCase(Locale.ROOT);
                                        if (arrayList5.isEmpty()) {
                                            it17 = it7;
                                            arrayList7.add(next5);
                                        } else {
                                            it16 = arrayList5.iterator();
                                            while (true) {
                                                if (it16.hasNext()) {
                                                    it17 = it7;
                                                    it18 = it16;
                                                    if (!AbstractC5868ln2.x(lowerCase2, (String) it16.next(), false)) {
                                                        it7 = it17;
                                                        it16 = it18;
                                                    }
                                                } else {
                                                    it17 = it7;
                                                    arrayList7.add(next5);
                                                }
                                            }
                                        }
                                        it7 = it17;
                                    }
                                    if (!arrayList7.isEmpty()) {
                                        arrayList12 = new ArrayList();
                                        it13 = arrayList7.iterator();
                                        while (it13.hasNext()) {
                                            next4 = it13.next();
                                            c2206Vf2 = (C2206Vf0) next4;
                                            if (arrayList5.isEmpty()) {
                                                arrayList15 = arrayList7;
                                                it15 = it13;
                                                arrayList12.add(next4);
                                            } else {
                                                it14 = arrayList5.iterator();
                                                while (true) {
                                                    if (it14.hasNext()) {
                                                        arrayList15 = arrayList7;
                                                        it15 = it13;
                                                        c2206Vf3 = c2206Vf2;
                                                        if (!AbstractC5868ln2.x(c2206Vf2.b.toLowerCase(Locale.ROOT), (String) it14.next(), false)) {
                                                            arrayList7 = arrayList15;
                                                            it13 = it15;
                                                            c2206Vf2 = c2206Vf3;
                                                        }
                                                    } else {
                                                        arrayList15 = arrayList7;
                                                        it15 = it13;
                                                        arrayList12.add(next4);
                                                    }
                                                }
                                            }
                                            arrayList7 = arrayList15;
                                            it13 = it15;
                                        }
                                        arrayList13 = arrayList7;
                                        if (arrayList12.isEmpty()) {
                                            arrayList14 = arrayList13;
                                        } else {
                                            arrayList14 = arrayList12;
                                        }
                                        interfaceC2622Zf0A = C3159bg0.a(arrayList14);
                                    } else {
                                        arrayList8 = new ArrayList();
                                        it8 = list.iterator();
                                        while (it8.hasNext()) {
                                            next2 = it8.next();
                                            Iterator it21111 = it8;
                                            List list111 = list;
                                            List listD11 = AbstractC5868ln2.d0(((C2206Vf0) next2).b.toLowerCase(Locale.ROOT), new char[]{' ', '_', '-'}, 0, 6);
                                            arrayList9 = new ArrayList(AbstractC7088qM.r(listD11, 10));
                                            it9 = listD11.iterator();
                                            while (it9.hasNext()) {
                                                arrayList9.add(C3159bg0.b((String) it9.next()));
                                            }
                                            arrayList10 = new ArrayList();
                                            it10 = arrayList5.iterator();
                                            while (it10.hasNext()) {
                                                next3 = it10.next();
                                                ArrayList arrayList117 = arrayList5;
                                                Iterator it21112 = it10;
                                                if (((String) next3).length() >= 3) {
                                                    arrayList10.add(next3);
                                                }
                                                it10 = it21112;
                                                arrayList5 = arrayList117;
                                            }
                                            ArrayList arrayList118 = arrayList5;
                                            if (!(!arrayList10.isEmpty())) {
                                                if (arrayList10.isEmpty()) {
                                                    arrayList8.add(next2);
                                                }
                                                it11 = arrayList10.iterator();
                                                while (true) {
                                                    if (it11.hasNext()) {
                                                        arrayList8.add(next2);
                                                    }
                                                    str11 = (String) it11.next();
                                                    if (arrayList9.isEmpty()) {
                                                    }
                                                    it12 = arrayList9.iterator();
                                                    while (true) {
                                                        if (it12.hasNext()) {
                                                        }
                                                        arrayList11 = arrayList9;
                                                        if (AbstractC2894ag3.b((String) it12.next(), C3159bg0.b(str11))) {
                                                        }
                                                        arrayList9 = arrayList11;
                                                        break;
                                                        break;
                                                    }
                                                    arrayList9 = arrayList11;
                                                    break;
                                                    break;
                                                }
                                                break;
                                            }
                                            it8 = it21111;
                                            list = list111;
                                            arrayList5 = arrayList118;
                                        }
                                        list2 = list;
                                        if (!arrayList8.isEmpty()) {
                                            interfaceC2622Zf0A = C3159bg0.a(arrayList8);
                                        } else {
                                            interfaceC2622Zf0A = c2310Wf1;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    list2 = list;
                }
                if (interfaceC2622Zf0A instanceof C2414Xf0) {
                    if (interfaceC2622Zf0A instanceof C2518Yf0) {
                        List list112 = ((C2518Yf0) interfaceC2622Zf0A).a;
                        e10.getClass();
                        String strF15 = AbstractC6079mb1.f("'", str9, "' se ek se zyada folder milte hain: ", E8.a(e10, list112), ". Kaunsa? User se poochho aur poore naam ya path ke saath dobara call karo. Abhi kuch copy nahi kiya.");
                        i32.getClass();
                        return new C0111Bb0(strF15, "ambiguous", false);
                    }
                    str10 = str9;
                    if (interfaceC2622Zf0A.equals(c2310Wf1)) {
                        throw new C6288nN();
                    }
                    e10.getClass();
                    String strF16 = AbstractC6079mb1.f("'", str10, "' naam ka koi photo folder is phone pe nahi mila. Jo folders hain: ", E8.a(e10, list2), ". User se poochho kaunsa folder, phir usi naam/path ke saath dobara call karo. Abhi kuch copy nahi kiya.");
                    i32.getClass();
                    return new C0111Bb0(strF16, "not_found", false);
                }
                c2206Vf0 = ((C2414Xf0) interfaceC2622Zf0A).a;
                if (c2206Vf0.d == 0) {
                    e10.getClass();
                    String str21112 = "'" + c2206Vf0.b + "' folder me koi photo hi nahi hai. Kuch copy nahi kiya.";
                    i32.getClass();
                    return new C0111Bb0(str21112, "nothing_to_do", false);
                }
                String str21113 = c1404Nm2B.a;
                String str31111114 = c1404Nm2B.b;
                HashMap map110 = C3159bg0.a;
                strP0 = AbstractC5868ln2.p0(40, AbstractC5868ln2.s0(Pattern.compile("[^A-Za-z0-9 _\\-]+").matcher(AbstractC5868ln2.s0(str31111114).toString()).replaceAll("")).toString());
                if (AbstractC8011tn2.o(strP0)) {
                    strP0 = "Person";
                }
                c3426cg0 = new C3426cg0(c2206Vf0, str21113, str31111114, AbstractC6079mb1.e("Pictures/Maya/", strP0, "/"));
                C6639og0 c6639og15 = C6639og0.a;
                interfaceC4497gg0E = C6639og0.e(context, c3426cg0, Z80.t0);
                File file8 = AbstractC3806e6.a;
                AbstractC3806e6.c("FACE copy-folder start=" + interfaceC4497gg0E.getClass().getSimpleName() + " photos=" + c2206Vf0.d);
                if (interfaceC4497gg0E instanceof C3694dg0) {
                    C5567kg0 c5567kg16 = ((C3694dg0) interfaceC4497gg0E).a;
                    C3426cg0 c3426cg9 = c5567kg16.a;
                    int i11111114 = c5567kg16.b;
                    int i11111115 = c5567kg16.c;
                    e10.getClass();
                    String str31111115 = c3426cg9.a.b;
                    StringBuilder sb11110 = new StringBuilder("Ek folder scan pehle se chal raha hai (");
                    AbstractC0707Gu0.p(sb11110, c3426cg9.c, ", '", str31111115, "': ");
                    sb11110.append(i11111114);
                    sb11110.append("/");
                    sb11110.append(i11111115);
                    sb11110.append(" ho gayi). Pehle use poora hone do, ya user 'rok do' bole to cancel hoga. Doosra abhi shuru NAHI kiya.");
                    String string1110 = sb11110.toString();
                    i32.getClass();
                    return new C0111Bb0(string1110, "needs_input", false);
                }
                jElapsedRealtime = SystemClock.elapsedRealtime() + 8000;
                interfaceC5835lg0 = (InterfaceC5835lg0) C6639og0.c.O.getValue();
                e11 = e10;
                c1404Nm2 = c1404Nm2B;
                c2991b31 = c2991b34;
                c2206Vf1 = c2206Vf0;
                c3426cg1 = c3426cg0;
                z3 = interfaceC5835lg0 instanceof C5567kg0;
                if (z3) {
                    break;
                }
                xu3 = xu2;
                str13 = c3426cg1.d;
                if (interfaceC5835lg0 instanceof C4765hg0) {
                    c4765hg0 = (C4765hg0) interfaceC5835lg0;
                    i2 = c4765hg0.c;
                    if (i2 <= 0) {
                        break;
                    }
                    i3 = c4765hg0.d;
                    if (i3 == 0) {
                        String str31111116 = c1404Nm2.b;
                        int i11111116 = c4765hg0.b;
                        e11.getClass();
                        StringBuilder sb11111 = new StringBuilder("'");
                        NK.i(i11111116, c2206Vf1.b, str7, " photos dekh li, ", sb11111);
                        sb11111.append(str31111116);
                        sb11111.append(" kisi me nahi mili. Kuch copy nahi hua. (Chehra chhota ya andhere me ho to nahi milta.)");
                        String string1111 = sb11111.toString();
                        i32.getClass();
                        return new C0111Bb0(string1111, "nothing_to_do", true);
                    }
                    str25 = str7;
                    str19 = c1404Nm2.b;
                    i4 = c4765hg0.b;
                    MayaForegroundService mayaForegroundService10 = i32.b;
                    String str31111117 = c1404Nm2.a;
                    c2991b31.R = i32;
                    c2991b31.S = e11;
                    c2991b31.T = str19;
                    c2991b31.U = c2206Vf1;
                    c2991b31.V = str13;
                    c2991b31.W = null;
                    c2991b31.Y = 1;
                    c2991b31.Z = i4;
                    c2991b31.a0 = i2;
                    c2991b31.b0 = i3;
                    c2991b31.e0 = 5;
                    GD0 gd16 = MayaForegroundService.T5;
                    objT3 = mayaForegroundService10.t3(str31111117, str13, c2991b31);
                    if (objT3 == xu3) {
                        return xu3;
                    }
                    str20 = str13;
                    e12 = e11;
                    i5 = i3;
                    objH2 = objT3;
                    c2206Vf5 = c2206Vf1;
                    i6 = i4;
                    i7 = 1;
                    i34 = i32;
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    zBooleanValue = ((Boolean) objH2).booleanValue();
                    e12.getClass();
                    String strV114 = AbstractC5868ln2.v0(str20, '/');
                    if (zBooleanValue) {
                        str21 = " — album screen pe khul gaya.";
                    } else {
                        str21 = " — screen nahi khul payi; user Maya app me Settings → Advanced → Faces → Photos me dekh sakta hai.";
                    }
                    StringBuilder sb11112 = new StringBuilder("'");
                    NK.i(i6, c2206Vf5.b, str25, str24, sb11112);
                    NK.i(i2, str19, " ", " photos me mili, ", sb11112);
                    NK.i(i5, strV114, " me ab ", " photos hain", sb11112);
                    sb11112.append(str21);
                    return g(i34, z4, sb11112.toString());
                }
                str14 = str7;
                if (interfaceC5835lg0 instanceof C5032ig0) {
                    String str31111118 = c1404Nm2.b;
                    C5032ig0 c5032ig8 = (C5032ig0) interfaceC5835lg0;
                    int i11111117 = c5032ig8.c;
                    int i11111118 = c5032ig8.d;
                    int i11111119 = c5032ig8.e;
                    int i111111110 = c5032ig8.f;
                    int i111111111 = c5032ig8.b;
                    e11.getClass();
                    String strB9 = E8.b(i111111111);
                    String strV115 = AbstractC5868ln2.v0(str13, '/');
                    StringBuilder sb11113 = new StringBuilder("'");
                    AbstractC0707Gu0.p(sb11113, c2206Vf1.b, "' ka scan beech me ruk gaya (", strB9, "): ");
                    AbstractC0094Ax.x(sb11113, i11111118, str23, i11111117, " photos dekhi, ");
                    NK.i(i11111119, str31111118, " ", str22, sb11113);
                    sb11113.append(strV115);
                    sb11113.append(" me ");
                    sb11113.append(i111111110);
                    sb11113.append(" photos hain. Baaki abhi NAHI dekhi ja rahi — user ko sach batao; dobara bole to wahin se aage chalega.");
                    String string1112 = sb11113.toString();
                    i32.getClass();
                    return new C0111Bb0(string1112, "error", false);
                }
                str15 = str22;
                str16 = str23;
                if (z3) {
                    String str31111119 = c1404Nm2.b;
                    int i211118 = c2206Vf1.d;
                    e11.getClass();
                    return g(i32, true, E8.c(str31111119, c2206Vf1, i211118, str13));
                }
                C6639og0 c6639og16 = C6639og0.a;
                str17 = str15;
                C6639og0.e(context, c3426cg1, new C11(i32.b, 5));
                c5567kg0 = (C5567kg0) interfaceC5835lg0;
                if (c5567kg0.e > 0) {
                    String str311111110 = c1404Nm2.b;
                    int i211119 = c5567kg0.c;
                    e11.getClass();
                    return new C0111Bb0(E8.c(str311111110, c2206Vf1, i211119, str13), null, true);
                }
                mayaForegroundService = i32.b;
                str18 = c1404Nm2.a;
                c2991b31.R = i32;
                c2991b31.S = e11;
                c2991b31.T = c1404Nm2;
                c2991b31.U = c2206Vf1;
                c2991b31.V = interfaceC5835lg0;
                c2991b31.W = str13;
                c2991b31.e0 = 6;
                GD0 gd17 = MayaForegroundService.T5;
                if (mayaForegroundService.t3(str18, str13, c2991b31) == xu3) {
                    return xu3;
                }
                i33 = i32;
                String str311111111 = c1404Nm2.b;
                C5567kg0 c5567kg17 = (C5567kg0) interfaceC5835lg0;
                int i2111110 = c5567kg17.b;
                int i2111111 = c5567kg17.c;
                int i2111112 = c5567kg17.d;
                int i2111113 = c5567kg17.e;
                e11.getClass();
                String strV116 = AbstractC5868ln2.v0(str13, '/');
                i8 = i2111111 - i2111110;
                if (i8 < 0) {
                    i9 = 0;
                } else {
                    i9 = i8;
                }
                StringBuilder sb11114 = new StringBuilder("'");
                NK.i(i2111111, c2206Vf1.b, str14, str16, sb11114);
                AbstractC0094Ax.s(i2111110, str24, str311111111, " ", sb11114);
                AbstractC0094Ax.x(sb11114, i2111112, str17, i2111113, " photos ");
                NK.i(i9, strV116, " me hain. Baaki ", " abhi check ho rahi hain (~", sb11114);
                sb11114.append((i8 / 240) + 1);
                sb11114.append(" min) — poora hone pe main khud bata dungi. Abhi tak ka album screen pe khul gaya.");
                return g(i33, true, sb11114.toString());
            case 2:
                C9561zb0 c9561zb4 = (C9561zb0) c2991b31.W;
                E8 e15 = (E8) c2991b31.V;
                Context context3 = (Context) c2991b31.U;
                String str42 = (String) c2991b31.T;
                String str43 = (String) c2991b31.S;
                I31 i38 = c2991b31.R;
                Gg3.i(objH2);
                i32 = i38;
                str24 = " photos dekh li: ";
                str3 = str43;
                c9561zb1 = c9561zb4;
                str23 = " me se ";
                e9 = e15;
                str6 = str42;
                str22 = " me mili, ";
                context = context3;
                if (!((Boolean) objH2).booleanValue()) {
                    c9561zb1.getClass();
                    if (C9561zb0.b(str3) == null) {
                        LQ1 lq3 = AbstractC5269ja0.a;
                        c2991b32 = c2991b31;
                        xu = xu5;
                        str7 = "' ki ";
                        strD = UH0.d(UH0.a, 0L, 3);
                        if (strD == null) {
                            strD = "";
                        }
                        if (AbstractC5269ja0.a(str3, strD, MayaForegroundService.H6)) {
                        }
                        c9561zb1.getClass();
                        if (z) {
                            it2 = C9561zb0.j.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    it3 = it2;
                                    if (!AbstractC2894ag3.b(((C1404Nm2) next).c, "boss")) {
                                        it2 = it3;
                                    }
                                } else {
                                    next = null;
                                }
                            }
                            c1404Nm2B = (C1404Nm2) next;
                        } else {
                            c1404Nm2B = C9561zb0.b(str3);
                        }
                        if (c1404Nm2B == null) {
                            if (!z) {
                                c9561zb1.getClass();
                                if (!C9561zb0.j.isEmpty()) {
                                    List list113 = C9561zb0.j;
                                    arrayList = new ArrayList(AbstractC7088qM.r(list113, 10));
                                    it = list113.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(((C1404Nm2) it.next()).b);
                                    }
                                    e9.getClass();
                                    StringBuilder sbN7 = AbstractC0094Ax.n("'", str3, "' naam se koi chehra saved nahi hai, isliye folder me unhe dhoondh nahi sakti.", arrayList.isEmpty() ? "" : AbstractC6079mb1.e(" Saved: ", AbstractC6552oM.Q(arrayList, null, null, null, null, 63), "."), " Unka chehra save karne ke liye: '");
                                    sbN7.append(str3);
                                    sbN7.append(" ka chehra save karo' (wo saamne hon).");
                                    String string1113 = sbN7.toString();
                                    i32.getClass();
                                    return new C0111Bb0(string1113, "not_found", false);
                                }
                            }
                            e9.getClass();
                            i32.getClass();
                            return new C0111Bb0("User ka apna chehra abhi saved nahi hai, isliye folder me use dhoondh nahi sakti. Bolo: pehle 'mera chehra save karo' (1 minute, 5 views), phir ye kaam hoga.", "needs_input", false);
                        }
                        ExecutorC8203uX executorC8203uX8 = AbstractC5651l00.b;
                        C3526d31 c3526d37 = new C3526d31(context, null);
                        c2991b33 = c2991b32;
                        c2991b33.R = i32;
                        c2991b33.S = str6;
                        c2991b33.T = context;
                        c2991b33.U = e9;
                        c2991b33.V = c1404Nm2B;
                        c2991b33.W = null;
                        c2991b33.e0 = 3;
                        objH2 = AbstractC5030if3.h(executorC8203uX8, c3526d37, c2991b33);
                        xu5 = xu;
                        if (objH2 == xu5) {
                            return xu5;
                        }
                        str8 = str6;
                        e10 = e9;
                        list = (List) objH2;
                        if (list.isEmpty()) {
                            e10.getClass();
                            i32.getClass();
                            return new C0111Bb0("Gallery me koi photo folder nahi mila (ya photos padhne ki permission nahi hai). Kuch copy nahi kiya.", "not_found", false);
                        }
                        if (AbstractC8011tn2.o(str8)) {
                            e10.getClass();
                            String str21114 = "Kaunse folder se? User ne folder nahi bataya. Is phone pe photo folders: " + E8.a(e10, list) + ". User se poochho kaunsa, aur `folder` me uska naam ya path deke dobara call karo. Poori gallery (nayi photos) ke liye photos_of_person hai.";
                            i32.getClass();
                            return new C0111Bb0(str21114, "needs_input", false);
                        }
                        HashMap map111 = C3159bg0.a;
                        c2991b34 = c2991b33;
                        lowerCase = AbstractC5868ln2.X("file://", AbstractC5868ln2.s0(str8).toString().replace('\\', '/')).toLowerCase(Locale.ROOT);
                        it4 = C3159bg0.c.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                str12 = (String) it4.next();
                                it22 = it4;
                                i = 0;
                                if (AbstractC8011tn2.u(lowerCase, str12, false)) {
                                    lowerCase = AbstractC5868ln2.X(str12, lowerCase);
                                } else {
                                    it4 = it22;
                                }
                            } else {
                                i = 0;
                            }
                        }
                        char[] cArr7 = new char[1];
                        cArr7[i] = '/';
                        List listO7 = AbstractC0094Ax.o("\\s+", i, AbstractC5868ln2.s0(AbstractC5868ln2.t0(lowerCase, cArr7)).toString());
                        arrayList2 = new ArrayList();
                        while (r10.hasNext()) {
                            if (((String) obj).length() > 0) {
                                arrayList2.add(obj);
                            }
                        }
                        strQ = AbstractC6552oM.Q(arrayList2, " ", null, null, null, 62);
                        length = strQ.length();
                        c2310Wf0 = C2310Wf0.a;
                        if (length == 0) {
                            list2 = list;
                            xu2 = xu5;
                            str9 = str8;
                            c2310Wf1 = c2310Wf0;
                            interfaceC2622Zf0A = c2310Wf1;
                        } else {
                            arrayList3 = new ArrayList();
                            it5 = list.iterator();
                            while (it5.hasNext()) {
                                C2310Wf0 c2310Wf8 = c2310Wf0;
                                next8 = it5.next();
                                Iterator it21113 = it5;
                                XU xu12 = xu5;
                                String str21115 = str8;
                                if (AbstractC8011tn2.n(AbstractC5868ln2.v0(((C2206Vf0) next8).c, '/'), strQ)) {
                                    arrayList3.add(next8);
                                }
                                c2310Wf0 = c2310Wf8;
                                it5 = it21113;
                                str8 = str21115;
                                xu5 = xu12;
                            }
                            xu2 = xu5;
                            str9 = str8;
                            c2310Wf1 = c2310Wf0;
                            z2 = !arrayList3.isEmpty();
                            HashMap map112 = C3159bg0.a;
                            if (z2) {
                                interfaceC2622Zf0A = C3159bg0.a(arrayList3);
                            } else {
                                arrayList4 = new ArrayList();
                                while (r8.hasNext()) {
                                    if (AbstractC8011tn2.n(((C2206Vf0) obj2).b, strQ)) {
                                        arrayList4.add(obj2);
                                    }
                                }
                                if (!(!arrayList4.isEmpty())) {
                                    interfaceC2622Zf0A = C3159bg0.a(arrayList4);
                                } else {
                                    List listD12 = AbstractC5868ln2.d0(strQ, new char[]{' '}, 0, 6);
                                    arrayList5 = new ArrayList();
                                    while (r8.hasNext()) {
                                        if (!AbstractC8011tn2.o((String) obj3)) {
                                            arrayList5.add(obj3);
                                        }
                                    }
                                    arrayList6 = new ArrayList();
                                    while (r10.hasNext()) {
                                        if (!C3159bg0.b.contains((String) obj4)) {
                                            arrayList6.add(obj4);
                                        }
                                    }
                                    if (!arrayList6.isEmpty()) {
                                        arrayList5 = arrayList6;
                                    }
                                    it6 = arrayList5.iterator();
                                    while (true) {
                                        if (it6.hasNext()) {
                                            c2102Uf0 = (C2102Uf0) C3159bg0.a.get((String) it6.next());
                                            if (c2102Uf0 == null) {
                                                arrayList16 = new ArrayList();
                                                it19 = list.iterator();
                                                while (it19.hasNext()) {
                                                    next7 = it19.next();
                                                    Iterator it21114 = it6;
                                                    Iterator it21115 = it19;
                                                    if (((Boolean) c2102Uf0.b.k((C2206Vf0) next7)).booleanValue()) {
                                                        arrayList16.add(next7);
                                                    }
                                                    it6 = it21114;
                                                    it19 = it21115;
                                                }
                                                it20 = it6;
                                                if (arrayList16.isEmpty()) {
                                                    it21 = arrayList16.iterator();
                                                    do {
                                                        if (it21.hasNext()) {
                                                            next6 = it21.next();
                                                        } else {
                                                            next6 = null;
                                                        }
                                                        c2206Vf4 = (C2206Vf0) next6;
                                                        if (c2206Vf4 != null) {
                                                            interfaceC2622Zf0A = new C2414Xf0(c2206Vf4);
                                                        } else {
                                                            interfaceC2622Zf0A = C3159bg0.a(arrayList16);
                                                        }
                                                    } while (!AbstractC8011tn2.n(((C2206Vf0) next6).b, c2102Uf0.a));
                                                    c2206Vf4 = (C2206Vf0) next6;
                                                    if (c2206Vf4 != null) {
                                                        interfaceC2622Zf0A = new C2414Xf0(c2206Vf4);
                                                    } else {
                                                        interfaceC2622Zf0A = C3159bg0.a(arrayList16);
                                                    }
                                                } else {
                                                    it6 = it20;
                                                }
                                            }
                                        } else {
                                            arrayList7 = new ArrayList();
                                            it7 = list.iterator();
                                            while (it7.hasNext()) {
                                                next5 = it7.next();
                                                C2206Vf0 c2206Vf12 = (C2206Vf0) next5;
                                                StringBuilder sbI7 = AbstractC6079mb1.i(c2206Vf12.b, " ");
                                                sbI7.append(c2206Vf12.c);
                                                lowerCase2 = sbI7.toString().toLowerCase(Locale.ROOT);
                                                if (arrayList5.isEmpty()) {
                                                    it17 = it7;
                                                    arrayList7.add(next5);
                                                } else {
                                                    it16 = arrayList5.iterator();
                                                    while (true) {
                                                        if (it16.hasNext()) {
                                                            it17 = it7;
                                                            it18 = it16;
                                                            if (!AbstractC5868ln2.x(lowerCase2, (String) it16.next(), false)) {
                                                                it7 = it17;
                                                                it16 = it18;
                                                            }
                                                        } else {
                                                            it17 = it7;
                                                            arrayList7.add(next5);
                                                        }
                                                    }
                                                }
                                                it7 = it17;
                                            }
                                            if (!arrayList7.isEmpty()) {
                                                arrayList12 = new ArrayList();
                                                it13 = arrayList7.iterator();
                                                while (it13.hasNext()) {
                                                    next4 = it13.next();
                                                    c2206Vf2 = (C2206Vf0) next4;
                                                    if (arrayList5.isEmpty()) {
                                                        arrayList15 = arrayList7;
                                                        it15 = it13;
                                                        arrayList12.add(next4);
                                                    } else {
                                                        it14 = arrayList5.iterator();
                                                        while (true) {
                                                            if (it14.hasNext()) {
                                                                arrayList15 = arrayList7;
                                                                it15 = it13;
                                                                c2206Vf3 = c2206Vf2;
                                                                if (!AbstractC5868ln2.x(c2206Vf2.b.toLowerCase(Locale.ROOT), (String) it14.next(), false)) {
                                                                    arrayList7 = arrayList15;
                                                                    it13 = it15;
                                                                    c2206Vf2 = c2206Vf3;
                                                                }
                                                            } else {
                                                                arrayList15 = arrayList7;
                                                                it15 = it13;
                                                                arrayList12.add(next4);
                                                            }
                                                        }
                                                    }
                                                    arrayList7 = arrayList15;
                                                    it13 = it15;
                                                }
                                                arrayList13 = arrayList7;
                                                if (arrayList12.isEmpty()) {
                                                    arrayList14 = arrayList13;
                                                } else {
                                                    arrayList14 = arrayList12;
                                                }
                                                interfaceC2622Zf0A = C3159bg0.a(arrayList14);
                                            } else {
                                                arrayList8 = new ArrayList();
                                                it8 = list.iterator();
                                                while (it8.hasNext()) {
                                                    next2 = it8.next();
                                                    Iterator it21116 = it8;
                                                    List list114 = list;
                                                    List listD13 = AbstractC5868ln2.d0(((C2206Vf0) next2).b.toLowerCase(Locale.ROOT), new char[]{' ', '_', '-'}, 0, 6);
                                                    arrayList9 = new ArrayList(AbstractC7088qM.r(listD13, 10));
                                                    it9 = listD13.iterator();
                                                    while (it9.hasNext()) {
                                                        arrayList9.add(C3159bg0.b((String) it9.next()));
                                                    }
                                                    arrayList10 = new ArrayList();
                                                    it10 = arrayList5.iterator();
                                                    while (it10.hasNext()) {
                                                        next3 = it10.next();
                                                        ArrayList arrayList119 = arrayList5;
                                                        Iterator it21117 = it10;
                                                        if (((String) next3).length() >= 3) {
                                                            arrayList10.add(next3);
                                                        }
                                                        it10 = it21117;
                                                        arrayList5 = arrayList119;
                                                    }
                                                    ArrayList arrayList1110 = arrayList5;
                                                    if (!(!arrayList10.isEmpty())) {
                                                        if (arrayList10.isEmpty()) {
                                                            arrayList8.add(next2);
                                                        }
                                                        it11 = arrayList10.iterator();
                                                        while (true) {
                                                            if (it11.hasNext()) {
                                                                arrayList8.add(next2);
                                                            }
                                                            str11 = (String) it11.next();
                                                            if (arrayList9.isEmpty()) {
                                                            }
                                                            it12 = arrayList9.iterator();
                                                            while (true) {
                                                                if (it12.hasNext()) {
                                                                }
                                                                arrayList11 = arrayList9;
                                                                if (AbstractC2894ag3.b((String) it12.next(), C3159bg0.b(str11))) {
                                                                }
                                                                arrayList9 = arrayList11;
                                                                break;
                                                                break;
                                                            }
                                                            arrayList9 = arrayList11;
                                                            break;
                                                            break;
                                                        }
                                                        break;
                                                    }
                                                    it8 = it21116;
                                                    list = list114;
                                                    arrayList5 = arrayList1110;
                                                }
                                                list2 = list;
                                                if (!arrayList8.isEmpty()) {
                                                    interfaceC2622Zf0A = C3159bg0.a(arrayList8);
                                                } else {
                                                    interfaceC2622Zf0A = c2310Wf1;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            list2 = list;
                        }
                        if (interfaceC2622Zf0A instanceof C2414Xf0) {
                            if (interfaceC2622Zf0A instanceof C2518Yf0) {
                                List list115 = ((C2518Yf0) interfaceC2622Zf0A).a;
                                e10.getClass();
                                String strF17 = AbstractC6079mb1.f("'", str9, "' se ek se zyada folder milte hain: ", E8.a(e10, list115), ". Kaunsa? User se poochho aur poore naam ya path ke saath dobara call karo. Abhi kuch copy nahi kiya.");
                                i32.getClass();
                                return new C0111Bb0(strF17, "ambiguous", false);
                            }
                            str10 = str9;
                            if (interfaceC2622Zf0A.equals(c2310Wf1)) {
                                throw new C6288nN();
                            }
                            e10.getClass();
                            String strF18 = AbstractC6079mb1.f("'", str10, "' naam ka koi photo folder is phone pe nahi mila. Jo folders hain: ", E8.a(e10, list2), ". User se poochho kaunsa folder, phir usi naam/path ke saath dobara call karo. Abhi kuch copy nahi kiya.");
                            i32.getClass();
                            return new C0111Bb0(strF18, "not_found", false);
                        }
                        c2206Vf0 = ((C2414Xf0) interfaceC2622Zf0A).a;
                        if (c2206Vf0.d == 0) {
                            e10.getClass();
                            String str21116 = "'" + c2206Vf0.b + "' folder me koi photo hi nahi hai. Kuch copy nahi kiya.";
                            i32.getClass();
                            return new C0111Bb0(str21116, "nothing_to_do", false);
                        }
                        String str21117 = c1404Nm2B.a;
                        String str311111112 = c1404Nm2B.b;
                        HashMap map113 = C3159bg0.a;
                        strP0 = AbstractC5868ln2.p0(40, AbstractC5868ln2.s0(Pattern.compile("[^A-Za-z0-9 _\\-]+").matcher(AbstractC5868ln2.s0(str311111112).toString()).replaceAll("")).toString());
                        if (AbstractC8011tn2.o(strP0)) {
                            strP0 = "Person";
                        }
                        c3426cg0 = new C3426cg0(c2206Vf0, str21117, str311111112, AbstractC6079mb1.e("Pictures/Maya/", strP0, "/"));
                        C6639og0 c6639og17 = C6639og0.a;
                        interfaceC4497gg0E = C6639og0.e(context, c3426cg0, Z80.t0);
                        File file9 = AbstractC3806e6.a;
                        AbstractC3806e6.c("FACE copy-folder start=" + interfaceC4497gg0E.getClass().getSimpleName() + " photos=" + c2206Vf0.d);
                        if (interfaceC4497gg0E instanceof C3694dg0) {
                            C5567kg0 c5567kg18 = ((C3694dg0) interfaceC4497gg0E).a;
                            C3426cg0 c3426cg10 = c5567kg18.a;
                            int i111111112 = c5567kg18.b;
                            int i111111113 = c5567kg18.c;
                            e10.getClass();
                            String str311111113 = c3426cg10.a.b;
                            StringBuilder sb11115 = new StringBuilder("Ek folder scan pehle se chal raha hai (");
                            AbstractC0707Gu0.p(sb11115, c3426cg10.c, ", '", str311111113, "': ");
                            sb11115.append(i111111112);
                            sb11115.append("/");
                            sb11115.append(i111111113);
                            sb11115.append(" ho gayi). Pehle use poora hone do, ya user 'rok do' bole to cancel hoga. Doosra abhi shuru NAHI kiya.");
                            String string1114 = sb11115.toString();
                            i32.getClass();
                            return new C0111Bb0(string1114, "needs_input", false);
                        }
                        jElapsedRealtime = SystemClock.elapsedRealtime() + 8000;
                        interfaceC5835lg0 = (InterfaceC5835lg0) C6639og0.c.O.getValue();
                        e11 = e10;
                        c1404Nm2 = c1404Nm2B;
                        c2991b31 = c2991b34;
                        c2206Vf1 = c2206Vf0;
                        c3426cg1 = c3426cg0;
                        z3 = interfaceC5835lg0 instanceof C5567kg0;
                        if (z3) {
                            break;
                        }
                        xu3 = xu2;
                        str13 = c3426cg1.d;
                        if (interfaceC5835lg0 instanceof C4765hg0) {
                            c4765hg0 = (C4765hg0) interfaceC5835lg0;
                            i2 = c4765hg0.c;
                            if (i2 <= 0) {
                                break;
                            }
                            i3 = c4765hg0.d;
                            if (i3 == 0) {
                                String str311111114 = c1404Nm2.b;
                                int i111111114 = c4765hg0.b;
                                e11.getClass();
                                StringBuilder sb11116 = new StringBuilder("'");
                                NK.i(i111111114, c2206Vf1.b, str7, " photos dekh li, ", sb11116);
                                sb11116.append(str311111114);
                                sb11116.append(" kisi me nahi mili. Kuch copy nahi hua. (Chehra chhota ya andhere me ho to nahi milta.)");
                                String string1115 = sb11116.toString();
                                i32.getClass();
                                return new C0111Bb0(string1115, "nothing_to_do", true);
                            }
                            str25 = str7;
                            str19 = c1404Nm2.b;
                            i4 = c4765hg0.b;
                            MayaForegroundService mayaForegroundService11 = i32.b;
                            String str311111115 = c1404Nm2.a;
                            c2991b31.R = i32;
                            c2991b31.S = e11;
                            c2991b31.T = str19;
                            c2991b31.U = c2206Vf1;
                            c2991b31.V = str13;
                            c2991b31.W = null;
                            c2991b31.Y = 1;
                            c2991b31.Z = i4;
                            c2991b31.a0 = i2;
                            c2991b31.b0 = i3;
                            c2991b31.e0 = 5;
                            GD0 gd18 = MayaForegroundService.T5;
                            objT3 = mayaForegroundService11.t3(str311111115, str13, c2991b31);
                            if (objT3 == xu3) {
                                return xu3;
                            }
                            str20 = str13;
                            e12 = e11;
                            i5 = i3;
                            objH2 = objT3;
                            c2206Vf5 = c2206Vf1;
                            i6 = i4;
                            i7 = 1;
                            i34 = i32;
                            if (i7 != 0) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            zBooleanValue = ((Boolean) objH2).booleanValue();
                            e12.getClass();
                            String strV117 = AbstractC5868ln2.v0(str20, '/');
                            if (zBooleanValue) {
                                str21 = " — album screen pe khul gaya.";
                            } else {
                                str21 = " — screen nahi khul payi; user Maya app me Settings → Advanced → Faces → Photos me dekh sakta hai.";
                            }
                            StringBuilder sb11117 = new StringBuilder("'");
                            NK.i(i6, c2206Vf5.b, str25, str24, sb11117);
                            NK.i(i2, str19, " ", " photos me mili, ", sb11117);
                            NK.i(i5, strV117, " me ab ", " photos hain", sb11117);
                            sb11117.append(str21);
                            return g(i34, z4, sb11117.toString());
                        }
                        str14 = str7;
                        if (interfaceC5835lg0 instanceof C5032ig0) {
                            String str311111116 = c1404Nm2.b;
                            C5032ig0 c5032ig9 = (C5032ig0) interfaceC5835lg0;
                            int i111111115 = c5032ig9.c;
                            int i111111116 = c5032ig9.d;
                            int i111111117 = c5032ig9.e;
                            int i111111118 = c5032ig9.f;
                            int i111111119 = c5032ig9.b;
                            e11.getClass();
                            String strB10 = E8.b(i111111119);
                            String strV118 = AbstractC5868ln2.v0(str13, '/');
                            StringBuilder sb11118 = new StringBuilder("'");
                            AbstractC0707Gu0.p(sb11118, c2206Vf1.b, "' ka scan beech me ruk gaya (", strB10, "): ");
                            AbstractC0094Ax.x(sb11118, i111111116, str23, i111111115, " photos dekhi, ");
                            NK.i(i111111117, str311111116, " ", str22, sb11118);
                            sb11118.append(strV118);
                            sb11118.append(" me ");
                            sb11118.append(i111111118);
                            sb11118.append(" photos hain. Baaki abhi NAHI dekhi ja rahi — user ko sach batao; dobara bole to wahin se aage chalega.");
                            String string1116 = sb11118.toString();
                            i32.getClass();
                            return new C0111Bb0(string1116, "error", false);
                        }
                        str15 = str22;
                        str16 = str23;
                        if (z3) {
                            String str311111117 = c1404Nm2.b;
                            int i2111114 = c2206Vf1.d;
                            e11.getClass();
                            return g(i32, true, E8.c(str311111117, c2206Vf1, i2111114, str13));
                        }
                        C6639og0 c6639og18 = C6639og0.a;
                        str17 = str15;
                        C6639og0.e(context, c3426cg1, new C11(i32.b, 5));
                        c5567kg0 = (C5567kg0) interfaceC5835lg0;
                        if (c5567kg0.e > 0) {
                            String str311111118 = c1404Nm2.b;
                            int i2111115 = c5567kg0.c;
                            e11.getClass();
                            return new C0111Bb0(E8.c(str311111118, c2206Vf1, i2111115, str13), null, true);
                        }
                        mayaForegroundService = i32.b;
                        str18 = c1404Nm2.a;
                        c2991b31.R = i32;
                        c2991b31.S = e11;
                        c2991b31.T = c1404Nm2;
                        c2991b31.U = c2206Vf1;
                        c2991b31.V = interfaceC5835lg0;
                        c2991b31.W = str13;
                        c2991b31.e0 = 6;
                        GD0 gd19 = MayaForegroundService.T5;
                        if (mayaForegroundService.t3(str18, str13, c2991b31) == xu3) {
                            return xu3;
                        }
                        i33 = i32;
                        String str311111119 = c1404Nm2.b;
                        C5567kg0 c5567kg19 = (C5567kg0) interfaceC5835lg0;
                        int i2111116 = c5567kg19.b;
                        int i2111117 = c5567kg19.c;
                        int i2111118 = c5567kg19.d;
                        int i2111119 = c5567kg19.e;
                        e11.getClass();
                        String strV119 = AbstractC5868ln2.v0(str13, '/');
                        i8 = i2111117 - i2111116;
                        if (i8 < 0) {
                            i9 = 0;
                        } else {
                            i9 = i8;
                        }
                        StringBuilder sb11119 = new StringBuilder("'");
                        NK.i(i2111117, c2206Vf1.b, str14, str16, sb11119);
                        AbstractC0094Ax.s(i2111116, str24, str311111119, " ", sb11119);
                        AbstractC0094Ax.x(sb11119, i2111118, str17, i2111119, " photos ");
                        NK.i(i9, strV119, " me hain. Baaki ", " abhi check ho rahi hain (~", sb11119);
                        sb11119.append((i8 / 240) + 1);
                        sb11119.append(" min) — poora hone pe main khud bata dungi. Abhi tak ka album screen pe khul gaya.");
                        return g(i33, true, sb11119.toString());
                    }
                    c2991b32 = c2991b31;
                    xu = xu5;
                    str7 = "' ki ";
                    z = false;
                    c9561zb1.getClass();
                    if (z) {
                        it2 = C9561zb0.j.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                it3 = it2;
                                if (!AbstractC2894ag3.b(((C1404Nm2) next).c, "boss")) {
                                    it2 = it3;
                                }
                            } else {
                                next = null;
                            }
                        }
                        c1404Nm2B = (C1404Nm2) next;
                    } else {
                        c1404Nm2B = C9561zb0.b(str3);
                    }
                    if (c1404Nm2B == null) {
                        if (!z) {
                            c9561zb1.getClass();
                            if (!C9561zb0.j.isEmpty()) {
                                List list116 = C9561zb0.j;
                                arrayList = new ArrayList(AbstractC7088qM.r(list116, 10));
                                it = list116.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(((C1404Nm2) it.next()).b);
                                }
                                e9.getClass();
                                StringBuilder sbN8 = AbstractC0094Ax.n("'", str3, "' naam se koi chehra saved nahi hai, isliye folder me unhe dhoondh nahi sakti.", arrayList.isEmpty() ? "" : AbstractC6079mb1.e(" Saved: ", AbstractC6552oM.Q(arrayList, null, null, null, null, 63), "."), " Unka chehra save karne ke liye: '");
                                sbN8.append(str3);
                                sbN8.append(" ka chehra save karo' (wo saamne hon).");
                                String string1117 = sbN8.toString();
                                i32.getClass();
                                return new C0111Bb0(string1117, "not_found", false);
                            }
                        }
                        e9.getClass();
                        i32.getClass();
                        return new C0111Bb0("User ka apna chehra abhi saved nahi hai, isliye folder me use dhoondh nahi sakti. Bolo: pehle 'mera chehra save karo' (1 minute, 5 views), phir ye kaam hoga.", "needs_input", false);
                    }
                    ExecutorC8203uX executorC8203uX9 = AbstractC5651l00.b;
                    C3526d31 c3526d38 = new C3526d31(context, null);
                    c2991b33 = c2991b32;
                    c2991b33.R = i32;
                    c2991b33.S = str6;
                    c2991b33.T = context;
                    c2991b33.U = e9;
                    c2991b33.V = c1404Nm2B;
                    c2991b33.W = null;
                    c2991b33.e0 = 3;
                    objH2 = AbstractC5030if3.h(executorC8203uX9, c3526d38, c2991b33);
                    xu5 = xu;
                    if (objH2 == xu5) {
                        return xu5;
                    }
                    str8 = str6;
                    e10 = e9;
                    list = (List) objH2;
                    if (list.isEmpty()) {
                        e10.getClass();
                        i32.getClass();
                        return new C0111Bb0("Gallery me koi photo folder nahi mila (ya photos padhne ki permission nahi hai). Kuch copy nahi kiya.", "not_found", false);
                    }
                    if (AbstractC8011tn2.o(str8)) {
                        e10.getClass();
                        String str21118 = "Kaunse folder se? User ne folder nahi bataya. Is phone pe photo folders: " + E8.a(e10, list) + ". User se poochho kaunsa, aur `folder` me uska naam ya path deke dobara call karo. Poori gallery (nayi photos) ke liye photos_of_person hai.";
                        i32.getClass();
                        return new C0111Bb0(str21118, "needs_input", false);
                    }
                    HashMap map114 = C3159bg0.a;
                    c2991b34 = c2991b33;
                    lowerCase = AbstractC5868ln2.X("file://", AbstractC5868ln2.s0(str8).toString().replace('\\', '/')).toLowerCase(Locale.ROOT);
                    it4 = C3159bg0.c.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            str12 = (String) it4.next();
                            it22 = it4;
                            i = 0;
                            if (AbstractC8011tn2.u(lowerCase, str12, false)) {
                                lowerCase = AbstractC5868ln2.X(str12, lowerCase);
                            } else {
                                it4 = it22;
                            }
                        } else {
                            i = 0;
                        }
                    }
                    char[] cArr8 = new char[1];
                    cArr8[i] = '/';
                    List listO8 = AbstractC0094Ax.o("\\s+", i, AbstractC5868ln2.s0(AbstractC5868ln2.t0(lowerCase, cArr8)).toString());
                    arrayList2 = new ArrayList();
                    while (r10.hasNext()) {
                        if (((String) obj).length() > 0) {
                            arrayList2.add(obj);
                        }
                    }
                    strQ = AbstractC6552oM.Q(arrayList2, " ", null, null, null, 62);
                    length = strQ.length();
                    c2310Wf0 = C2310Wf0.a;
                    if (length == 0) {
                        list2 = list;
                        xu2 = xu5;
                        str9 = str8;
                        c2310Wf1 = c2310Wf0;
                        interfaceC2622Zf0A = c2310Wf1;
                    } else {
                        arrayList3 = new ArrayList();
                        it5 = list.iterator();
                        while (it5.hasNext()) {
                            C2310Wf0 c2310Wf9 = c2310Wf0;
                            next8 = it5.next();
                            Iterator it21118 = it5;
                            XU xu13 = xu5;
                            String str21119 = str8;
                            if (AbstractC8011tn2.n(AbstractC5868ln2.v0(((C2206Vf0) next8).c, '/'), strQ)) {
                                arrayList3.add(next8);
                            }
                            c2310Wf0 = c2310Wf9;
                            it5 = it21118;
                            str8 = str21119;
                            xu5 = xu13;
                        }
                        xu2 = xu5;
                        str9 = str8;
                        c2310Wf1 = c2310Wf0;
                        z2 = !arrayList3.isEmpty();
                        HashMap map115 = C3159bg0.a;
                        if (z2) {
                            interfaceC2622Zf0A = C3159bg0.a(arrayList3);
                        } else {
                            arrayList4 = new ArrayList();
                            while (r8.hasNext()) {
                                if (AbstractC8011tn2.n(((C2206Vf0) obj2).b, strQ)) {
                                    arrayList4.add(obj2);
                                }
                            }
                            if (!(!arrayList4.isEmpty())) {
                                interfaceC2622Zf0A = C3159bg0.a(arrayList4);
                            } else {
                                List listD14 = AbstractC5868ln2.d0(strQ, new char[]{' '}, 0, 6);
                                arrayList5 = new ArrayList();
                                while (r8.hasNext()) {
                                    if (!AbstractC8011tn2.o((String) obj3)) {
                                        arrayList5.add(obj3);
                                    }
                                }
                                arrayList6 = new ArrayList();
                                while (r10.hasNext()) {
                                    if (!C3159bg0.b.contains((String) obj4)) {
                                        arrayList6.add(obj4);
                                    }
                                }
                                if (!arrayList6.isEmpty()) {
                                    arrayList5 = arrayList6;
                                }
                                it6 = arrayList5.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        c2102Uf0 = (C2102Uf0) C3159bg0.a.get((String) it6.next());
                                        if (c2102Uf0 == null) {
                                            arrayList16 = new ArrayList();
                                            it19 = list.iterator();
                                            while (it19.hasNext()) {
                                                next7 = it19.next();
                                                Iterator it21119 = it6;
                                                Iterator it211110 = it19;
                                                if (((Boolean) c2102Uf0.b.k((C2206Vf0) next7)).booleanValue()) {
                                                    arrayList16.add(next7);
                                                }
                                                it6 = it21119;
                                                it19 = it211110;
                                            }
                                            it20 = it6;
                                            if (arrayList16.isEmpty()) {
                                                it21 = arrayList16.iterator();
                                                do {
                                                    if (it21.hasNext()) {
                                                        next6 = it21.next();
                                                    } else {
                                                        next6 = null;
                                                    }
                                                    c2206Vf4 = (C2206Vf0) next6;
                                                    if (c2206Vf4 != null) {
                                                        interfaceC2622Zf0A = new C2414Xf0(c2206Vf4);
                                                    } else {
                                                        interfaceC2622Zf0A = C3159bg0.a(arrayList16);
                                                    }
                                                } while (!AbstractC8011tn2.n(((C2206Vf0) next6).b, c2102Uf0.a));
                                                c2206Vf4 = (C2206Vf0) next6;
                                                if (c2206Vf4 != null) {
                                                    interfaceC2622Zf0A = new C2414Xf0(c2206Vf4);
                                                } else {
                                                    interfaceC2622Zf0A = C3159bg0.a(arrayList16);
                                                }
                                            } else {
                                                it6 = it20;
                                            }
                                        }
                                    } else {
                                        arrayList7 = new ArrayList();
                                        it7 = list.iterator();
                                        while (it7.hasNext()) {
                                            next5 = it7.next();
                                            C2206Vf0 c2206Vf13 = (C2206Vf0) next5;
                                            StringBuilder sbI8 = AbstractC6079mb1.i(c2206Vf13.b, " ");
                                            sbI8.append(c2206Vf13.c);
                                            lowerCase2 = sbI8.toString().toLowerCase(Locale.ROOT);
                                            if (arrayList5.isEmpty()) {
                                                it17 = it7;
                                                arrayList7.add(next5);
                                            } else {
                                                it16 = arrayList5.iterator();
                                                while (true) {
                                                    if (it16.hasNext()) {
                                                        it17 = it7;
                                                        it18 = it16;
                                                        if (!AbstractC5868ln2.x(lowerCase2, (String) it16.next(), false)) {
                                                            it7 = it17;
                                                            it16 = it18;
                                                        }
                                                    } else {
                                                        it17 = it7;
                                                        arrayList7.add(next5);
                                                    }
                                                }
                                            }
                                            it7 = it17;
                                        }
                                        if (!arrayList7.isEmpty()) {
                                            arrayList12 = new ArrayList();
                                            it13 = arrayList7.iterator();
                                            while (it13.hasNext()) {
                                                next4 = it13.next();
                                                c2206Vf2 = (C2206Vf0) next4;
                                                if (arrayList5.isEmpty()) {
                                                    arrayList15 = arrayList7;
                                                    it15 = it13;
                                                    arrayList12.add(next4);
                                                } else {
                                                    it14 = arrayList5.iterator();
                                                    while (true) {
                                                        if (it14.hasNext()) {
                                                            arrayList15 = arrayList7;
                                                            it15 = it13;
                                                            c2206Vf3 = c2206Vf2;
                                                            if (!AbstractC5868ln2.x(c2206Vf2.b.toLowerCase(Locale.ROOT), (String) it14.next(), false)) {
                                                                arrayList7 = arrayList15;
                                                                it13 = it15;
                                                                c2206Vf2 = c2206Vf3;
                                                            }
                                                        } else {
                                                            arrayList15 = arrayList7;
                                                            it15 = it13;
                                                            arrayList12.add(next4);
                                                        }
                                                    }
                                                }
                                                arrayList7 = arrayList15;
                                                it13 = it15;
                                            }
                                            arrayList13 = arrayList7;
                                            if (arrayList12.isEmpty()) {
                                                arrayList14 = arrayList13;
                                            } else {
                                                arrayList14 = arrayList12;
                                            }
                                            interfaceC2622Zf0A = C3159bg0.a(arrayList14);
                                        } else {
                                            arrayList8 = new ArrayList();
                                            it8 = list.iterator();
                                            while (it8.hasNext()) {
                                                next2 = it8.next();
                                                Iterator it211111 = it8;
                                                List list117 = list;
                                                List listD15 = AbstractC5868ln2.d0(((C2206Vf0) next2).b.toLowerCase(Locale.ROOT), new char[]{' ', '_', '-'}, 0, 6);
                                                arrayList9 = new ArrayList(AbstractC7088qM.r(listD15, 10));
                                                it9 = listD15.iterator();
                                                while (it9.hasNext()) {
                                                    arrayList9.add(C3159bg0.b((String) it9.next()));
                                                }
                                                arrayList10 = new ArrayList();
                                                it10 = arrayList5.iterator();
                                                while (it10.hasNext()) {
                                                    next3 = it10.next();
                                                    ArrayList arrayList1111 = arrayList5;
                                                    Iterator it211112 = it10;
                                                    if (((String) next3).length() >= 3) {
                                                        arrayList10.add(next3);
                                                    }
                                                    it10 = it211112;
                                                    arrayList5 = arrayList1111;
                                                }
                                                ArrayList arrayList1112 = arrayList5;
                                                if (!(!arrayList10.isEmpty())) {
                                                    if (arrayList10.isEmpty()) {
                                                        arrayList8.add(next2);
                                                    }
                                                    it11 = arrayList10.iterator();
                                                    while (true) {
                                                        if (it11.hasNext()) {
                                                            arrayList8.add(next2);
                                                        }
                                                        str11 = (String) it11.next();
                                                        if (arrayList9.isEmpty()) {
                                                        }
                                                        it12 = arrayList9.iterator();
                                                        while (true) {
                                                            if (it12.hasNext()) {
                                                            }
                                                            arrayList11 = arrayList9;
                                                            if (AbstractC2894ag3.b((String) it12.next(), C3159bg0.b(str11))) {
                                                            }
                                                            arrayList9 = arrayList11;
                                                            break;
                                                            break;
                                                        }
                                                        arrayList9 = arrayList11;
                                                        break;
                                                        break;
                                                    }
                                                    break;
                                                }
                                                it8 = it211111;
                                                list = list117;
                                                arrayList5 = arrayList1112;
                                            }
                                            list2 = list;
                                            if (!arrayList8.isEmpty()) {
                                                interfaceC2622Zf0A = C3159bg0.a(arrayList8);
                                            } else {
                                                interfaceC2622Zf0A = c2310Wf1;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        list2 = list;
                    }
                    if (interfaceC2622Zf0A instanceof C2414Xf0) {
                        if (interfaceC2622Zf0A instanceof C2518Yf0) {
                            List list118 = ((C2518Yf0) interfaceC2622Zf0A).a;
                            e10.getClass();
                            String strF19 = AbstractC6079mb1.f("'", str9, "' se ek se zyada folder milte hain: ", E8.a(e10, list118), ". Kaunsa? User se poochho aur poore naam ya path ke saath dobara call karo. Abhi kuch copy nahi kiya.");
                            i32.getClass();
                            return new C0111Bb0(strF19, "ambiguous", false);
                        }
                        str10 = str9;
                        if (interfaceC2622Zf0A.equals(c2310Wf1)) {
                            throw new C6288nN();
                        }
                        e10.getClass();
                        String strF110 = AbstractC6079mb1.f("'", str10, "' naam ka koi photo folder is phone pe nahi mila. Jo folders hain: ", E8.a(e10, list2), ". User se poochho kaunsa folder, phir usi naam/path ke saath dobara call karo. Abhi kuch copy nahi kiya.");
                        i32.getClass();
                        return new C0111Bb0(strF110, "not_found", false);
                    }
                    c2206Vf0 = ((C2414Xf0) interfaceC2622Zf0A).a;
                    if (c2206Vf0.d == 0) {
                        e10.getClass();
                        String str211110 = "'" + c2206Vf0.b + "' folder me koi photo hi nahi hai. Kuch copy nahi kiya.";
                        i32.getClass();
                        return new C0111Bb0(str211110, "nothing_to_do", false);
                    }
                    String str211111 = c1404Nm2B.a;
                    String str3111111110 = c1404Nm2B.b;
                    HashMap map116 = C3159bg0.a;
                    strP0 = AbstractC5868ln2.p0(40, AbstractC5868ln2.s0(Pattern.compile("[^A-Za-z0-9 _\\-]+").matcher(AbstractC5868ln2.s0(str3111111110).toString()).replaceAll("")).toString());
                    if (AbstractC8011tn2.o(strP0)) {
                        strP0 = "Person";
                    }
                    c3426cg0 = new C3426cg0(c2206Vf0, str211111, str3111111110, AbstractC6079mb1.e("Pictures/Maya/", strP0, "/"));
                    C6639og0 c6639og19 = C6639og0.a;
                    interfaceC4497gg0E = C6639og0.e(context, c3426cg0, Z80.t0);
                    File file10 = AbstractC3806e6.a;
                    AbstractC3806e6.c("FACE copy-folder start=" + interfaceC4497gg0E.getClass().getSimpleName() + " photos=" + c2206Vf0.d);
                    if (interfaceC4497gg0E instanceof C3694dg0) {
                        C5567kg0 c5567kg110 = ((C3694dg0) interfaceC4497gg0E).a;
                        C3426cg0 c3426cg11 = c5567kg110.a;
                        int i1111111110 = c5567kg110.b;
                        int i1111111111 = c5567kg110.c;
                        e10.getClass();
                        String str3111111111 = c3426cg11.a.b;
                        StringBuilder sb111110 = new StringBuilder("Ek folder scan pehle se chal raha hai (");
                        AbstractC0707Gu0.p(sb111110, c3426cg11.c, ", '", str3111111111, "': ");
                        sb111110.append(i1111111110);
                        sb111110.append("/");
                        sb111110.append(i1111111111);
                        sb111110.append(" ho gayi). Pehle use poora hone do, ya user 'rok do' bole to cancel hoga. Doosra abhi shuru NAHI kiya.");
                        String string1118 = sb111110.toString();
                        i32.getClass();
                        return new C0111Bb0(string1118, "needs_input", false);
                    }
                    jElapsedRealtime = SystemClock.elapsedRealtime() + 8000;
                    interfaceC5835lg0 = (InterfaceC5835lg0) C6639og0.c.O.getValue();
                    e11 = e10;
                    c1404Nm2 = c1404Nm2B;
                    c2991b31 = c2991b34;
                    c2206Vf1 = c2206Vf0;
                    c3426cg1 = c3426cg0;
                    z3 = interfaceC5835lg0 instanceof C5567kg0;
                    if (z3) {
                        break;
                    }
                    xu3 = xu2;
                    str13 = c3426cg1.d;
                    if (interfaceC5835lg0 instanceof C4765hg0) {
                        c4765hg0 = (C4765hg0) interfaceC5835lg0;
                        i2 = c4765hg0.c;
                        if (i2 <= 0) {
                            break;
                        }
                        i3 = c4765hg0.d;
                        if (i3 == 0) {
                            String str3111111112 = c1404Nm2.b;
                            int i1111111112 = c4765hg0.b;
                            e11.getClass();
                            StringBuilder sb111111 = new StringBuilder("'");
                            NK.i(i1111111112, c2206Vf1.b, str7, " photos dekh li, ", sb111111);
                            sb111111.append(str3111111112);
                            sb111111.append(" kisi me nahi mili. Kuch copy nahi hua. (Chehra chhota ya andhere me ho to nahi milta.)");
                            String string1119 = sb111111.toString();
                            i32.getClass();
                            return new C0111Bb0(string1119, "nothing_to_do", true);
                        }
                        str25 = str7;
                        str19 = c1404Nm2.b;
                        i4 = c4765hg0.b;
                        MayaForegroundService mayaForegroundService12 = i32.b;
                        String str3111111113 = c1404Nm2.a;
                        c2991b31.R = i32;
                        c2991b31.S = e11;
                        c2991b31.T = str19;
                        c2991b31.U = c2206Vf1;
                        c2991b31.V = str13;
                        c2991b31.W = null;
                        c2991b31.Y = 1;
                        c2991b31.Z = i4;
                        c2991b31.a0 = i2;
                        c2991b31.b0 = i3;
                        c2991b31.e0 = 5;
                        GD0 gd110 = MayaForegroundService.T5;
                        objT3 = mayaForegroundService12.t3(str3111111113, str13, c2991b31);
                        if (objT3 == xu3) {
                            return xu3;
                        }
                        str20 = str13;
                        e12 = e11;
                        i5 = i3;
                        objH2 = objT3;
                        c2206Vf5 = c2206Vf1;
                        i6 = i4;
                        i7 = 1;
                        i34 = i32;
                        if (i7 != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        zBooleanValue = ((Boolean) objH2).booleanValue();
                        e12.getClass();
                        String strV1110 = AbstractC5868ln2.v0(str20, '/');
                        if (zBooleanValue) {
                            str21 = " — album screen pe khul gaya.";
                        } else {
                            str21 = " — screen nahi khul payi; user Maya app me Settings → Advanced → Faces → Photos me dekh sakta hai.";
                        }
                        StringBuilder sb111112 = new StringBuilder("'");
                        NK.i(i6, c2206Vf5.b, str25, str24, sb111112);
                        NK.i(i2, str19, " ", " photos me mili, ", sb111112);
                        NK.i(i5, strV1110, " me ab ", " photos hain", sb111112);
                        sb111112.append(str21);
                        return g(i34, z4, sb111112.toString());
                    }
                    str14 = str7;
                    if (interfaceC5835lg0 instanceof C5032ig0) {
                        String str3111111114 = c1404Nm2.b;
                        C5032ig0 c5032ig10 = (C5032ig0) interfaceC5835lg0;
                        int i1111111113 = c5032ig10.c;
                        int i1111111114 = c5032ig10.d;
                        int i1111111115 = c5032ig10.e;
                        int i1111111116 = c5032ig10.f;
                        int i1111111117 = c5032ig10.b;
                        e11.getClass();
                        String strB11 = E8.b(i1111111117);
                        String strV1111 = AbstractC5868ln2.v0(str13, '/');
                        StringBuilder sb111113 = new StringBuilder("'");
                        AbstractC0707Gu0.p(sb111113, c2206Vf1.b, "' ka scan beech me ruk gaya (", strB11, "): ");
                        AbstractC0094Ax.x(sb111113, i1111111114, str23, i1111111113, " photos dekhi, ");
                        NK.i(i1111111115, str3111111114, " ", str22, sb111113);
                        sb111113.append(strV1111);
                        sb111113.append(" me ");
                        sb111113.append(i1111111116);
                        sb111113.append(" photos hain. Baaki abhi NAHI dekhi ja rahi — user ko sach batao; dobara bole to wahin se aage chalega.");
                        String string11110 = sb111113.toString();
                        i32.getClass();
                        return new C0111Bb0(string11110, "error", false);
                    }
                    str15 = str22;
                    str16 = str23;
                    if (z3) {
                        String str3111111115 = c1404Nm2.b;
                        int i21111110 = c2206Vf1.d;
                        e11.getClass();
                        return g(i32, true, E8.c(str3111111115, c2206Vf1, i21111110, str13));
                    }
                    C6639og0 c6639og110 = C6639og0.a;
                    str17 = str15;
                    C6639og0.e(context, c3426cg1, new C11(i32.b, 5));
                    c5567kg0 = (C5567kg0) interfaceC5835lg0;
                    if (c5567kg0.e > 0) {
                        String str3111111116 = c1404Nm2.b;
                        int i21111111 = c5567kg0.c;
                        e11.getClass();
                        return new C0111Bb0(E8.c(str3111111116, c2206Vf1, i21111111, str13), null, true);
                    }
                    mayaForegroundService = i32.b;
                    str18 = c1404Nm2.a;
                    c2991b31.R = i32;
                    c2991b31.S = e11;
                    c2991b31.T = c1404Nm2;
                    c2991b31.U = c2206Vf1;
                    c2991b31.V = interfaceC5835lg0;
                    c2991b31.W = str13;
                    c2991b31.e0 = 6;
                    GD0 gd111 = MayaForegroundService.T5;
                    if (mayaForegroundService.t3(str18, str13, c2991b31) == xu3) {
                        return xu3;
                    }
                    i33 = i32;
                    String str3111111117 = c1404Nm2.b;
                    C5567kg0 c5567kg111 = (C5567kg0) interfaceC5835lg0;
                    int i21111112 = c5567kg111.b;
                    int i21111113 = c5567kg111.c;
                    int i21111114 = c5567kg111.d;
                    int i21111115 = c5567kg111.e;
                    e11.getClass();
                    String strV1112 = AbstractC5868ln2.v0(str13, '/');
                    i8 = i21111113 - i21111112;
                    if (i8 < 0) {
                        i9 = 0;
                    } else {
                        i9 = i8;
                    }
                    StringBuilder sb111114 = new StringBuilder("'");
                    NK.i(i21111113, c2206Vf1.b, str14, str16, sb111114);
                    AbstractC0094Ax.s(i21111112, str24, str3111111117, " ", sb111114);
                    AbstractC0094Ax.x(sb111114, i21111114, str17, i21111115, " photos ");
                    NK.i(i9, strV1112, " me hain. Baaki ", " abhi check ho rahi hain (~", sb111114);
                    sb111114.append((i8 / 240) + 1);
                    sb111114.append(" min) — poora hone pe main khud bata dungi. Abhi tak ka album screen pe khul gaya.");
                    return g(i33, true, sb111114.toString());
                }
                c2991b32 = c2991b31;
                xu = xu5;
                str7 = "' ki ";
                z = true;
                c9561zb1.getClass();
                if (z) {
                    it2 = C9561zb0.j.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            it3 = it2;
                            if (!AbstractC2894ag3.b(((C1404Nm2) next).c, "boss")) {
                                it2 = it3;
                            }
                        } else {
                            next = null;
                        }
                    }
                    c1404Nm2B = (C1404Nm2) next;
                } else {
                    c1404Nm2B = C9561zb0.b(str3);
                }
                if (c1404Nm2B == null) {
                    if (!z) {
                        c9561zb1.getClass();
                        if (!C9561zb0.j.isEmpty()) {
                            List list119 = C9561zb0.j;
                            arrayList = new ArrayList(AbstractC7088qM.r(list119, 10));
                            it = list119.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((C1404Nm2) it.next()).b);
                            }
                            e9.getClass();
                            StringBuilder sbN9 = AbstractC0094Ax.n("'", str3, "' naam se koi chehra saved nahi hai, isliye folder me unhe dhoondh nahi sakti.", arrayList.isEmpty() ? "" : AbstractC6079mb1.e(" Saved: ", AbstractC6552oM.Q(arrayList, null, null, null, null, 63), "."), " Unka chehra save karne ke liye: '");
                            sbN9.append(str3);
                            sbN9.append(" ka chehra save karo' (wo saamne hon).");
                            String string11111 = sbN9.toString();
                            i32.getClass();
                            return new C0111Bb0(string11111, "not_found", false);
                        }
                    }
                    e9.getClass();
                    i32.getClass();
                    return new C0111Bb0("User ka apna chehra abhi saved nahi hai, isliye folder me use dhoondh nahi sakti. Bolo: pehle 'mera chehra save karo' (1 minute, 5 views), phir ye kaam hoga.", "needs_input", false);
                }
                ExecutorC8203uX executorC8203uX10 = AbstractC5651l00.b;
                C3526d31 c3526d39 = new C3526d31(context, null);
                c2991b33 = c2991b32;
                c2991b33.R = i32;
                c2991b33.S = str6;
                c2991b33.T = context;
                c2991b33.U = e9;
                c2991b33.V = c1404Nm2B;
                c2991b33.W = null;
                c2991b33.e0 = 3;
                objH2 = AbstractC5030if3.h(executorC8203uX10, c3526d39, c2991b33);
                xu5 = xu;
                if (objH2 == xu5) {
                    return xu5;
                }
                str8 = str6;
                e10 = e9;
                list = (List) objH2;
                if (list.isEmpty()) {
                    e10.getClass();
                    i32.getClass();
                    return new C0111Bb0("Gallery me koi photo folder nahi mila (ya photos padhne ki permission nahi hai). Kuch copy nahi kiya.", "not_found", false);
                }
                if (AbstractC8011tn2.o(str8)) {
                    e10.getClass();
                    String str211112 = "Kaunse folder se? User ne folder nahi bataya. Is phone pe photo folders: " + E8.a(e10, list) + ". User se poochho kaunsa, aur `folder` me uska naam ya path deke dobara call karo. Poori gallery (nayi photos) ke liye photos_of_person hai.";
                    i32.getClass();
                    return new C0111Bb0(str211112, "needs_input", false);
                }
                HashMap map117 = C3159bg0.a;
                c2991b34 = c2991b33;
                lowerCase = AbstractC5868ln2.X("file://", AbstractC5868ln2.s0(str8).toString().replace('\\', '/')).toLowerCase(Locale.ROOT);
                it4 = C3159bg0.c.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        str12 = (String) it4.next();
                        it22 = it4;
                        i = 0;
                        if (AbstractC8011tn2.u(lowerCase, str12, false)) {
                            lowerCase = AbstractC5868ln2.X(str12, lowerCase);
                        } else {
                            it4 = it22;
                        }
                    } else {
                        i = 0;
                    }
                }
                char[] cArr9 = new char[1];
                cArr9[i] = '/';
                List listO9 = AbstractC0094Ax.o("\\s+", i, AbstractC5868ln2.s0(AbstractC5868ln2.t0(lowerCase, cArr9)).toString());
                arrayList2 = new ArrayList();
                while (r10.hasNext()) {
                    if (((String) obj).length() > 0) {
                        arrayList2.add(obj);
                    }
                }
                strQ = AbstractC6552oM.Q(arrayList2, " ", null, null, null, 62);
                length = strQ.length();
                c2310Wf0 = C2310Wf0.a;
                if (length == 0) {
                    list2 = list;
                    xu2 = xu5;
                    str9 = str8;
                    c2310Wf1 = c2310Wf0;
                    interfaceC2622Zf0A = c2310Wf1;
                } else {
                    arrayList3 = new ArrayList();
                    it5 = list.iterator();
                    while (it5.hasNext()) {
                        C2310Wf0 c2310Wf10 = c2310Wf0;
                        next8 = it5.next();
                        Iterator it211113 = it5;
                        XU xu14 = xu5;
                        String str211113 = str8;
                        if (AbstractC8011tn2.n(AbstractC5868ln2.v0(((C2206Vf0) next8).c, '/'), strQ)) {
                            arrayList3.add(next8);
                        }
                        c2310Wf0 = c2310Wf10;
                        it5 = it211113;
                        str8 = str211113;
                        xu5 = xu14;
                    }
                    xu2 = xu5;
                    str9 = str8;
                    c2310Wf1 = c2310Wf0;
                    z2 = !arrayList3.isEmpty();
                    HashMap map118 = C3159bg0.a;
                    if (z2) {
                        interfaceC2622Zf0A = C3159bg0.a(arrayList3);
                    } else {
                        arrayList4 = new ArrayList();
                        while (r8.hasNext()) {
                            if (AbstractC8011tn2.n(((C2206Vf0) obj2).b, strQ)) {
                                arrayList4.add(obj2);
                            }
                        }
                        if (!(!arrayList4.isEmpty())) {
                            interfaceC2622Zf0A = C3159bg0.a(arrayList4);
                        } else {
                            List listD16 = AbstractC5868ln2.d0(strQ, new char[]{' '}, 0, 6);
                            arrayList5 = new ArrayList();
                            while (r8.hasNext()) {
                                if (!AbstractC8011tn2.o((String) obj3)) {
                                    arrayList5.add(obj3);
                                }
                            }
                            arrayList6 = new ArrayList();
                            while (r10.hasNext()) {
                                if (!C3159bg0.b.contains((String) obj4)) {
                                    arrayList6.add(obj4);
                                }
                            }
                            if (!arrayList6.isEmpty()) {
                                arrayList5 = arrayList6;
                            }
                            it6 = arrayList5.iterator();
                            while (true) {
                                if (it6.hasNext()) {
                                    c2102Uf0 = (C2102Uf0) C3159bg0.a.get((String) it6.next());
                                    if (c2102Uf0 == null) {
                                        arrayList16 = new ArrayList();
                                        it19 = list.iterator();
                                        while (it19.hasNext()) {
                                            next7 = it19.next();
                                            Iterator it211114 = it6;
                                            Iterator it211115 = it19;
                                            if (((Boolean) c2102Uf0.b.k((C2206Vf0) next7)).booleanValue()) {
                                                arrayList16.add(next7);
                                            }
                                            it6 = it211114;
                                            it19 = it211115;
                                        }
                                        it20 = it6;
                                        if (arrayList16.isEmpty()) {
                                            it21 = arrayList16.iterator();
                                            do {
                                                if (it21.hasNext()) {
                                                    next6 = it21.next();
                                                } else {
                                                    next6 = null;
                                                }
                                                c2206Vf4 = (C2206Vf0) next6;
                                                if (c2206Vf4 != null) {
                                                    interfaceC2622Zf0A = new C2414Xf0(c2206Vf4);
                                                } else {
                                                    interfaceC2622Zf0A = C3159bg0.a(arrayList16);
                                                }
                                            } while (!AbstractC8011tn2.n(((C2206Vf0) next6).b, c2102Uf0.a));
                                            c2206Vf4 = (C2206Vf0) next6;
                                            if (c2206Vf4 != null) {
                                                interfaceC2622Zf0A = new C2414Xf0(c2206Vf4);
                                            } else {
                                                interfaceC2622Zf0A = C3159bg0.a(arrayList16);
                                            }
                                        } else {
                                            it6 = it20;
                                        }
                                    }
                                } else {
                                    arrayList7 = new ArrayList();
                                    it7 = list.iterator();
                                    while (it7.hasNext()) {
                                        next5 = it7.next();
                                        C2206Vf0 c2206Vf14 = (C2206Vf0) next5;
                                        StringBuilder sbI9 = AbstractC6079mb1.i(c2206Vf14.b, " ");
                                        sbI9.append(c2206Vf14.c);
                                        lowerCase2 = sbI9.toString().toLowerCase(Locale.ROOT);
                                        if (arrayList5.isEmpty()) {
                                            it17 = it7;
                                            arrayList7.add(next5);
                                        } else {
                                            it16 = arrayList5.iterator();
                                            while (true) {
                                                if (it16.hasNext()) {
                                                    it17 = it7;
                                                    it18 = it16;
                                                    if (!AbstractC5868ln2.x(lowerCase2, (String) it16.next(), false)) {
                                                        it7 = it17;
                                                        it16 = it18;
                                                    }
                                                } else {
                                                    it17 = it7;
                                                    arrayList7.add(next5);
                                                }
                                            }
                                        }
                                        it7 = it17;
                                    }
                                    if (!arrayList7.isEmpty()) {
                                        arrayList12 = new ArrayList();
                                        it13 = arrayList7.iterator();
                                        while (it13.hasNext()) {
                                            next4 = it13.next();
                                            c2206Vf2 = (C2206Vf0) next4;
                                            if (arrayList5.isEmpty()) {
                                                arrayList15 = arrayList7;
                                                it15 = it13;
                                                arrayList12.add(next4);
                                            } else {
                                                it14 = arrayList5.iterator();
                                                while (true) {
                                                    if (it14.hasNext()) {
                                                        arrayList15 = arrayList7;
                                                        it15 = it13;
                                                        c2206Vf3 = c2206Vf2;
                                                        if (!AbstractC5868ln2.x(c2206Vf2.b.toLowerCase(Locale.ROOT), (String) it14.next(), false)) {
                                                            arrayList7 = arrayList15;
                                                            it13 = it15;
                                                            c2206Vf2 = c2206Vf3;
                                                        }
                                                    } else {
                                                        arrayList15 = arrayList7;
                                                        it15 = it13;
                                                        arrayList12.add(next4);
                                                    }
                                                }
                                            }
                                            arrayList7 = arrayList15;
                                            it13 = it15;
                                        }
                                        arrayList13 = arrayList7;
                                        if (arrayList12.isEmpty()) {
                                            arrayList14 = arrayList13;
                                        } else {
                                            arrayList14 = arrayList12;
                                        }
                                        interfaceC2622Zf0A = C3159bg0.a(arrayList14);
                                    } else {
                                        arrayList8 = new ArrayList();
                                        it8 = list.iterator();
                                        while (it8.hasNext()) {
                                            next2 = it8.next();
                                            Iterator it211116 = it8;
                                            List list1110 = list;
                                            List listD17 = AbstractC5868ln2.d0(((C2206Vf0) next2).b.toLowerCase(Locale.ROOT), new char[]{' ', '_', '-'}, 0, 6);
                                            arrayList9 = new ArrayList(AbstractC7088qM.r(listD17, 10));
                                            it9 = listD17.iterator();
                                            while (it9.hasNext()) {
                                                arrayList9.add(C3159bg0.b((String) it9.next()));
                                            }
                                            arrayList10 = new ArrayList();
                                            it10 = arrayList5.iterator();
                                            while (it10.hasNext()) {
                                                next3 = it10.next();
                                                ArrayList arrayList1113 = arrayList5;
                                                Iterator it211117 = it10;
                                                if (((String) next3).length() >= 3) {
                                                    arrayList10.add(next3);
                                                }
                                                it10 = it211117;
                                                arrayList5 = arrayList1113;
                                            }
                                            ArrayList arrayList1114 = arrayList5;
                                            if (!(!arrayList10.isEmpty())) {
                                                if (arrayList10.isEmpty()) {
                                                    arrayList8.add(next2);
                                                }
                                                it11 = arrayList10.iterator();
                                                while (true) {
                                                    if (it11.hasNext()) {
                                                        arrayList8.add(next2);
                                                    }
                                                    str11 = (String) it11.next();
                                                    if (arrayList9.isEmpty()) {
                                                    }
                                                    it12 = arrayList9.iterator();
                                                    while (true) {
                                                        if (it12.hasNext()) {
                                                        }
                                                        arrayList11 = arrayList9;
                                                        if (AbstractC2894ag3.b((String) it12.next(), C3159bg0.b(str11))) {
                                                        }
                                                        arrayList9 = arrayList11;
                                                        break;
                                                        break;
                                                    }
                                                    arrayList9 = arrayList11;
                                                    break;
                                                    break;
                                                }
                                                break;
                                            }
                                            it8 = it211116;
                                            list = list1110;
                                            arrayList5 = arrayList1114;
                                        }
                                        list2 = list;
                                        if (!arrayList8.isEmpty()) {
                                            interfaceC2622Zf0A = C3159bg0.a(arrayList8);
                                        } else {
                                            interfaceC2622Zf0A = c2310Wf1;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    list2 = list;
                }
                if (interfaceC2622Zf0A instanceof C2414Xf0) {
                    if (interfaceC2622Zf0A instanceof C2518Yf0) {
                        List list1111 = ((C2518Yf0) interfaceC2622Zf0A).a;
                        e10.getClass();
                        String strF111 = AbstractC6079mb1.f("'", str9, "' se ek se zyada folder milte hain: ", E8.a(e10, list1111), ". Kaunsa? User se poochho aur poore naam ya path ke saath dobara call karo. Abhi kuch copy nahi kiya.");
                        i32.getClass();
                        return new C0111Bb0(strF111, "ambiguous", false);
                    }
                    str10 = str9;
                    if (interfaceC2622Zf0A.equals(c2310Wf1)) {
                        throw new C6288nN();
                    }
                    e10.getClass();
                    String strF112 = AbstractC6079mb1.f("'", str10, "' naam ka koi photo folder is phone pe nahi mila. Jo folders hain: ", E8.a(e10, list2), ". User se poochho kaunsa folder, phir usi naam/path ke saath dobara call karo. Abhi kuch copy nahi kiya.");
                    i32.getClass();
                    return new C0111Bb0(strF112, "not_found", false);
                }
                c2206Vf0 = ((C2414Xf0) interfaceC2622Zf0A).a;
                if (c2206Vf0.d == 0) {
                    e10.getClass();
                    String str211114 = "'" + c2206Vf0.b + "' folder me koi photo hi nahi hai. Kuch copy nahi kiya.";
                    i32.getClass();
                    return new C0111Bb0(str211114, "nothing_to_do", false);
                }
                String str211115 = c1404Nm2B.a;
                String str3111111118 = c1404Nm2B.b;
                HashMap map119 = C3159bg0.a;
                strP0 = AbstractC5868ln2.p0(40, AbstractC5868ln2.s0(Pattern.compile("[^A-Za-z0-9 _\\-]+").matcher(AbstractC5868ln2.s0(str3111111118).toString()).replaceAll("")).toString());
                if (AbstractC8011tn2.o(strP0)) {
                    strP0 = "Person";
                }
                c3426cg0 = new C3426cg0(c2206Vf0, str211115, str3111111118, AbstractC6079mb1.e("Pictures/Maya/", strP0, "/"));
                C6639og0 c6639og111 = C6639og0.a;
                interfaceC4497gg0E = C6639og0.e(context, c3426cg0, Z80.t0);
                File file11 = AbstractC3806e6.a;
                AbstractC3806e6.c("FACE copy-folder start=" + interfaceC4497gg0E.getClass().getSimpleName() + " photos=" + c2206Vf0.d);
                if (interfaceC4497gg0E instanceof C3694dg0) {
                    C5567kg0 c5567kg112 = ((C3694dg0) interfaceC4497gg0E).a;
                    C3426cg0 c3426cg12 = c5567kg112.a;
                    int i1111111118 = c5567kg112.b;
                    int i1111111119 = c5567kg112.c;
                    e10.getClass();
                    String str3111111119 = c3426cg12.a.b;
                    StringBuilder sb111115 = new StringBuilder("Ek folder scan pehle se chal raha hai (");
                    AbstractC0707Gu0.p(sb111115, c3426cg12.c, ", '", str3111111119, "': ");
                    sb111115.append(i1111111118);
                    sb111115.append("/");
                    sb111115.append(i1111111119);
                    sb111115.append(" ho gayi). Pehle use poora hone do, ya user 'rok do' bole to cancel hoga. Doosra abhi shuru NAHI kiya.");
                    String string11112 = sb111115.toString();
                    i32.getClass();
                    return new C0111Bb0(string11112, "needs_input", false);
                }
                jElapsedRealtime = SystemClock.elapsedRealtime() + 8000;
                interfaceC5835lg0 = (InterfaceC5835lg0) C6639og0.c.O.getValue();
                e11 = e10;
                c1404Nm2 = c1404Nm2B;
                c2991b31 = c2991b34;
                c2206Vf1 = c2206Vf0;
                c3426cg1 = c3426cg0;
                z3 = interfaceC5835lg0 instanceof C5567kg0;
                if (z3) {
                    break;
                }
                xu3 = xu2;
                str13 = c3426cg1.d;
                if (interfaceC5835lg0 instanceof C4765hg0) {
                    c4765hg0 = (C4765hg0) interfaceC5835lg0;
                    i2 = c4765hg0.c;
                    if (i2 <= 0) {
                        break;
                    }
                    i3 = c4765hg0.d;
                    if (i3 == 0) {
                        String str31111111110 = c1404Nm2.b;
                        int i11111111110 = c4765hg0.b;
                        e11.getClass();
                        StringBuilder sb111116 = new StringBuilder("'");
                        NK.i(i11111111110, c2206Vf1.b, str7, " photos dekh li, ", sb111116);
                        sb111116.append(str31111111110);
                        sb111116.append(" kisi me nahi mili. Kuch copy nahi hua. (Chehra chhota ya andhere me ho to nahi milta.)");
                        String string11113 = sb111116.toString();
                        i32.getClass();
                        return new C0111Bb0(string11113, "nothing_to_do", true);
                    }
                    str25 = str7;
                    str19 = c1404Nm2.b;
                    i4 = c4765hg0.b;
                    MayaForegroundService mayaForegroundService13 = i32.b;
                    String str31111111111 = c1404Nm2.a;
                    c2991b31.R = i32;
                    c2991b31.S = e11;
                    c2991b31.T = str19;
                    c2991b31.U = c2206Vf1;
                    c2991b31.V = str13;
                    c2991b31.W = null;
                    c2991b31.Y = 1;
                    c2991b31.Z = i4;
                    c2991b31.a0 = i2;
                    c2991b31.b0 = i3;
                    c2991b31.e0 = 5;
                    GD0 gd112 = MayaForegroundService.T5;
                    objT3 = mayaForegroundService13.t3(str31111111111, str13, c2991b31);
                    if (objT3 == xu3) {
                        return xu3;
                    }
                    str20 = str13;
                    e12 = e11;
                    i5 = i3;
                    objH2 = objT3;
                    c2206Vf5 = c2206Vf1;
                    i6 = i4;
                    i7 = 1;
                    i34 = i32;
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    zBooleanValue = ((Boolean) objH2).booleanValue();
                    e12.getClass();
                    String strV1113 = AbstractC5868ln2.v0(str20, '/');
                    if (zBooleanValue) {
                        str21 = " — album screen pe khul gaya.";
                    } else {
                        str21 = " — screen nahi khul payi; user Maya app me Settings → Advanced → Faces → Photos me dekh sakta hai.";
                    }
                    StringBuilder sb111117 = new StringBuilder("'");
                    NK.i(i6, c2206Vf5.b, str25, str24, sb111117);
                    NK.i(i2, str19, " ", " photos me mili, ", sb111117);
                    NK.i(i5, strV1113, " me ab ", " photos hain", sb111117);
                    sb111117.append(str21);
                    return g(i34, z4, sb111117.toString());
                }
                str14 = str7;
                if (interfaceC5835lg0 instanceof C5032ig0) {
                    String str31111111112 = c1404Nm2.b;
                    C5032ig0 c5032ig11 = (C5032ig0) interfaceC5835lg0;
                    int i11111111111 = c5032ig11.c;
                    int i11111111112 = c5032ig11.d;
                    int i11111111113 = c5032ig11.e;
                    int i11111111114 = c5032ig11.f;
                    int i11111111115 = c5032ig11.b;
                    e11.getClass();
                    String strB12 = E8.b(i11111111115);
                    String strV1114 = AbstractC5868ln2.v0(str13, '/');
                    StringBuilder sb111118 = new StringBuilder("'");
                    AbstractC0707Gu0.p(sb111118, c2206Vf1.b, "' ka scan beech me ruk gaya (", strB12, "): ");
                    AbstractC0094Ax.x(sb111118, i11111111112, str23, i11111111111, " photos dekhi, ");
                    NK.i(i11111111113, str31111111112, " ", str22, sb111118);
                    sb111118.append(strV1114);
                    sb111118.append(" me ");
                    sb111118.append(i11111111114);
                    sb111118.append(" photos hain. Baaki abhi NAHI dekhi ja rahi — user ko sach batao; dobara bole to wahin se aage chalega.");
                    String string11114 = sb111118.toString();
                    i32.getClass();
                    return new C0111Bb0(string11114, "error", false);
                }
                str15 = str22;
                str16 = str23;
                if (z3) {
                    String str31111111113 = c1404Nm2.b;
                    int i21111116 = c2206Vf1.d;
                    e11.getClass();
                    return g(i32, true, E8.c(str31111111113, c2206Vf1, i21111116, str13));
                }
                C6639og0 c6639og112 = C6639og0.a;
                str17 = str15;
                C6639og0.e(context, c3426cg1, new C11(i32.b, 5));
                c5567kg0 = (C5567kg0) interfaceC5835lg0;
                if (c5567kg0.e > 0) {
                    String str31111111114 = c1404Nm2.b;
                    int i21111117 = c5567kg0.c;
                    e11.getClass();
                    return new C0111Bb0(E8.c(str31111111114, c2206Vf1, i21111117, str13), null, true);
                }
                mayaForegroundService = i32.b;
                str18 = c1404Nm2.a;
                c2991b31.R = i32;
                c2991b31.S = e11;
                c2991b31.T = c1404Nm2;
                c2991b31.U = c2206Vf1;
                c2991b31.V = interfaceC5835lg0;
                c2991b31.W = str13;
                c2991b31.e0 = 6;
                GD0 gd113 = MayaForegroundService.T5;
                if (mayaForegroundService.t3(str18, str13, c2991b31) == xu3) {
                    return xu3;
                }
                i33 = i32;
                String str31111111115 = c1404Nm2.b;
                C5567kg0 c5567kg113 = (C5567kg0) interfaceC5835lg0;
                int i21111118 = c5567kg113.b;
                int i21111119 = c5567kg113.c;
                int i211111110 = c5567kg113.d;
                int i211111111 = c5567kg113.e;
                e11.getClass();
                String strV1115 = AbstractC5868ln2.v0(str13, '/');
                i8 = i21111119 - i21111118;
                if (i8 < 0) {
                    i9 = 0;
                } else {
                    i9 = i8;
                }
                StringBuilder sb111119 = new StringBuilder("'");
                NK.i(i21111119, c2206Vf1.b, str14, str16, sb111119);
                AbstractC0094Ax.s(i21111118, str24, str31111111115, " ", sb111119);
                AbstractC0094Ax.x(sb111119, i211111110, str17, i211111111, " photos ");
                NK.i(i9, strV1115, " me hain. Baaki ", " abhi check ho rahi hain (~", sb111119);
                sb111119.append((i8 / 240) + 1);
                sb111119.append(" min) — poora hone pe main khud bata dungi. Abhi tak ka album screen pe khul gaya.");
                return g(i33, true, sb111119.toString());
            case 3:
                C1404Nm2 c1404Nm3 = (C1404Nm2) c2991b31.V;
                e10 = (E8) c2991b31.U;
                Context context4 = (Context) c2991b31.T;
                String str44 = (String) c2991b31.S;
                I31 i39 = c2991b31.R;
                Gg3.i(objH2);
                i32 = i39;
                str7 = "' ki ";
                str23 = " me se ";
                str24 = " photos dekh li: ";
                str8 = str44;
                c2991b33 = c2991b31;
                str22 = " me mili, ";
                c1404Nm2B = c1404Nm3;
                context = context4;
                list = (List) objH2;
                if (list.isEmpty()) {
                    e10.getClass();
                    i32.getClass();
                    return new C0111Bb0("Gallery me koi photo folder nahi mila (ya photos padhne ki permission nahi hai). Kuch copy nahi kiya.", "not_found", false);
                }
                if (AbstractC8011tn2.o(str8)) {
                    e10.getClass();
                    String str211116 = "Kaunse folder se? User ne folder nahi bataya. Is phone pe photo folders: " + E8.a(e10, list) + ". User se poochho kaunsa, aur `folder` me uska naam ya path deke dobara call karo. Poori gallery (nayi photos) ke liye photos_of_person hai.";
                    i32.getClass();
                    return new C0111Bb0(str211116, "needs_input", false);
                }
                HashMap map1110 = C3159bg0.a;
                c2991b34 = c2991b33;
                lowerCase = AbstractC5868ln2.X("file://", AbstractC5868ln2.s0(str8).toString().replace('\\', '/')).toLowerCase(Locale.ROOT);
                it4 = C3159bg0.c.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        str12 = (String) it4.next();
                        it22 = it4;
                        i = 0;
                        if (AbstractC8011tn2.u(lowerCase, str12, false)) {
                            lowerCase = AbstractC5868ln2.X(str12, lowerCase);
                        } else {
                            it4 = it22;
                        }
                    } else {
                        i = 0;
                    }
                }
                char[] cArr10 = new char[1];
                cArr10[i] = '/';
                List listO10 = AbstractC0094Ax.o("\\s+", i, AbstractC5868ln2.s0(AbstractC5868ln2.t0(lowerCase, cArr10)).toString());
                arrayList2 = new ArrayList();
                while (r10.hasNext()) {
                    if (((String) obj).length() > 0) {
                        arrayList2.add(obj);
                    }
                }
                strQ = AbstractC6552oM.Q(arrayList2, " ", null, null, null, 62);
                length = strQ.length();
                c2310Wf0 = C2310Wf0.a;
                if (length == 0) {
                    list2 = list;
                    xu2 = xu5;
                    str9 = str8;
                    c2310Wf1 = c2310Wf0;
                    interfaceC2622Zf0A = c2310Wf1;
                } else {
                    arrayList3 = new ArrayList();
                    it5 = list.iterator();
                    while (it5.hasNext()) {
                        C2310Wf0 c2310Wf11 = c2310Wf0;
                        next8 = it5.next();
                        Iterator it211118 = it5;
                        XU xu15 = xu5;
                        String str211117 = str8;
                        if (AbstractC8011tn2.n(AbstractC5868ln2.v0(((C2206Vf0) next8).c, '/'), strQ)) {
                            arrayList3.add(next8);
                        }
                        c2310Wf0 = c2310Wf11;
                        it5 = it211118;
                        str8 = str211117;
                        xu5 = xu15;
                    }
                    xu2 = xu5;
                    str9 = str8;
                    c2310Wf1 = c2310Wf0;
                    z2 = !arrayList3.isEmpty();
                    HashMap map1111 = C3159bg0.a;
                    if (z2) {
                        interfaceC2622Zf0A = C3159bg0.a(arrayList3);
                    } else {
                        arrayList4 = new ArrayList();
                        while (r8.hasNext()) {
                            if (AbstractC8011tn2.n(((C2206Vf0) obj2).b, strQ)) {
                                arrayList4.add(obj2);
                            }
                        }
                        if (!(!arrayList4.isEmpty())) {
                            interfaceC2622Zf0A = C3159bg0.a(arrayList4);
                        } else {
                            List listD18 = AbstractC5868ln2.d0(strQ, new char[]{' '}, 0, 6);
                            arrayList5 = new ArrayList();
                            while (r8.hasNext()) {
                                if (!AbstractC8011tn2.o((String) obj3)) {
                                    arrayList5.add(obj3);
                                }
                            }
                            arrayList6 = new ArrayList();
                            while (r10.hasNext()) {
                                if (!C3159bg0.b.contains((String) obj4)) {
                                    arrayList6.add(obj4);
                                }
                            }
                            if (!arrayList6.isEmpty()) {
                                arrayList5 = arrayList6;
                            }
                            it6 = arrayList5.iterator();
                            while (true) {
                                if (it6.hasNext()) {
                                    c2102Uf0 = (C2102Uf0) C3159bg0.a.get((String) it6.next());
                                    if (c2102Uf0 == null) {
                                        arrayList16 = new ArrayList();
                                        it19 = list.iterator();
                                        while (it19.hasNext()) {
                                            next7 = it19.next();
                                            Iterator it211119 = it6;
                                            Iterator it2111110 = it19;
                                            if (((Boolean) c2102Uf0.b.k((C2206Vf0) next7)).booleanValue()) {
                                                arrayList16.add(next7);
                                            }
                                            it6 = it211119;
                                            it19 = it2111110;
                                        }
                                        it20 = it6;
                                        if (arrayList16.isEmpty()) {
                                            it21 = arrayList16.iterator();
                                            do {
                                                if (it21.hasNext()) {
                                                    next6 = it21.next();
                                                } else {
                                                    next6 = null;
                                                }
                                                c2206Vf4 = (C2206Vf0) next6;
                                                if (c2206Vf4 != null) {
                                                    interfaceC2622Zf0A = new C2414Xf0(c2206Vf4);
                                                } else {
                                                    interfaceC2622Zf0A = C3159bg0.a(arrayList16);
                                                }
                                            } while (!AbstractC8011tn2.n(((C2206Vf0) next6).b, c2102Uf0.a));
                                            c2206Vf4 = (C2206Vf0) next6;
                                            if (c2206Vf4 != null) {
                                                interfaceC2622Zf0A = new C2414Xf0(c2206Vf4);
                                            } else {
                                                interfaceC2622Zf0A = C3159bg0.a(arrayList16);
                                            }
                                        } else {
                                            it6 = it20;
                                        }
                                    }
                                } else {
                                    arrayList7 = new ArrayList();
                                    it7 = list.iterator();
                                    while (it7.hasNext()) {
                                        next5 = it7.next();
                                        C2206Vf0 c2206Vf15 = (C2206Vf0) next5;
                                        StringBuilder sbI10 = AbstractC6079mb1.i(c2206Vf15.b, " ");
                                        sbI10.append(c2206Vf15.c);
                                        lowerCase2 = sbI10.toString().toLowerCase(Locale.ROOT);
                                        if (arrayList5.isEmpty()) {
                                            it17 = it7;
                                            arrayList7.add(next5);
                                        } else {
                                            it16 = arrayList5.iterator();
                                            while (true) {
                                                if (it16.hasNext()) {
                                                    it17 = it7;
                                                    it18 = it16;
                                                    if (!AbstractC5868ln2.x(lowerCase2, (String) it16.next(), false)) {
                                                        it7 = it17;
                                                        it16 = it18;
                                                    }
                                                } else {
                                                    it17 = it7;
                                                    arrayList7.add(next5);
                                                }
                                            }
                                        }
                                        it7 = it17;
                                    }
                                    if (!arrayList7.isEmpty()) {
                                        arrayList12 = new ArrayList();
                                        it13 = arrayList7.iterator();
                                        while (it13.hasNext()) {
                                            next4 = it13.next();
                                            c2206Vf2 = (C2206Vf0) next4;
                                            if (arrayList5.isEmpty()) {
                                                arrayList15 = arrayList7;
                                                it15 = it13;
                                                arrayList12.add(next4);
                                            } else {
                                                it14 = arrayList5.iterator();
                                                while (true) {
                                                    if (it14.hasNext()) {
                                                        arrayList15 = arrayList7;
                                                        it15 = it13;
                                                        c2206Vf3 = c2206Vf2;
                                                        if (!AbstractC5868ln2.x(c2206Vf2.b.toLowerCase(Locale.ROOT), (String) it14.next(), false)) {
                                                            arrayList7 = arrayList15;
                                                            it13 = it15;
                                                            c2206Vf2 = c2206Vf3;
                                                        }
                                                    } else {
                                                        arrayList15 = arrayList7;
                                                        it15 = it13;
                                                        arrayList12.add(next4);
                                                    }
                                                }
                                            }
                                            arrayList7 = arrayList15;
                                            it13 = it15;
                                        }
                                        arrayList13 = arrayList7;
                                        if (arrayList12.isEmpty()) {
                                            arrayList14 = arrayList13;
                                        } else {
                                            arrayList14 = arrayList12;
                                        }
                                        interfaceC2622Zf0A = C3159bg0.a(arrayList14);
                                    } else {
                                        arrayList8 = new ArrayList();
                                        it8 = list.iterator();
                                        while (it8.hasNext()) {
                                            next2 = it8.next();
                                            Iterator it2111111 = it8;
                                            List list1112 = list;
                                            List listD19 = AbstractC5868ln2.d0(((C2206Vf0) next2).b.toLowerCase(Locale.ROOT), new char[]{' ', '_', '-'}, 0, 6);
                                            arrayList9 = new ArrayList(AbstractC7088qM.r(listD19, 10));
                                            it9 = listD19.iterator();
                                            while (it9.hasNext()) {
                                                arrayList9.add(C3159bg0.b((String) it9.next()));
                                            }
                                            arrayList10 = new ArrayList();
                                            it10 = arrayList5.iterator();
                                            while (it10.hasNext()) {
                                                next3 = it10.next();
                                                ArrayList arrayList1115 = arrayList5;
                                                Iterator it2111112 = it10;
                                                if (((String) next3).length() >= 3) {
                                                    arrayList10.add(next3);
                                                }
                                                it10 = it2111112;
                                                arrayList5 = arrayList1115;
                                            }
                                            ArrayList arrayList1116 = arrayList5;
                                            if (!(!arrayList10.isEmpty())) {
                                                if (arrayList10.isEmpty()) {
                                                    arrayList8.add(next2);
                                                }
                                                it11 = arrayList10.iterator();
                                                while (true) {
                                                    if (it11.hasNext()) {
                                                        arrayList8.add(next2);
                                                    }
                                                    str11 = (String) it11.next();
                                                    if (arrayList9.isEmpty()) {
                                                    }
                                                    it12 = arrayList9.iterator();
                                                    while (true) {
                                                        if (it12.hasNext()) {
                                                        }
                                                        arrayList11 = arrayList9;
                                                        if (AbstractC2894ag3.b((String) it12.next(), C3159bg0.b(str11))) {
                                                        }
                                                        arrayList9 = arrayList11;
                                                        break;
                                                        break;
                                                    }
                                                    arrayList9 = arrayList11;
                                                    break;
                                                    break;
                                                }
                                                break;
                                            }
                                            it8 = it2111111;
                                            list = list1112;
                                            arrayList5 = arrayList1116;
                                        }
                                        list2 = list;
                                        if (!arrayList8.isEmpty()) {
                                            interfaceC2622Zf0A = C3159bg0.a(arrayList8);
                                        } else {
                                            interfaceC2622Zf0A = c2310Wf1;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    list2 = list;
                }
                if (interfaceC2622Zf0A instanceof C2414Xf0) {
                    if (interfaceC2622Zf0A instanceof C2518Yf0) {
                        List list1113 = ((C2518Yf0) interfaceC2622Zf0A).a;
                        e10.getClass();
                        String strF113 = AbstractC6079mb1.f("'", str9, "' se ek se zyada folder milte hain: ", E8.a(e10, list1113), ". Kaunsa? User se poochho aur poore naam ya path ke saath dobara call karo. Abhi kuch copy nahi kiya.");
                        i32.getClass();
                        return new C0111Bb0(strF113, "ambiguous", false);
                    }
                    str10 = str9;
                    if (interfaceC2622Zf0A.equals(c2310Wf1)) {
                        throw new C6288nN();
                    }
                    e10.getClass();
                    String strF114 = AbstractC6079mb1.f("'", str10, "' naam ka koi photo folder is phone pe nahi mila. Jo folders hain: ", E8.a(e10, list2), ". User se poochho kaunsa folder, phir usi naam/path ke saath dobara call karo. Abhi kuch copy nahi kiya.");
                    i32.getClass();
                    return new C0111Bb0(strF114, "not_found", false);
                }
                c2206Vf0 = ((C2414Xf0) interfaceC2622Zf0A).a;
                if (c2206Vf0.d == 0) {
                    e10.getClass();
                    String str211118 = "'" + c2206Vf0.b + "' folder me koi photo hi nahi hai. Kuch copy nahi kiya.";
                    i32.getClass();
                    return new C0111Bb0(str211118, "nothing_to_do", false);
                }
                String str211119 = c1404Nm2B.a;
                String str31111111116 = c1404Nm2B.b;
                HashMap map1112 = C3159bg0.a;
                strP0 = AbstractC5868ln2.p0(40, AbstractC5868ln2.s0(Pattern.compile("[^A-Za-z0-9 _\\-]+").matcher(AbstractC5868ln2.s0(str31111111116).toString()).replaceAll("")).toString());
                if (AbstractC8011tn2.o(strP0)) {
                    strP0 = "Person";
                }
                c3426cg0 = new C3426cg0(c2206Vf0, str211119, str31111111116, AbstractC6079mb1.e("Pictures/Maya/", strP0, "/"));
                C6639og0 c6639og113 = C6639og0.a;
                interfaceC4497gg0E = C6639og0.e(context, c3426cg0, Z80.t0);
                File file12 = AbstractC3806e6.a;
                AbstractC3806e6.c("FACE copy-folder start=" + interfaceC4497gg0E.getClass().getSimpleName() + " photos=" + c2206Vf0.d);
                if (interfaceC4497gg0E instanceof C3694dg0) {
                    C5567kg0 c5567kg114 = ((C3694dg0) interfaceC4497gg0E).a;
                    C3426cg0 c3426cg13 = c5567kg114.a;
                    int i11111111116 = c5567kg114.b;
                    int i11111111117 = c5567kg114.c;
                    e10.getClass();
                    String str31111111117 = c3426cg13.a.b;
                    StringBuilder sb1111110 = new StringBuilder("Ek folder scan pehle se chal raha hai (");
                    AbstractC0707Gu0.p(sb1111110, c3426cg13.c, ", '", str31111111117, "': ");
                    sb1111110.append(i11111111116);
                    sb1111110.append("/");
                    sb1111110.append(i11111111117);
                    sb1111110.append(" ho gayi). Pehle use poora hone do, ya user 'rok do' bole to cancel hoga. Doosra abhi shuru NAHI kiya.");
                    String string11115 = sb1111110.toString();
                    i32.getClass();
                    return new C0111Bb0(string11115, "needs_input", false);
                }
                jElapsedRealtime = SystemClock.elapsedRealtime() + 8000;
                interfaceC5835lg0 = (InterfaceC5835lg0) C6639og0.c.O.getValue();
                e11 = e10;
                c1404Nm2 = c1404Nm2B;
                c2991b31 = c2991b34;
                c2206Vf1 = c2206Vf0;
                c3426cg1 = c3426cg0;
                z3 = interfaceC5835lg0 instanceof C5567kg0;
                if (z3) {
                    break;
                }
                xu3 = xu2;
                str13 = c3426cg1.d;
                if (interfaceC5835lg0 instanceof C4765hg0) {
                    c4765hg0 = (C4765hg0) interfaceC5835lg0;
                    i2 = c4765hg0.c;
                    if (i2 <= 0) {
                        break;
                    }
                    i3 = c4765hg0.d;
                    if (i3 == 0) {
                        String str31111111118 = c1404Nm2.b;
                        int i11111111118 = c4765hg0.b;
                        e11.getClass();
                        StringBuilder sb1111111 = new StringBuilder("'");
                        NK.i(i11111111118, c2206Vf1.b, str7, " photos dekh li, ", sb1111111);
                        sb1111111.append(str31111111118);
                        sb1111111.append(" kisi me nahi mili. Kuch copy nahi hua. (Chehra chhota ya andhere me ho to nahi milta.)");
                        String string11116 = sb1111111.toString();
                        i32.getClass();
                        return new C0111Bb0(string11116, "nothing_to_do", true);
                    }
                    str25 = str7;
                    str19 = c1404Nm2.b;
                    i4 = c4765hg0.b;
                    MayaForegroundService mayaForegroundService14 = i32.b;
                    String str31111111119 = c1404Nm2.a;
                    c2991b31.R = i32;
                    c2991b31.S = e11;
                    c2991b31.T = str19;
                    c2991b31.U = c2206Vf1;
                    c2991b31.V = str13;
                    c2991b31.W = null;
                    c2991b31.Y = 1;
                    c2991b31.Z = i4;
                    c2991b31.a0 = i2;
                    c2991b31.b0 = i3;
                    c2991b31.e0 = 5;
                    GD0 gd114 = MayaForegroundService.T5;
                    objT3 = mayaForegroundService14.t3(str31111111119, str13, c2991b31);
                    if (objT3 == xu3) {
                        return xu3;
                    }
                    str20 = str13;
                    e12 = e11;
                    i5 = i3;
                    objH2 = objT3;
                    c2206Vf5 = c2206Vf1;
                    i6 = i4;
                    i7 = 1;
                    i34 = i32;
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    zBooleanValue = ((Boolean) objH2).booleanValue();
                    e12.getClass();
                    String strV1116 = AbstractC5868ln2.v0(str20, '/');
                    if (zBooleanValue) {
                        str21 = " — album screen pe khul gaya.";
                    } else {
                        str21 = " — screen nahi khul payi; user Maya app me Settings → Advanced → Faces → Photos me dekh sakta hai.";
                    }
                    StringBuilder sb1111112 = new StringBuilder("'");
                    NK.i(i6, c2206Vf5.b, str25, str24, sb1111112);
                    NK.i(i2, str19, " ", " photos me mili, ", sb1111112);
                    NK.i(i5, strV1116, " me ab ", " photos hain", sb1111112);
                    sb1111112.append(str21);
                    return g(i34, z4, sb1111112.toString());
                }
                str14 = str7;
                if (interfaceC5835lg0 instanceof C5032ig0) {
                    String str311111111110 = c1404Nm2.b;
                    C5032ig0 c5032ig12 = (C5032ig0) interfaceC5835lg0;
                    int i11111111119 = c5032ig12.c;
                    int i111111111110 = c5032ig12.d;
                    int i111111111111 = c5032ig12.e;
                    int i111111111112 = c5032ig12.f;
                    int i111111111113 = c5032ig12.b;
                    e11.getClass();
                    String strB13 = E8.b(i111111111113);
                    String strV1117 = AbstractC5868ln2.v0(str13, '/');
                    StringBuilder sb1111113 = new StringBuilder("'");
                    AbstractC0707Gu0.p(sb1111113, c2206Vf1.b, "' ka scan beech me ruk gaya (", strB13, "): ");
                    AbstractC0094Ax.x(sb1111113, i111111111110, str23, i11111111119, " photos dekhi, ");
                    NK.i(i111111111111, str311111111110, " ", str22, sb1111113);
                    sb1111113.append(strV1117);
                    sb1111113.append(" me ");
                    sb1111113.append(i111111111112);
                    sb1111113.append(" photos hain. Baaki abhi NAHI dekhi ja rahi — user ko sach batao; dobara bole to wahin se aage chalega.");
                    String string11117 = sb1111113.toString();
                    i32.getClass();
                    return new C0111Bb0(string11117, "error", false);
                }
                str15 = str22;
                str16 = str23;
                if (z3) {
                    String str311111111111 = c1404Nm2.b;
                    int i211111112 = c2206Vf1.d;
                    e11.getClass();
                    return g(i32, true, E8.c(str311111111111, c2206Vf1, i211111112, str13));
                }
                C6639og0 c6639og114 = C6639og0.a;
                str17 = str15;
                C6639og0.e(context, c3426cg1, new C11(i32.b, 5));
                c5567kg0 = (C5567kg0) interfaceC5835lg0;
                if (c5567kg0.e > 0) {
                    String str311111111112 = c1404Nm2.b;
                    int i211111113 = c5567kg0.c;
                    e11.getClass();
                    return new C0111Bb0(E8.c(str311111111112, c2206Vf1, i211111113, str13), null, true);
                }
                mayaForegroundService = i32.b;
                str18 = c1404Nm2.a;
                c2991b31.R = i32;
                c2991b31.S = e11;
                c2991b31.T = c1404Nm2;
                c2991b31.U = c2206Vf1;
                c2991b31.V = interfaceC5835lg0;
                c2991b31.W = str13;
                c2991b31.e0 = 6;
                GD0 gd115 = MayaForegroundService.T5;
                if (mayaForegroundService.t3(str18, str13, c2991b31) == xu3) {
                    return xu3;
                }
                i33 = i32;
                String str311111111113 = c1404Nm2.b;
                C5567kg0 c5567kg115 = (C5567kg0) interfaceC5835lg0;
                int i211111114 = c5567kg115.b;
                int i211111115 = c5567kg115.c;
                int i211111116 = c5567kg115.d;
                int i211111117 = c5567kg115.e;
                e11.getClass();
                String strV1118 = AbstractC5868ln2.v0(str13, '/');
                i8 = i211111115 - i211111114;
                if (i8 < 0) {
                    i9 = 0;
                } else {
                    i9 = i8;
                }
                StringBuilder sb1111114 = new StringBuilder("'");
                NK.i(i211111115, c2206Vf1.b, str14, str16, sb1111114);
                AbstractC0094Ax.s(i211111114, str24, str311111111113, " ", sb1111114);
                AbstractC0094Ax.x(sb1111114, i211111116, str17, i211111117, " photos ");
                NK.i(i9, strV1118, " me hain. Baaki ", " abhi check ho rahi hain (~", sb1111114);
                sb1111114.append((i8 / 240) + 1);
                sb1111114.append(" min) — poora hone pe main khud bata dungi. Abhi tak ka album screen pe khul gaya.");
                return g(i33, true, sb1111114.toString());
            case 4:
                long j = c2991b31.X;
                C3426cg0 c3426cg14 = (C3426cg0) c2991b31.W;
                C2206Vf0 c2206Vf16 = (C2206Vf0) c2991b31.V;
                c1404Nm2 = (C1404Nm2) c2991b31.U;
                E8 e16 = (E8) c2991b31.T;
                Context context5 = (Context) c2991b31.S;
                I31 i310 = c2991b31.R;
                Gg3.i(objH2);
                i32 = i310;
                c3426cg1 = c3426cg14;
                str7 = "' ki ";
                str22 = " me mili, ";
                str23 = " me se ";
                str24 = " photos dekh li: ";
                context = context5;
                xu4 = xu5;
                c2206Vf1 = c2206Vf16;
                jElapsedRealtime = j;
                e11 = e16;
                interfaceC5835lg0 = (InterfaceC5835lg0) C6639og0.c.O.getValue();
                xu2 = xu4;
                z3 = interfaceC5835lg0 instanceof C5567kg0;
                if (z3) {
                    break;
                }
                xu3 = xu2;
                str13 = c3426cg1.d;
                if (interfaceC5835lg0 instanceof C4765hg0) {
                    c4765hg0 = (C4765hg0) interfaceC5835lg0;
                    i2 = c4765hg0.c;
                    if (i2 <= 0) {
                        break;
                    }
                    i3 = c4765hg0.d;
                    if (i3 == 0) {
                        String str311111111114 = c1404Nm2.b;
                        int i111111111114 = c4765hg0.b;
                        e11.getClass();
                        StringBuilder sb1111115 = new StringBuilder("'");
                        NK.i(i111111111114, c2206Vf1.b, str7, " photos dekh li, ", sb1111115);
                        sb1111115.append(str311111111114);
                        sb1111115.append(" kisi me nahi mili. Kuch copy nahi hua. (Chehra chhota ya andhere me ho to nahi milta.)");
                        String string11118 = sb1111115.toString();
                        i32.getClass();
                        return new C0111Bb0(string11118, "nothing_to_do", true);
                    }
                    str25 = str7;
                    str19 = c1404Nm2.b;
                    i4 = c4765hg0.b;
                    MayaForegroundService mayaForegroundService15 = i32.b;
                    String str311111111115 = c1404Nm2.a;
                    c2991b31.R = i32;
                    c2991b31.S = e11;
                    c2991b31.T = str19;
                    c2991b31.U = c2206Vf1;
                    c2991b31.V = str13;
                    c2991b31.W = null;
                    c2991b31.Y = 1;
                    c2991b31.Z = i4;
                    c2991b31.a0 = i2;
                    c2991b31.b0 = i3;
                    c2991b31.e0 = 5;
                    GD0 gd116 = MayaForegroundService.T5;
                    objT3 = mayaForegroundService15.t3(str311111111115, str13, c2991b31);
                    if (objT3 == xu3) {
                        return xu3;
                    }
                    str20 = str13;
                    e12 = e11;
                    i5 = i3;
                    objH2 = objT3;
                    c2206Vf5 = c2206Vf1;
                    i6 = i4;
                    i7 = 1;
                    i34 = i32;
                    if (i7 != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    zBooleanValue = ((Boolean) objH2).booleanValue();
                    e12.getClass();
                    String strV1119 = AbstractC5868ln2.v0(str20, '/');
                    if (zBooleanValue) {
                        str21 = " — album screen pe khul gaya.";
                    } else {
                        str21 = " — screen nahi khul payi; user Maya app me Settings → Advanced → Faces → Photos me dekh sakta hai.";
                    }
                    StringBuilder sb1111116 = new StringBuilder("'");
                    NK.i(i6, c2206Vf5.b, str25, str24, sb1111116);
                    NK.i(i2, str19, " ", " photos me mili, ", sb1111116);
                    NK.i(i5, strV1119, " me ab ", " photos hain", sb1111116);
                    sb1111116.append(str21);
                    return g(i34, z4, sb1111116.toString());
                }
                str14 = str7;
                if (interfaceC5835lg0 instanceof C5032ig0) {
                    String str311111111116 = c1404Nm2.b;
                    C5032ig0 c5032ig13 = (C5032ig0) interfaceC5835lg0;
                    int i111111111115 = c5032ig13.c;
                    int i111111111116 = c5032ig13.d;
                    int i111111111117 = c5032ig13.e;
                    int i111111111118 = c5032ig13.f;
                    int i111111111119 = c5032ig13.b;
                    e11.getClass();
                    String strB14 = E8.b(i111111111119);
                    String strV11110 = AbstractC5868ln2.v0(str13, '/');
                    StringBuilder sb1111117 = new StringBuilder("'");
                    AbstractC0707Gu0.p(sb1111117, c2206Vf1.b, "' ka scan beech me ruk gaya (", strB14, "): ");
                    AbstractC0094Ax.x(sb1111117, i111111111116, str23, i111111111115, " photos dekhi, ");
                    NK.i(i111111111117, str311111111116, " ", str22, sb1111117);
                    sb1111117.append(strV11110);
                    sb1111117.append(" me ");
                    sb1111117.append(i111111111118);
                    sb1111117.append(" photos hain. Baaki abhi NAHI dekhi ja rahi — user ko sach batao; dobara bole to wahin se aage chalega.");
                    String string11119 = sb1111117.toString();
                    i32.getClass();
                    return new C0111Bb0(string11119, "error", false);
                }
                str15 = str22;
                str16 = str23;
                if (z3) {
                    String str311111111117 = c1404Nm2.b;
                    int i211111118 = c2206Vf1.d;
                    e11.getClass();
                    return g(i32, true, E8.c(str311111111117, c2206Vf1, i211111118, str13));
                }
                C6639og0 c6639og115 = C6639og0.a;
                str17 = str15;
                C6639og0.e(context, c3426cg1, new C11(i32.b, 5));
                c5567kg0 = (C5567kg0) interfaceC5835lg0;
                if (c5567kg0.e > 0) {
                    String str311111111118 = c1404Nm2.b;
                    int i211111119 = c5567kg0.c;
                    e11.getClass();
                    return new C0111Bb0(E8.c(str311111111118, c2206Vf1, i211111119, str13), null, true);
                }
                mayaForegroundService = i32.b;
                str18 = c1404Nm2.a;
                c2991b31.R = i32;
                c2991b31.S = e11;
                c2991b31.T = c1404Nm2;
                c2991b31.U = c2206Vf1;
                c2991b31.V = interfaceC5835lg0;
                c2991b31.W = str13;
                c2991b31.e0 = 6;
                GD0 gd117 = MayaForegroundService.T5;
                if (mayaForegroundService.t3(str18, str13, c2991b31) == xu3) {
                    return xu3;
                }
                i33 = i32;
                String str311111111119 = c1404Nm2.b;
                C5567kg0 c5567kg116 = (C5567kg0) interfaceC5835lg0;
                int i2111111110 = c5567kg116.b;
                int i2111111111 = c5567kg116.c;
                int i2111111112 = c5567kg116.d;
                int i2111111113 = c5567kg116.e;
                e11.getClass();
                String strV11111 = AbstractC5868ln2.v0(str13, '/');
                i8 = i2111111111 - i2111111110;
                if (i8 < 0) {
                    i9 = 0;
                } else {
                    i9 = i8;
                }
                StringBuilder sb1111118 = new StringBuilder("'");
                NK.i(i2111111111, c2206Vf1.b, str14, str16, sb1111118);
                AbstractC0094Ax.s(i2111111110, str24, str311111111119, " ", sb1111118);
                AbstractC0094Ax.x(sb1111118, i2111111112, str17, i2111111113, " photos ");
                NK.i(i9, strV11111, " me hain. Baaki ", " abhi check ho rahi hain (~", sb1111118);
                sb1111118.append((i8 / 240) + 1);
                sb1111118.append(" min) — poora hone pe main khud bata dungi. Abhi tak ka album screen pe khul gaya.");
                return g(i33, true, sb1111118.toString());
            case 5:
                i5 = c2991b31.b0;
                i2 = c2991b31.a0;
                i6 = c2991b31.Z;
                i7 = c2991b31.Y;
                str20 = (String) c2991b31.V;
                c2206Vf5 = (C2206Vf0) c2991b31.U;
                str19 = (String) c2991b31.T;
                e12 = (E8) c2991b31.S;
                i34 = c2991b31.R;
                Gg3.i(objH2);
                str24 = " photos dekh li: ";
                if (i7 != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zBooleanValue = ((Boolean) objH2).booleanValue();
                e12.getClass();
                String strV11112 = AbstractC5868ln2.v0(str20, '/');
                if (zBooleanValue) {
                    str21 = " — album screen pe khul gaya.";
                } else {
                    str21 = " — screen nahi khul payi; user Maya app me Settings → Advanced → Faces → Photos me dekh sakta hai.";
                }
                StringBuilder sb1111119 = new StringBuilder("'");
                NK.i(i6, c2206Vf5.b, str25, str24, sb1111119);
                NK.i(i2, str19, " ", " photos me mili, ", sb1111119);
                NK.i(i5, strV11112, " me ab ", " photos hain", sb1111119);
                sb1111119.append(str21);
                return g(i34, z4, sb1111119.toString());
            case 6:
                str13 = (String) c2991b31.W;
                InterfaceC5835lg0 interfaceC5835lg1 = (InterfaceC5835lg0) c2991b31.V;
                c2206Vf1 = (C2206Vf0) c2991b31.U;
                C1404Nm2 c1404Nm4 = (C1404Nm2) c2991b31.T;
                E8 e17 = (E8) c2991b31.S;
                i33 = c2991b31.R;
                Gg3.i(objH2);
                e11 = e17;
                str17 = " me mili, ";
                str16 = " me se ";
                str24 = " photos dekh li: ";
                c1404Nm2 = c1404Nm4;
                interfaceC5835lg0 = interfaceC5835lg1;
                str14 = "' ki ";
                String str3111111111110 = c1404Nm2.b;
                C5567kg0 c5567kg117 = (C5567kg0) interfaceC5835lg0;
                int i2111111114 = c5567kg117.b;
                int i2111111115 = c5567kg117.c;
                int i2111111116 = c5567kg117.d;
                int i2111111117 = c5567kg117.e;
                e11.getClass();
                String strV11113 = AbstractC5868ln2.v0(str13, '/');
                i8 = i2111111115 - i2111111114;
                if (i8 < 0) {
                    i9 = 0;
                } else {
                    i9 = i8;
                }
                StringBuilder sb11111110 = new StringBuilder("'");
                NK.i(i2111111115, c2206Vf1.b, str14, str16, sb11111110);
                AbstractC0094Ax.s(i2111111114, str24, str3111111111110, " ", sb11111110);
                AbstractC0094Ax.x(sb11111110, i2111111116, str17, i2111111117, " photos ");
                NK.i(i9, strV11113, " me hain. Baaki ", " abhi check ho rahi hain (~", sb11111110);
                sb11111110.append((i8 / 240) + 1);
                sb11111110.append(" min) — poora hone pe main khud bata dungi. Abhi tak ka album screen pe khul gaya.");
                return g(i33, true, sb11111110.toString());
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:105:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:108:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:115:0x0202  */
    /* JADX WARN: Code duplicated, block: B:116:0x020c  */
    /* JADX WARN: Code duplicated, block: B:121:0x0233  */
    /* JADX WARN: Code duplicated, block: B:123:0x0239  */
    /* JADX WARN: Code duplicated, block: B:125:0x0241  */
    /* JADX WARN: Code duplicated, block: B:130:0x025e  */
    /* JADX WARN: Code duplicated, block: B:132:0x0264  */
    /* JADX WARN: Code duplicated, block: B:133:0x0266  */
    /* JADX WARN: Code duplicated, block: B:136:0x0280  */
    /* JADX WARN: Code duplicated, block: B:138:0x0288  */
    /* JADX WARN: Code duplicated, block: B:140:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:142:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:144:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:145:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:151:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:154:0x02db  */
    /* JADX WARN: Code duplicated, block: B:157:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:159:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:164:0x025a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x025a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x01d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x00fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:? A[LOOP:1: B:106:0x01d7->B:171:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x01c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x01c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:? A[LOOP:2: B:95:0x01af->B:174:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x019e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x019b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:? A[LOOP:3: B:84:0x0188->B:177:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x0177 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x0174 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:? A[LOOP:4: B:73:0x0161->B:180:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x0150 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x0145 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x014b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x014b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:? A[LOOP:6: B:60:0x0133->B:185:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:48:0x0100  */
    /* JADX WARN: Code duplicated, block: B:50:0x0106  */
    /* JADX WARN: Code duplicated, block: B:53:0x010d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0117  */
    /* JADX WARN: Code duplicated, block: B:59:0x012f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0139  */
    /* JADX WARN: Code duplicated, block: B:69:0x0156  */
    /* JADX WARN: Code duplicated, block: B:72:0x015d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0167  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x017d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0184  */
    /* JADX WARN: Code duplicated, block: B:86:0x018e  */
    /* JADX WARN: Code duplicated, block: B:91:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:97:0x01b5  */
    public final Object c(String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        C3793e31 c3793e31;
        String str3;
        String str4;
        C9561zb0 c9561zb0;
        I31 i31;
        String str5;
        I31 i32;
        String str6;
        boolean zBooleanValue;
        String string;
        String str7;
        String lowerCase;
        List list;
        Iterator it;
        String str8;
        List listD0;
        Iterator it2;
        String str9;
        boolean z;
        List list2;
        Iterator it3;
        List list3;
        Iterator it4;
        List list4;
        Iterator it5;
        List list5;
        Iterator it6;
        int i;
        String str10;
        I31 i33;
        long jElapsedRealtime;
        boolean z2;
        boolean z3;
        boolean zU2;
        int i2;
        MayaForegroundService mayaForegroundService;
        String strI2;
        String strI3;
        String strI4;
        C2020Tk2 c2020Tk2;
        int i3 = 3;
        if (interfaceC4174fU instanceof C3793e31) {
            c3793e31 = (C3793e31) interfaceC4174fU;
            int i4 = c3793e31.Z;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c3793e31.Z = i4 - Integer.MIN_VALUE;
            } else {
                c3793e31 = new C3793e31(this, interfaceC4174fU);
            }
        } else {
            c3793e31 = new C3793e31(this, interfaceC4174fU);
        }
        Object obj = c3793e31.X;
        XU xu = XU.O;
        int i5 = c3793e31.Z;
        String str11 = "";
        if (i5 != 0) {
            if (i5 == 1) {
                c9561zb0 = c3793e31.U;
                String str12 = c3793e31.T;
                str3 = c3793e31.S;
                I31 i34 = c3793e31.R;
                Gg3.i(obj);
                i31 = i34;
                str4 = str12;
            } else if (i5 == 2) {
                c9561zb0 = c3793e31.U;
                str6 = c3793e31.T;
                str5 = c3793e31.S;
                i32 = c3793e31.R;
                Gg3.i(obj);
                zBooleanValue = ((Boolean) obj).booleanValue();
                if (!zBooleanValue) {
                    c9561zb0.getClass();
                    if (!C9561zb0.d()) {
                        i32.getClass();
                        return new C0111Bb0("Pehle user ka apna chehra save hoga, phir family/dost ka. User ko bolo 'mera chehra save karo'.", "needs_input", false);
                    }
                }
                C2544Yl2 c2544Yl2 = AbstractC6500o90.a;
                if (zBooleanValue) {
                    string = "";
                } else {
                    string = AbstractC5868ln2.s0(str5).toString();
                }
                str7 = "boss";
                if (zBooleanValue) {
                    i = 1;
                    z = false;
                } else {
                    c9561zb0.getClass();
                    lowerCase = AbstractC5868ln2.s0(str6).toString().toLowerCase(Locale.ROOT);
                    if (C9561zb0.b.contains(lowerCase) || lowerCase.equals("boss")) {
                        if (lowerCase.length() == 0) {
                            z = false;
                        } else {
                            list = C9561zb0.g;
                            if ((list instanceof Collection) || !list.isEmpty()) {
                                it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        str8 = (String) it.next();
                                        char[] cArr = new char[i3];
                                        // fill-array-data instruction
                                        cArr[0] = ' ';
                                        cArr[1] = '-';
                                        cArr[2] = '_';
                                        listD0 = AbstractC5868ln2.d0(lowerCase, cArr, 0, 6);
                                        if (!listD0.isEmpty()) {
                                            it2 = listD0.iterator();
                                            while (true) {
                                                if (!it2.hasNext()) {
                                                    continue;
                                                } else if (AbstractC2894ag3.b((String) it2.next(), str8)) {
                                                    str9 = "child";
                                                }
                                            }
                                        }
                                        i3 = 3;
                                    } else {
                                        list2 = C9561zb0.c;
                                        if ((list2 instanceof Collection) || !list2.isEmpty()) {
                                            it3 = list2.iterator();
                                            while (true) {
                                                if (!it3.hasNext()) {
                                                    list3 = C9561zb0.d;
                                                    if ((list3 instanceof Collection) || !list3.isEmpty()) {
                                                        it4 = list3.iterator();
                                                        while (true) {
                                                            if (!it4.hasNext()) {
                                                                list4 = C9561zb0.e;
                                                                if ((list4 instanceof Collection) || !list4.isEmpty()) {
                                                                    it5 = list4.iterator();
                                                                    while (true) {
                                                                        if (it5.hasNext()) {
                                                                            if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                                str9 = "friend";
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                list5 = C9561zb0.f;
                                                                if ((list5 instanceof Collection) || !list5.isEmpty()) {
                                                                    it6 = list5.iterator();
                                                                    while (true) {
                                                                        if (it6.hasNext()) {
                                                                            z = false;
                                                                            if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                z = false;
                                                                str7 = "other";
                                                            } else if (AbstractC5868ln2.x(lowerCase, (String) it4.next(), false)) {
                                                                str9 = "colleague";
                                                            }
                                                        }
                                                    } else {
                                                        list4 = C9561zb0.e;
                                                        if (list4 instanceof Collection) {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        list5 = C9561zb0.f;
                                                        if (list5 instanceof Collection) {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        z = false;
                                                        str7 = "other";
                                                    }
                                                } else if (AbstractC5868ln2.x(lowerCase, (String) it3.next(), false)) {
                                                    str9 = "partner";
                                                }
                                            }
                                        } else {
                                            list3 = C9561zb0.d;
                                            if (list3 instanceof Collection) {
                                                it4 = list3.iterator();
                                                while (true) {
                                                    if (!it4.hasNext()) {
                                                        list4 = C9561zb0.e;
                                                        if (list4 instanceof Collection) {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        list5 = C9561zb0.f;
                                                        if (list5 instanceof Collection) {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        z = false;
                                                        str7 = "other";
                                                    } else if (AbstractC5868ln2.x(lowerCase, (String) it4.next(), false)) {
                                                        str9 = "colleague";
                                                    }
                                                }
                                            } else {
                                                it4 = list3.iterator();
                                                while (true) {
                                                    if (!it4.hasNext()) {
                                                        list4 = C9561zb0.e;
                                                        if (list4 instanceof Collection) {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        list5 = C9561zb0.f;
                                                        if (list5 instanceof Collection) {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        z = false;
                                                        str7 = "other";
                                                    } else if (AbstractC5868ln2.x(lowerCase, (String) it4.next(), false)) {
                                                        str9 = "colleague";
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    str7 = str9;
                                    z = false;
                                }
                            } else {
                                list2 = C9561zb0.c;
                                if (list2 instanceof Collection) {
                                    it3 = list2.iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            list3 = C9561zb0.d;
                                            if (list3 instanceof Collection) {
                                                it4 = list3.iterator();
                                                while (true) {
                                                    if (!it4.hasNext()) {
                                                        list4 = C9561zb0.e;
                                                        if (list4 instanceof Collection) {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        list5 = C9561zb0.f;
                                                        if (list5 instanceof Collection) {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        z = false;
                                                        str7 = "other";
                                                    } else if (AbstractC5868ln2.x(lowerCase, (String) it4.next(), false)) {
                                                        str9 = "colleague";
                                                    }
                                                }
                                            } else {
                                                it4 = list3.iterator();
                                                while (true) {
                                                    if (!it4.hasNext()) {
                                                        list4 = C9561zb0.e;
                                                        if (list4 instanceof Collection) {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        list5 = C9561zb0.f;
                                                        if (list5 instanceof Collection) {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        z = false;
                                                        str7 = "other";
                                                    } else if (AbstractC5868ln2.x(lowerCase, (String) it4.next(), false)) {
                                                        str9 = "colleague";
                                                    }
                                                }
                                            }
                                        } else if (AbstractC5868ln2.x(lowerCase, (String) it3.next(), false)) {
                                            str9 = "partner";
                                        }
                                    }
                                } else {
                                    it3 = list2.iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            list3 = C9561zb0.d;
                                            if (list3 instanceof Collection) {
                                                it4 = list3.iterator();
                                                while (true) {
                                                    if (!it4.hasNext()) {
                                                        list4 = C9561zb0.e;
                                                        if (list4 instanceof Collection) {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        list5 = C9561zb0.f;
                                                        if (list5 instanceof Collection) {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        z = false;
                                                        str7 = "other";
                                                    } else if (AbstractC5868ln2.x(lowerCase, (String) it4.next(), false)) {
                                                        str9 = "colleague";
                                                    }
                                                }
                                            } else {
                                                it4 = list3.iterator();
                                                while (true) {
                                                    if (!it4.hasNext()) {
                                                        list4 = C9561zb0.e;
                                                        if (list4 instanceof Collection) {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        list5 = C9561zb0.f;
                                                        if (list5 instanceof Collection) {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        z = false;
                                                        str7 = "other";
                                                    } else if (AbstractC5868ln2.x(lowerCase, (String) it4.next(), false)) {
                                                        str9 = "colleague";
                                                    }
                                                }
                                            }
                                        } else if (AbstractC5868ln2.x(lowerCase, (String) it3.next(), false)) {
                                            str9 = "partner";
                                        }
                                    }
                                }
                                str7 = str9;
                                z = false;
                            }
                        }
                        str7 = "family";
                    } else {
                        str7 = lowerCase;
                        z = false;
                    }
                    i = 1;
                }
                C6232n90 c6232n90 = new C6232n90(i, string, str7, z);
                c2544Yl2.getClass();
                c2544Yl2.j(null, c6232n90);
                C7324rE0 c7324rE0 = MainActivity.n0;
                if (MainActivity.o0) {
                    C2544Yl2 c2544Yl3 = MainActivity.p0;
                    c2544Yl3.getClass();
                    c2544Yl3.j(null, "settings_faces_capture");
                } else {
                    MayaForegroundService mayaForegroundService2 = i32.b;
                    try {
                        Intent intent = new Intent(mayaForegroundService2, (Class<?>) MainActivity.class);
                        intent.addFlags(805306368);
                        intent.putExtra("open_route", "settings_faces_capture");
                        mayaForegroundService2.startActivity(intent);
                    } catch (Throwable unused) {
                    }
                }
                str10 = str5;
                i33 = i32;
                jElapsedRealtime = SystemClock.elapsedRealtime() + 3500;
                z2 = zBooleanValue;
            } else {
                if (i5 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jElapsedRealtime = c3793e31.W;
                z2 = c3793e31.V;
                String str13 = c3793e31.S;
                i33 = c3793e31.R;
                Gg3.i(obj);
                str10 = str13;
            }
            do {
                C2544Yl2 c2544Yl4 = AbstractC6500o90.a;
                if (AbstractC6500o90.b) {
                    C7324rE0 c7324rE1 = MainActivity.n0;
                    if (!MainActivity.o0) {
                        if (SystemClock.elapsedRealtime() < jElapsedRealtime) {
                            c3793e31.R = i33;
                            c3793e31.S = str10;
                            c3793e31.T = null;
                            c3793e31.U = null;
                            c3793e31.V = z2;
                            c3793e31.W = jElapsedRealtime;
                            c3793e31.Z = 3;
                        }
                    }
                } else if (SystemClock.elapsedRealtime() < jElapsedRealtime) {
                    c3793e31.R = i33;
                    c3793e31.S = str10;
                    c3793e31.T = null;
                    c3793e31.U = null;
                    c3793e31.V = z2;
                    c3793e31.W = jElapsedRealtime;
                    c3793e31.Z = 3;
                }
                if (AbstractC6500o90.b) {
                    C7324rE0 c7324rE2 = MainActivity.n0;
                    if (MainActivity.o0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                } else {
                    z3 = false;
                }
                MayaForegroundService mayaForegroundService3 = i33.b;
                GD0 gd0 = MayaForegroundService.T5;
                zU2 = mayaForegroundService3.u2();
                File file = AbstractC3806e6.a;
                AbstractC8442vP2.j(AbstractC2868ab2.d("FACE enrol screen shown=", " owner=", " camera=", z3, z2), zU2);
                if (z3) {
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    c2020Tk2 = i33.a;
                    if (c2020Tk2 != null) {
                        c2020Tk2.g(null);
                    }
                    i2 = 0;
                    i33.a = AbstractC5030if3.f(i33.b.O, null, 0, new C4329g31(i33, jElapsedRealtime2, z2, str10, null), 3);
                } else {
                    i2 = 0;
                }
                if (z3) {
                    return new C0111Bb0("Screen nahi khul payi — user ko bolo Maya app khole, Settings → Advanced → Faces me 'Mera face add karo' dabaye.", "blocked_by_os", false);
                }
                mayaForegroundService = i33.b;
                if (zU2) {
                    strI2 = "";
                } else {
                    mayaForegroundService.getClass();
                    strI2 = MayaForegroundService.I2("serviceFaceEnrolNoCamera", new C5911ly1[i2]);
                    if (strI2 == null) {
                        strI2 = "";
                    }
                }
                C5911ly1 c5911ly1 = new C5911ly1("camera", strI2);
                if (!z2) {
                    i33.b.getClass();
                    strI4 = MayaForegroundService.I2("serviceFaceEnrolPerson", new C5911ly1[0]);
                    if (strI4 != null) {
                        str11 = strI4;
                    }
                }
                C5911ly1[] c5911ly1Arr = {c5911ly1, new C5911ly1("person", str11)};
                mayaForegroundService.getClass();
                strI3 = MayaForegroundService.I2("serviceFaceEnrolSteps", c5911ly1Arr);
                if (strI3 == null) {
                    strI3 = "Chehra save karne ki screen khul gayi. User ko bolo screen jo kahe wo kare. Screen pe 'Saved' aane se pehle 'save ho gaya' mat bolna.";
                }
                return new C0111Bb0(strI3, null, true);
            } while (R03.b(100L, c3793e31) != xu);
            return xu;
        }
        Gg3.i(obj);
        C9561zb0 c9561zb1 = C9561zb0.a;
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        C4061f31 c4061f31 = new C4061f31(this.b, null);
        c3793e31.R = this;
        str3 = str;
        c3793e31.S = str3;
        str4 = str2;
        c3793e31.T = str4;
        c3793e31.U = c9561zb1;
        c3793e31.Z = 1;
        if (AbstractC5030if3.h(executorC8203uX, c4061f31, c3793e31) == xu) {
            return xu;
        }
        c9561zb0 = c9561zb1;
        i31 = this;
        c3793e31.R = i31;
        c3793e31.S = str3;
        c3793e31.T = str4;
        c3793e31.U = c9561zb0;
        c3793e31.Z = 2;
        Object objH = i31.h(c3793e31, str3, false);
        if (objH == xu) {
            return xu;
        }
        str5 = str3;
        i32 = i31;
        obj = objH;
        str6 = str4;
        zBooleanValue = ((Boolean) obj).booleanValue();
        if (!zBooleanValue) {
            c9561zb0.getClass();
            if (!C9561zb0.d()) {
                i32.getClass();
                return new C0111Bb0("Pehle user ka apna chehra save hoga, phir family/dost ka. User ko bolo 'mera chehra save karo'.", "needs_input", false);
            }
        }
        C2544Yl2 c2544Yl5 = AbstractC6500o90.a;
        if (zBooleanValue) {
            string = "";
        } else {
            string = AbstractC5868ln2.s0(str5).toString();
        }
        str7 = "boss";
        if (zBooleanValue) {
            i = 1;
            z = false;
        } else {
            c9561zb0.getClass();
            lowerCase = AbstractC5868ln2.s0(str6).toString().toLowerCase(Locale.ROOT);
            if (C9561zb0.b.contains(lowerCase)) {
                if (lowerCase.length() == 0) {
                    z = false;
                } else {
                    list = C9561zb0.g;
                    if (list instanceof Collection) {
                        it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                str8 = (String) it.next();
                                char[] cArr2 = new char[i3];
                                // fill-array-data instruction
                                cArr2[0] = ' ';
                                cArr2[1] = '-';
                                cArr2[2] = '_';
                                listD0 = AbstractC5868ln2.d0(lowerCase, cArr2, 0, 6);
                                if (!listD0.isEmpty()) {
                                    it2 = listD0.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            continue;
                                        } else if (AbstractC2894ag3.b((String) it2.next(), str8)) {
                                            str9 = "child";
                                        }
                                    }
                                }
                                i3 = 3;
                            } else {
                                list2 = C9561zb0.c;
                                if (list2 instanceof Collection) {
                                    it3 = list2.iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            list3 = C9561zb0.d;
                                            if (list3 instanceof Collection) {
                                                it4 = list3.iterator();
                                                while (true) {
                                                    if (!it4.hasNext()) {
                                                        list4 = C9561zb0.e;
                                                        if (list4 instanceof Collection) {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        list5 = C9561zb0.f;
                                                        if (list5 instanceof Collection) {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        z = false;
                                                        str7 = "other";
                                                    } else if (AbstractC5868ln2.x(lowerCase, (String) it4.next(), false)) {
                                                        str9 = "colleague";
                                                    }
                                                }
                                            } else {
                                                it4 = list3.iterator();
                                                while (true) {
                                                    if (!it4.hasNext()) {
                                                        list4 = C9561zb0.e;
                                                        if (list4 instanceof Collection) {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        list5 = C9561zb0.f;
                                                        if (list5 instanceof Collection) {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        z = false;
                                                        str7 = "other";
                                                    } else if (AbstractC5868ln2.x(lowerCase, (String) it4.next(), false)) {
                                                        str9 = "colleague";
                                                    }
                                                }
                                            }
                                        } else if (AbstractC5868ln2.x(lowerCase, (String) it3.next(), false)) {
                                            str9 = "partner";
                                        }
                                    }
                                } else {
                                    it3 = list2.iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            list3 = C9561zb0.d;
                                            if (list3 instanceof Collection) {
                                                it4 = list3.iterator();
                                                while (true) {
                                                    if (!it4.hasNext()) {
                                                        list4 = C9561zb0.e;
                                                        if (list4 instanceof Collection) {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        list5 = C9561zb0.f;
                                                        if (list5 instanceof Collection) {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        z = false;
                                                        str7 = "other";
                                                    } else if (AbstractC5868ln2.x(lowerCase, (String) it4.next(), false)) {
                                                        str9 = "colleague";
                                                    }
                                                }
                                            } else {
                                                it4 = list3.iterator();
                                                while (true) {
                                                    if (!it4.hasNext()) {
                                                        list4 = C9561zb0.e;
                                                        if (list4 instanceof Collection) {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        list5 = C9561zb0.f;
                                                        if (list5 instanceof Collection) {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        z = false;
                                                        str7 = "other";
                                                    } else if (AbstractC5868ln2.x(lowerCase, (String) it4.next(), false)) {
                                                        str9 = "colleague";
                                                    }
                                                }
                                            }
                                        } else if (AbstractC5868ln2.x(lowerCase, (String) it3.next(), false)) {
                                            str9 = "partner";
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                str8 = (String) it.next();
                                char[] cArr3 = new char[i3];
                                // fill-array-data instruction
                                cArr3[0] = ' ';
                                cArr3[1] = '-';
                                cArr3[2] = '_';
                                listD0 = AbstractC5868ln2.d0(lowerCase, cArr3, 0, 6);
                                if (!listD0.isEmpty()) {
                                    it2 = listD0.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            continue;
                                        } else if (AbstractC2894ag3.b((String) it2.next(), str8)) {
                                            str9 = "child";
                                        }
                                    }
                                }
                                i3 = 3;
                            } else {
                                list2 = C9561zb0.c;
                                if (list2 instanceof Collection) {
                                    it3 = list2.iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            list3 = C9561zb0.d;
                                            if (list3 instanceof Collection) {
                                                it4 = list3.iterator();
                                                while (true) {
                                                    if (!it4.hasNext()) {
                                                        list4 = C9561zb0.e;
                                                        if (list4 instanceof Collection) {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        list5 = C9561zb0.f;
                                                        if (list5 instanceof Collection) {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        z = false;
                                                        str7 = "other";
                                                    } else if (AbstractC5868ln2.x(lowerCase, (String) it4.next(), false)) {
                                                        str9 = "colleague";
                                                    }
                                                }
                                            } else {
                                                it4 = list3.iterator();
                                                while (true) {
                                                    if (!it4.hasNext()) {
                                                        list4 = C9561zb0.e;
                                                        if (list4 instanceof Collection) {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        list5 = C9561zb0.f;
                                                        if (list5 instanceof Collection) {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        z = false;
                                                        str7 = "other";
                                                    } else if (AbstractC5868ln2.x(lowerCase, (String) it4.next(), false)) {
                                                        str9 = "colleague";
                                                    }
                                                }
                                            }
                                        } else if (AbstractC5868ln2.x(lowerCase, (String) it3.next(), false)) {
                                            str9 = "partner";
                                        }
                                    }
                                } else {
                                    it3 = list2.iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            list3 = C9561zb0.d;
                                            if (list3 instanceof Collection) {
                                                it4 = list3.iterator();
                                                while (true) {
                                                    if (!it4.hasNext()) {
                                                        list4 = C9561zb0.e;
                                                        if (list4 instanceof Collection) {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        list5 = C9561zb0.f;
                                                        if (list5 instanceof Collection) {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        z = false;
                                                        str7 = "other";
                                                    } else if (AbstractC5868ln2.x(lowerCase, (String) it4.next(), false)) {
                                                        str9 = "colleague";
                                                    }
                                                }
                                            } else {
                                                it4 = list3.iterator();
                                                while (true) {
                                                    if (!it4.hasNext()) {
                                                        list4 = C9561zb0.e;
                                                        if (list4 instanceof Collection) {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        list5 = C9561zb0.f;
                                                        if (list5 instanceof Collection) {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        z = false;
                                                        str7 = "other";
                                                    } else if (AbstractC5868ln2.x(lowerCase, (String) it4.next(), false)) {
                                                        str9 = "colleague";
                                                    }
                                                }
                                            }
                                        } else if (AbstractC5868ln2.x(lowerCase, (String) it3.next(), false)) {
                                            str9 = "partner";
                                        }
                                    }
                                }
                            }
                        }
                    }
                    str7 = str9;
                    z = false;
                }
                str7 = "family";
            } else {
                if (lowerCase.length() == 0) {
                    z = false;
                } else {
                    list = C9561zb0.g;
                    if (list instanceof Collection) {
                        it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                str8 = (String) it.next();
                                char[] cArr4 = new char[i3];
                                // fill-array-data instruction
                                cArr4[0] = ' ';
                                cArr4[1] = '-';
                                cArr4[2] = '_';
                                listD0 = AbstractC5868ln2.d0(lowerCase, cArr4, 0, 6);
                                if (!listD0.isEmpty()) {
                                    it2 = listD0.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            continue;
                                        } else if (AbstractC2894ag3.b((String) it2.next(), str8)) {
                                            str9 = "child";
                                        }
                                    }
                                }
                                i3 = 3;
                            } else {
                                list2 = C9561zb0.c;
                                if (list2 instanceof Collection) {
                                    it3 = list2.iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            list3 = C9561zb0.d;
                                            if (list3 instanceof Collection) {
                                                it4 = list3.iterator();
                                                while (true) {
                                                    if (!it4.hasNext()) {
                                                        list4 = C9561zb0.e;
                                                        if (list4 instanceof Collection) {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        list5 = C9561zb0.f;
                                                        if (list5 instanceof Collection) {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        z = false;
                                                        str7 = "other";
                                                    } else if (AbstractC5868ln2.x(lowerCase, (String) it4.next(), false)) {
                                                        str9 = "colleague";
                                                    }
                                                }
                                            } else {
                                                it4 = list3.iterator();
                                                while (true) {
                                                    if (!it4.hasNext()) {
                                                        list4 = C9561zb0.e;
                                                        if (list4 instanceof Collection) {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        list5 = C9561zb0.f;
                                                        if (list5 instanceof Collection) {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        z = false;
                                                        str7 = "other";
                                                    } else if (AbstractC5868ln2.x(lowerCase, (String) it4.next(), false)) {
                                                        str9 = "colleague";
                                                    }
                                                }
                                            }
                                        } else if (AbstractC5868ln2.x(lowerCase, (String) it3.next(), false)) {
                                            str9 = "partner";
                                        }
                                    }
                                } else {
                                    it3 = list2.iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            list3 = C9561zb0.d;
                                            if (list3 instanceof Collection) {
                                                it4 = list3.iterator();
                                                while (true) {
                                                    if (!it4.hasNext()) {
                                                        list4 = C9561zb0.e;
                                                        if (list4 instanceof Collection) {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        list5 = C9561zb0.f;
                                                        if (list5 instanceof Collection) {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        z = false;
                                                        str7 = "other";
                                                    } else if (AbstractC5868ln2.x(lowerCase, (String) it4.next(), false)) {
                                                        str9 = "colleague";
                                                    }
                                                }
                                            } else {
                                                it4 = list3.iterator();
                                                while (true) {
                                                    if (!it4.hasNext()) {
                                                        list4 = C9561zb0.e;
                                                        if (list4 instanceof Collection) {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        list5 = C9561zb0.f;
                                                        if (list5 instanceof Collection) {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        z = false;
                                                        str7 = "other";
                                                    } else if (AbstractC5868ln2.x(lowerCase, (String) it4.next(), false)) {
                                                        str9 = "colleague";
                                                    }
                                                }
                                            }
                                        } else if (AbstractC5868ln2.x(lowerCase, (String) it3.next(), false)) {
                                            str9 = "partner";
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                str8 = (String) it.next();
                                char[] cArr5 = new char[i3];
                                // fill-array-data instruction
                                cArr5[0] = ' ';
                                cArr5[1] = '-';
                                cArr5[2] = '_';
                                listD0 = AbstractC5868ln2.d0(lowerCase, cArr5, 0, 6);
                                if (!listD0.isEmpty()) {
                                    it2 = listD0.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            continue;
                                        } else if (AbstractC2894ag3.b((String) it2.next(), str8)) {
                                            str9 = "child";
                                        }
                                    }
                                }
                                i3 = 3;
                            } else {
                                list2 = C9561zb0.c;
                                if (list2 instanceof Collection) {
                                    it3 = list2.iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            list3 = C9561zb0.d;
                                            if (list3 instanceof Collection) {
                                                it4 = list3.iterator();
                                                while (true) {
                                                    if (!it4.hasNext()) {
                                                        list4 = C9561zb0.e;
                                                        if (list4 instanceof Collection) {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        list5 = C9561zb0.f;
                                                        if (list5 instanceof Collection) {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        z = false;
                                                        str7 = "other";
                                                    } else if (AbstractC5868ln2.x(lowerCase, (String) it4.next(), false)) {
                                                        str9 = "colleague";
                                                    }
                                                }
                                            } else {
                                                it4 = list3.iterator();
                                                while (true) {
                                                    if (!it4.hasNext()) {
                                                        list4 = C9561zb0.e;
                                                        if (list4 instanceof Collection) {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        list5 = C9561zb0.f;
                                                        if (list5 instanceof Collection) {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        z = false;
                                                        str7 = "other";
                                                    } else if (AbstractC5868ln2.x(lowerCase, (String) it4.next(), false)) {
                                                        str9 = "colleague";
                                                    }
                                                }
                                            }
                                        } else if (AbstractC5868ln2.x(lowerCase, (String) it3.next(), false)) {
                                            str9 = "partner";
                                        }
                                    }
                                } else {
                                    it3 = list2.iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            list3 = C9561zb0.d;
                                            if (list3 instanceof Collection) {
                                                it4 = list3.iterator();
                                                while (true) {
                                                    if (!it4.hasNext()) {
                                                        list4 = C9561zb0.e;
                                                        if (list4 instanceof Collection) {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        list5 = C9561zb0.f;
                                                        if (list5 instanceof Collection) {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        z = false;
                                                        str7 = "other";
                                                    } else if (AbstractC5868ln2.x(lowerCase, (String) it4.next(), false)) {
                                                        str9 = "colleague";
                                                    }
                                                }
                                            } else {
                                                it4 = list3.iterator();
                                                while (true) {
                                                    if (!it4.hasNext()) {
                                                        list4 = C9561zb0.e;
                                                        if (list4 instanceof Collection) {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it5 = list4.iterator();
                                                            while (true) {
                                                                if (it5.hasNext()) {
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it5.next(), false)) {
                                                                        str9 = "friend";
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        list5 = C9561zb0.f;
                                                        if (list5 instanceof Collection) {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            it6 = list5.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    z = false;
                                                                    if (AbstractC5868ln2.x(lowerCase, (String) it6.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        z = false;
                                                        str7 = "other";
                                                    } else if (AbstractC5868ln2.x(lowerCase, (String) it4.next(), false)) {
                                                        str9 = "colleague";
                                                    }
                                                }
                                            }
                                        } else if (AbstractC5868ln2.x(lowerCase, (String) it3.next(), false)) {
                                            str9 = "partner";
                                        }
                                    }
                                }
                            }
                        }
                    }
                    str7 = str9;
                    z = false;
                }
                str7 = "family";
            }
            i = 1;
        }
        C6232n90 c6232n91 = new C6232n90(i, string, str7, z);
        c2544Yl5.getClass();
        c2544Yl5.j(null, c6232n91);
        C7324rE0 c7324rE3 = MainActivity.n0;
        if (MainActivity.o0) {
            C2544Yl2 c2544Yl6 = MainActivity.p0;
            c2544Yl6.getClass();
            c2544Yl6.j(null, "settings_faces_capture");
        } else {
            MayaForegroundService mayaForegroundService4 = i32.b;
            Intent intent2 = new Intent(mayaForegroundService4, (Class<?>) MainActivity.class);
            intent2.addFlags(805306368);
            intent2.putExtra("open_route", "settings_faces_capture");
            mayaForegroundService4.startActivity(intent2);
        }
        str10 = str5;
        i33 = i32;
        jElapsedRealtime = SystemClock.elapsedRealtime() + 3500;
        z2 = zBooleanValue;
        do {
            C2544Yl2 c2544Yl7 = AbstractC6500o90.a;
            if (AbstractC6500o90.b) {
                C7324rE0 c7324rE4 = MainActivity.n0;
                if (!MainActivity.o0) {
                    if (SystemClock.elapsedRealtime() < jElapsedRealtime) {
                        c3793e31.R = i33;
                        c3793e31.S = str10;
                        c3793e31.T = null;
                        c3793e31.U = null;
                        c3793e31.V = z2;
                        c3793e31.W = jElapsedRealtime;
                        c3793e31.Z = 3;
                    }
                }
            } else if (SystemClock.elapsedRealtime() < jElapsedRealtime) {
                c3793e31.R = i33;
                c3793e31.S = str10;
                c3793e31.T = null;
                c3793e31.U = null;
                c3793e31.V = z2;
                c3793e31.W = jElapsedRealtime;
                c3793e31.Z = 3;
            }
            if (AbstractC6500o90.b) {
                C7324rE0 c7324rE5 = MainActivity.n0;
                if (MainActivity.o0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            } else {
                z3 = false;
            }
            MayaForegroundService mayaForegroundService5 = i33.b;
            GD0 gd1 = MayaForegroundService.T5;
            zU2 = mayaForegroundService5.u2();
            File file2 = AbstractC3806e6.a;
            AbstractC8442vP2.j(AbstractC2868ab2.d("FACE enrol screen shown=", " owner=", " camera=", z3, z2), zU2);
            if (z3) {
                long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                c2020Tk2 = i33.a;
                if (c2020Tk2 != null) {
                    c2020Tk2.g(null);
                }
                i2 = 0;
                i33.a = AbstractC5030if3.f(i33.b.O, null, 0, new C4329g31(i33, jElapsedRealtime3, z2, str10, null), 3);
            } else {
                i2 = 0;
            }
            if (z3) {
                return new C0111Bb0("Screen nahi khul payi — user ko bolo Maya app khole, Settings → Advanced → Faces me 'Mera face add karo' dabaye.", "blocked_by_os", false);
            }
            mayaForegroundService = i33.b;
            if (zU2) {
                strI2 = "";
            } else {
                mayaForegroundService.getClass();
                strI2 = MayaForegroundService.I2("serviceFaceEnrolNoCamera", new C5911ly1[i2]);
                if (strI2 == null) {
                    strI2 = "";
                }
            }
            C5911ly1 c5911ly2 = new C5911ly1("camera", strI2);
            if (!z2) {
                i33.b.getClass();
                strI4 = MayaForegroundService.I2("serviceFaceEnrolPerson", new C5911ly1[0]);
                if (strI4 != null) {
                    str11 = strI4;
                }
            }
            C5911ly1[] c5911ly1Arr2 = {c5911ly2, new C5911ly1("person", str11)};
            mayaForegroundService.getClass();
            strI3 = MayaForegroundService.I2("serviceFaceEnrolSteps", c5911ly1Arr2);
            if (strI3 == null) {
                strI3 = "Chehra save karne ki screen khul gayi. User ko bolo screen jo kahe wo kare. Screen pe 'Saved' aane se pehle 'save ho gaya' mat bolna.";
            }
            return new C0111Bb0(strI3, null, true);
        } while (R03.b(100L, c3793e31) != xu);
        return xu;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0203 A[Catch: all -> 0x0201, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:86:0x01d7, B:89:0x01df, B:91:0x01e7, B:93:0x01f2, B:95:0x01f8, B:100:0x0203), top: B:120:0x01d7 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0218 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x021a  */
    /* JADX WARN: Code duplicated, block: B:106:0x0225  */
    /* JADX WARN: Code duplicated, block: B:108:0x0238  */
    /* JADX WARN: Code duplicated, block: B:110:0x023c  */
    /* JADX WARN: Code duplicated, block: B:112:0x0252 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:113:0x0253  */
    /* JADX WARN: Code duplicated, block: B:116:0x026d  */
    /* JADX WARN: Code duplicated, block: B:120:0x01d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x014b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x00e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:44:0x0101  */
    /* JADX WARN: Code duplicated, block: B:46:0x0104  */
    /* JADX WARN: Code duplicated, block: B:47:0x0118  */
    /* JADX WARN: Code duplicated, block: B:49:0x011b  */
    /* JADX WARN: Code duplicated, block: B:52:0x013e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x0140  */
    /* JADX WARN: Code duplicated, block: B:57:0x0151 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:59:0x0153  */
    /* JADX WARN: Code duplicated, block: B:66:0x016c  */
    /* JADX WARN: Code duplicated, block: B:72:0x0172  */
    /* JADX WARN: Code duplicated, block: B:74:0x0177  */
    /* JADX WARN: Code duplicated, block: B:76:0x019c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:77:0x019d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:82:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:88:0x01dd A[ADDED_TO_REGION] */
    public final Object d(InterfaceC4174fU interfaceC4174fU, String str, boolean z) {
        C4597h31 c4597h31;
        C9561zb0 c9561zb0;
        String str2;
        boolean z2;
        I31 i31;
        I31 i32;
        boolean z3;
        C1404Nm2 c1404Nm2B;
        Long lValueOf;
        InterfaceC4174fU interfaceC4174fU2;
        I31 i33;
        I31 i34;
        C9561zb0 c9561zb1;
        boolean z4;
        Object objW;
        C1404Nm2 c1404Nm2;
        boolean z5;
        I31 i35;
        C9561zb0 c9561zb2;
        LW1 lw1;
        String str3;
        C4735ha0 c4735ha0;
        List list;
        List list2;
        String strE;
        Iterator it;
        Object next;
        C1404Nm2 c1404Nm3;
        boolean z6;
        LW1 lw2;
        String str4;
        long j;
        long jCurrentTimeMillis;
        Object c4199fa0;
        ExecutorC8203uX executorC8203uX;
        C5131j31 c5131j31;
        I31 i36;
        String strE2;
        if (interfaceC4174fU instanceof C4597h31) {
            c4597h31 = (C4597h31) interfaceC4174fU;
            int i = c4597h31.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4597h31.X = i - Integer.MIN_VALUE;
            } else {
                c4597h31 = new C4597h31(this, interfaceC4174fU);
            }
        } else {
            c4597h31 = new C4597h31(this, interfaceC4174fU);
        }
        Object objH = c4597h31.V;
        XU xu = XU.O;
        int i2 = c4597h31.X;
        if (i2 != 0) {
            if (i2 == 1) {
                z2 = c4597h31.U;
                c9561zb0 = (C9561zb0) c4597h31.T;
                str2 = (String) c4597h31.S;
                i31 = c4597h31.R;
                Gg3.i(objH);
            } else if (i2 == 2) {
                boolean z7 = c4597h31.U;
                C9561zb0 c9561zb3 = (C9561zb0) c4597h31.T;
                String str5 = (String) c4597h31.S;
                I31 i37 = c4597h31.R;
                Gg3.i(objH);
                z3 = z7;
                c9561zb0 = c9561zb3;
                i32 = i37;
                str2 = str5;
                if (((Boolean) objH).booleanValue()) {
                    c9561zb0.getClass();
                    it = C9561zb0.j.iterator();
                    do {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!AbstractC2894ag3.b(((C1404Nm2) next).c, "boss"));
                    c1404Nm2B = (C1404Nm2) next;
                } else {
                    c9561zb0.getClass();
                    c1404Nm2B = C9561zb0.b(str2);
                }
                if (c1404Nm2B == null) {
                    c9561zb0.getClass();
                    list = C9561zb0.j;
                    if (!list.isEmpty()) {
                        list2 = list;
                    } else {
                        list2 = null;
                    }
                    if (list2 != null) {
                        strE = AbstractC6079mb1.e(" Saved: ", AbstractC6552oM.Q(list2, null, null, null, C6724p01.W, 31), ".");
                    } else {
                        strE = null;
                    }
                    if (strE == null) {
                        strE = "";
                    }
                    String str6 = "'" + str2 + "' naam se koi chehra saved nahi hai." + strE;
                    i32.getClass();
                    return new C0111Bb0(str6, "not_found", false);
                }
                if (z3) {
                    lw1 = i32.b.S4;
                    str3 = c1404Nm2B.a;
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    synchronized (lw1) {
                        c4735ha0 = (C4735ha0) lw1.P;
                        if (c4735ha0 == null) {
                            lValueOf = null;
                        } else {
                            lValueOf = Long.valueOf(c4735ha0.b);
                            if (AbstractC2894ag3.b(c4735ha0.a, str3) || jCurrentTimeMillis2 - c4735ha0.c > 120000) {
                                lValueOf = null;
                            }
                        }
                    }
                } else {
                    lValueOf = null;
                }
                if (lValueOf != null) {
                    long jLongValue = lValueOf.longValue();
                    i34 = i32;
                    c4597h31.R = i34;
                    c4597h31.S = c9561zb0;
                    c4597h31.T = c1404Nm2B;
                    c4597h31.U = z3;
                    c4597h31.X = 3;
                    c9561zb1 = c9561zb0;
                    z4 = z3;
                    interfaceC4174fU2 = null;
                    objW = Rg3.w("forget_face", jLongValue, 0L, c4597h31, 28);
                    if (objW == xu) {
                        return xu;
                    }
                    c1404Nm2 = c1404Nm2B;
                    objH = objW;
                    z5 = z4;
                    i35 = i34;
                    c9561zb2 = c9561zb1;
                    z3 = z5;
                    if (((Boolean) objH).booleanValue()) {
                        c1404Nm2B = c1404Nm2;
                        I31 i38 = i35;
                        c9561zb0 = c9561zb2;
                        i33 = i38;
                    } else {
                        c1404Nm3 = c1404Nm2;
                        z6 = false;
                        I31 i39 = i35;
                        c9561zb0 = c9561zb2;
                        i33 = i39;
                    }
                    lw2 = i33.b.S4;
                    str4 = c1404Nm3.a;
                    j = C4133fJ2.b.get();
                    jCurrentTimeMillis = System.currentTimeMillis();
                    synchronized (lw2) {
                        C4735ha0 c4735ha1 = (C4735ha0) lw2.P;
                        if (z3) {
                            lw2.P = new C4735ha0(j, jCurrentTimeMillis, str4);
                            c4199fa0 = new C4199fa0(str4);
                        } else {
                            lw2.P = new C4735ha0(j, jCurrentTimeMillis, str4);
                            c4199fa0 = new C4199fa0(str4);
                        }
                        if (c4199fa0 instanceof C4199fa0) {
                            if (z6) {
                                strE2 = AbstractC6079mb1.e("Pehle poochho: '", c1404Nm3.b, " ka saved chehra phone se mita du?' User haan bole tabhi isi tool ko confirmed=true ke saath dobara call karo.");
                            } else {
                                strE2 = AbstractC6079mb1.e("Abhi kuch NAHI mitaya: '", c1404Nm3.b, " ka chehra mita du?' ke baad user ki koi nayi baat abhi tak nahi aayi. Sawal dobara mat poochho; unke saaf 'haan' ke baad hi confirmed=true ke saath dobara call karo.");
                            }
                            return new C0111Bb0(strE2, "needs_input", false);
                        }
                        if (!(c4199fa0 instanceof C4467ga0)) {
                            throw new C6288nN();
                        }
                        executorC8203uX = AbstractC5651l00.b;
                        c5131j31 = new C5131j31(c9561zb0, c1404Nm3, interfaceC4174fU2);
                        c4597h31.R = i33;
                        c4597h31.S = c1404Nm3;
                        c4597h31.T = interfaceC4174fU2;
                        c4597h31.X = 4;
                        if (AbstractC5030if3.h(executorC8203uX, c5131j31, c4597h31) == xu) {
                            return xu;
                        }
                        i36 = i33;
                    }
                } else {
                    interfaceC4174fU2 = null;
                    i33 = i32;
                }
                c1404Nm3 = c1404Nm2B;
                z6 = true;
                lw2 = i33.b.S4;
                str4 = c1404Nm3.a;
                j = C4133fJ2.b.get();
                jCurrentTimeMillis = System.currentTimeMillis();
                synchronized (lw2) {
                    C4735ha0 c4735ha2 = (C4735ha0) lw2.P;
                    if (z3) {
                        lw2.P = new C4735ha0(j, jCurrentTimeMillis, str4);
                        c4199fa0 = new C4199fa0(str4);
                    } else {
                        lw2.P = new C4735ha0(j, jCurrentTimeMillis, str4);
                        c4199fa0 = new C4199fa0(str4);
                    }
                    if (c4199fa0 instanceof C4199fa0) {
                        if (z6) {
                            strE2 = AbstractC6079mb1.e("Abhi kuch NAHI mitaya: '", c1404Nm3.b, " ka chehra mita du?' ke baad user ki koi nayi baat abhi tak nahi aayi. Sawal dobara mat poochho; unke saaf 'haan' ke baad hi confirmed=true ke saath dobara call karo.");
                        } else {
                            strE2 = AbstractC6079mb1.e("Pehle poochho: '", c1404Nm3.b, " ka saved chehra phone se mita du?' User haan bole tabhi isi tool ko confirmed=true ke saath dobara call karo.");
                        }
                        return new C0111Bb0(strE2, "needs_input", false);
                    }
                    if (!(c4199fa0 instanceof C4467ga0)) {
                        throw new C6288nN();
                    }
                    executorC8203uX = AbstractC5651l00.b;
                    c5131j31 = new C5131j31(c9561zb0, c1404Nm3, interfaceC4174fU2);
                    c4597h31.R = i33;
                    c4597h31.S = c1404Nm3;
                    c4597h31.T = interfaceC4174fU2;
                    c4597h31.X = 4;
                    if (AbstractC5030if3.h(executorC8203uX, c5131j31, c4597h31) == xu) {
                        return xu;
                    }
                    i36 = i33;
                }
            } else if (i2 == 3) {
                z5 = c4597h31.U;
                c1404Nm2 = (C1404Nm2) c4597h31.T;
                c9561zb2 = (C9561zb0) c4597h31.S;
                i35 = c4597h31.R;
                Gg3.i(objH);
                interfaceC4174fU2 = null;
                z3 = z5;
                if (((Boolean) objH).booleanValue()) {
                    c1404Nm2B = c1404Nm2;
                    I31 i310 = i35;
                    c9561zb0 = c9561zb2;
                    i33 = i310;
                    c1404Nm3 = c1404Nm2B;
                    z6 = true;
                } else {
                    c1404Nm3 = c1404Nm2;
                    z6 = false;
                    I31 i311 = i35;
                    c9561zb0 = c9561zb2;
                    i33 = i311;
                }
                lw2 = i33.b.S4;
                str4 = c1404Nm3.a;
                j = C4133fJ2.b.get();
                jCurrentTimeMillis = System.currentTimeMillis();
                synchronized (lw2) {
                    C4735ha0 c4735ha3 = (C4735ha0) lw2.P;
                    if (z3 || c4735ha3 == null || !AbstractC2894ag3.b(c4735ha3.a, str4) || jCurrentTimeMillis - c4735ha3.c > 120000 || j <= c4735ha3.b) {
                        lw2.P = new C4735ha0(j, jCurrentTimeMillis, str4);
                        c4199fa0 = new C4199fa0(str4);
                    } else {
                        lw2.P = interfaceC4174fU2;
                        c4199fa0 = new C4467ga0(str4);
                    }
                }
                if (c4199fa0 instanceof C4199fa0) {
                    if (z6) {
                        strE2 = AbstractC6079mb1.e("Abhi kuch NAHI mitaya: '", c1404Nm3.b, " ka chehra mita du?' ke baad user ki koi nayi baat abhi tak nahi aayi. Sawal dobara mat poochho; unke saaf 'haan' ke baad hi confirmed=true ke saath dobara call karo.");
                    } else {
                        strE2 = AbstractC6079mb1.e("Pehle poochho: '", c1404Nm3.b, " ka saved chehra phone se mita du?' User haan bole tabhi isi tool ko confirmed=true ke saath dobara call karo.");
                    }
                    return new C0111Bb0(strE2, "needs_input", false);
                }
                if (!(c4199fa0 instanceof C4467ga0)) {
                    throw new C6288nN();
                }
                executorC8203uX = AbstractC5651l00.b;
                c5131j31 = new C5131j31(c9561zb0, c1404Nm3, interfaceC4174fU2);
                c4597h31.R = i33;
                c4597h31.S = c1404Nm3;
                c4597h31.T = interfaceC4174fU2;
                c4597h31.X = 4;
                if (AbstractC5030if3.h(executorC8203uX, c5131j31, c4597h31) == xu) {
                    return xu;
                }
                i36 = i33;
            } else {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c1404Nm3 = (C1404Nm2) c4597h31.S;
                i36 = c4597h31.R;
                Gg3.i(objH);
            }
            return g(i36, true, c1404Nm3.b + " ka chehra phone se mita diya.");
        }
        Gg3.i(objH);
        c9561zb0 = C9561zb0.a;
        ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
        C4865i31 c4865i31 = new C4865i31(this.b, null);
        c4597h31.R = this;
        str2 = str;
        c4597h31.S = str2;
        c4597h31.T = c9561zb0;
        c4597h31.U = z;
        c4597h31.X = 1;
        if (AbstractC5030if3.h(executorC8203uX2, c4865i31, c4597h31) == xu) {
            return xu;
        }
        z2 = z;
        i31 = this;
        c4597h31.R = i31;
        c4597h31.S = str2;
        c4597h31.T = c9561zb0;
        c4597h31.U = z2;
        c4597h31.X = 2;
        objH = i31.h(c4597h31, str2, true);
        if (objH == xu) {
            return xu;
        }
        i32 = i31;
        z3 = z2;
        if (((Boolean) objH).booleanValue()) {
            c9561zb0.getClass();
            it = C9561zb0.j.iterator();
            do {
                if (it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!AbstractC2894ag3.b(((C1404Nm2) next).c, "boss"));
            c1404Nm2B = (C1404Nm2) next;
        } else {
            c9561zb0.getClass();
            c1404Nm2B = C9561zb0.b(str2);
        }
        if (c1404Nm2B == null) {
            c9561zb0.getClass();
            list = C9561zb0.j;
            if (!list.isEmpty()) {
                list2 = list;
            } else {
                list2 = null;
            }
            if (list2 != null) {
                strE = AbstractC6079mb1.e(" Saved: ", AbstractC6552oM.Q(list2, null, null, null, C6724p01.W, 31), ".");
            } else {
                strE = null;
            }
            if (strE == null) {
                strE = "";
            }
            String str7 = "'" + str2 + "' naam se koi chehra saved nahi hai." + strE;
            i32.getClass();
            return new C0111Bb0(str7, "not_found", false);
        }
        if (z3) {
            lw1 = i32.b.S4;
            str3 = c1404Nm2B.a;
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            synchronized (lw1) {
                c4735ha0 = (C4735ha0) lw1.P;
                if (c4735ha0 == null) {
                    lValueOf = null;
                } else {
                    lValueOf = Long.valueOf(c4735ha0.b);
                    if (AbstractC2894ag3.b(c4735ha0.a, str3)) {
                        lValueOf = null;
                    } else {
                        lValueOf = null;
                    }
                }
            }
        } else {
            lValueOf = null;
        }
        if (lValueOf != null) {
            long jLongValue2 = lValueOf.longValue();
            i34 = i32;
            c4597h31.R = i34;
            c4597h31.S = c9561zb0;
            c4597h31.T = c1404Nm2B;
            c4597h31.U = z3;
            c4597h31.X = 3;
            c9561zb1 = c9561zb0;
            z4 = z3;
            interfaceC4174fU2 = null;
            objW = Rg3.w("forget_face", jLongValue2, 0L, c4597h31, 28);
            if (objW == xu) {
                return xu;
            }
            c1404Nm2 = c1404Nm2B;
            objH = objW;
            z5 = z4;
            i35 = i34;
            c9561zb2 = c9561zb1;
            z3 = z5;
            if (((Boolean) objH).booleanValue()) {
                c1404Nm2B = c1404Nm2;
                I31 i312 = i35;
                c9561zb0 = c9561zb2;
                i33 = i312;
            } else {
                c1404Nm3 = c1404Nm2;
                z6 = false;
                I31 i313 = i35;
                c9561zb0 = c9561zb2;
                i33 = i313;
            }
            lw2 = i33.b.S4;
            str4 = c1404Nm3.a;
            j = C4133fJ2.b.get();
            jCurrentTimeMillis = System.currentTimeMillis();
            synchronized (lw2) {
                C4735ha0 c4735ha4 = (C4735ha0) lw2.P;
                if (z3) {
                    lw2.P = new C4735ha0(j, jCurrentTimeMillis, str4);
                    c4199fa0 = new C4199fa0(str4);
                } else {
                    lw2.P = new C4735ha0(j, jCurrentTimeMillis, str4);
                    c4199fa0 = new C4199fa0(str4);
                }
                if (c4199fa0 instanceof C4199fa0) {
                    if (z6) {
                        strE2 = AbstractC6079mb1.e("Abhi kuch NAHI mitaya: '", c1404Nm3.b, " ka chehra mita du?' ke baad user ki koi nayi baat abhi tak nahi aayi. Sawal dobara mat poochho; unke saaf 'haan' ke baad hi confirmed=true ke saath dobara call karo.");
                    } else {
                        strE2 = AbstractC6079mb1.e("Pehle poochho: '", c1404Nm3.b, " ka saved chehra phone se mita du?' User haan bole tabhi isi tool ko confirmed=true ke saath dobara call karo.");
                    }
                    return new C0111Bb0(strE2, "needs_input", false);
                }
                if (!(c4199fa0 instanceof C4467ga0)) {
                    throw new C6288nN();
                }
                executorC8203uX = AbstractC5651l00.b;
                c5131j31 = new C5131j31(c9561zb0, c1404Nm3, interfaceC4174fU2);
                c4597h31.R = i33;
                c4597h31.S = c1404Nm3;
                c4597h31.T = interfaceC4174fU2;
                c4597h31.X = 4;
                if (AbstractC5030if3.h(executorC8203uX, c5131j31, c4597h31) == xu) {
                    return xu;
                }
                i36 = i33;
                return g(i36, true, c1404Nm3.b + " ka chehra phone se mita diya.");
            }
        }
        interfaceC4174fU2 = null;
        i33 = i32;
        c1404Nm3 = c1404Nm2B;
        z6 = true;
        lw2 = i33.b.S4;
        str4 = c1404Nm3.a;
        j = C4133fJ2.b.get();
        jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (lw2) {
            C4735ha0 c4735ha5 = (C4735ha0) lw2.P;
            if (z3) {
                lw2.P = new C4735ha0(j, jCurrentTimeMillis, str4);
                c4199fa0 = new C4199fa0(str4);
            } else {
                lw2.P = new C4735ha0(j, jCurrentTimeMillis, str4);
                c4199fa0 = new C4199fa0(str4);
            }
            if (c4199fa0 instanceof C4199fa0) {
                if (z6) {
                    strE2 = AbstractC6079mb1.e("Abhi kuch NAHI mitaya: '", c1404Nm3.b, " ka chehra mita du?' ke baad user ki koi nayi baat abhi tak nahi aayi. Sawal dobara mat poochho; unke saaf 'haan' ke baad hi confirmed=true ke saath dobara call karo.");
                } else {
                    strE2 = AbstractC6079mb1.e("Pehle poochho: '", c1404Nm3.b, " ka saved chehra phone se mita du?' User haan bole tabhi isi tool ko confirmed=true ke saath dobara call karo.");
                }
                return new C0111Bb0(strE2, "needs_input", false);
            }
            if (!(c4199fa0 instanceof C4467ga0)) {
                throw new C6288nN();
            }
            executorC8203uX = AbstractC5651l00.b;
            c5131j31 = new C5131j31(c9561zb0, c1404Nm3, interfaceC4174fU2);
            c4597h31.R = i33;
            c4597h31.S = c1404Nm3;
            c4597h31.T = interfaceC4174fU2;
            c4597h31.X = 4;
            if (AbstractC5030if3.h(executorC8203uX, c5131j31, c4597h31) == xu) {
                return xu;
            }
            i36 = i33;
            return g(i36, true, c1404Nm3.b + " ka chehra phone se mita diya.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(InterfaceC4174fU interfaceC4174fU) {
        C5399k31 c5399k31;
        I31 i31;
        if (interfaceC4174fU instanceof C5399k31) {
            c5399k31 = (C5399k31) interfaceC4174fU;
            int i = c5399k31.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5399k31.U = i - Integer.MIN_VALUE;
            } else {
                c5399k31 = new C5399k31(this, interfaceC4174fU);
            }
        } else {
            c5399k31 = new C5399k31(this, interfaceC4174fU);
        }
        Object objH = c5399k31.S;
        XU xu = XU.O;
        int i2 = c5399k31.U;
        if (i2 == 0) {
            Gg3.i(objH);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C5667l31 c5667l31 = new C5667l31(this.b, null);
            c5399k31.R = this;
            c5399k31.U = 1;
            objH = AbstractC5030if3.h(executorC8203uX, c5667l31, c5399k31);
            if (objH == xu) {
                return xu;
            }
            i31 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i31 = c5399k31.R;
            Gg3.i(objH);
        }
        List list = (List) objH;
        if (!list.isEmpty()) {
            return g(i31, true, "Saved chehre: " + AbstractC6552oM.Q(list, ", ", null, null, C6724p01.X, 30) + ". Inhe pehchanne ke liye 'mujhe pehchano' / 'ye kaun hai'; hatane ke liye '<naam> ka chehra bhool jao'.");
        }
        i31.getClass();
        GD0 gd0 = MayaForegroundService.T5;
        i31.b.getClass();
        String strI2 = MayaForegroundService.I2("serviceFaceExplain", new C5911ly1[0]);
        if (strI2 == null) {
            strI2 = "Abhi koi chehra save nahi hai. User ko bolo 'mera chehra save karo' (enroll_face). Kisi ka naam guess mat karo.";
        }
        return new C0111Bb0(strI2, "nothing_to_do", true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(List list, InterfaceC4174fU interfaceC4174fU) {
        C5935m31 c5935m31;
        if (interfaceC4174fU instanceof C5935m31) {
            c5935m31 = (C5935m31) interfaceC4174fU;
            int i = c5935m31.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5935m31.T = i - Integer.MIN_VALUE;
            } else {
                c5935m31 = new C5935m31(this, interfaceC4174fU);
            }
        } else {
            c5935m31 = new C5935m31(this, interfaceC4174fU);
        }
        Object objH = c5935m31.R;
        XU xu = XU.O;
        int i2 = c5935m31.T;
        if (i2 == 0) {
            Gg3.i(objH);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C6203n31 c6203n31 = new C6203n31(this.b, list, null);
            c5935m31.T = 1;
            objH = AbstractC5030if3.h(executorC8203uX, c6203n31, c5935m31);
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objH);
        }
        List list2 = (List) objH;
        if (list2.isEmpty()) {
            return "";
        }
        int size = list2.size();
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list2, 10));
        int i3 = 0;
        for (Object obj : list2) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            C5911ly1 c5911ly1 = (C5911ly1) obj;
            arrayList.add(i4 + ") " + ((String) c5911ly1.O) + " — " + ((String) c5911ly1.P));
            i3 = i4;
        }
        return AbstractC0094Ax.h(" Sabse nayi ", size, ": ", AbstractC6552oM.Q(arrayList, "; ", null, null, null, 62), ". In me se koi bhi path edit_photo, look_at_file ya whatsapp_send_file ko de sakti ho.");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0192 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x0194  */
    /* JADX WARN: Code duplicated, block: B:102:0x0197  */
    /* JADX WARN: Code duplicated, block: B:105:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:108:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:111:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:120:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:126:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:189:0x0262 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object h(InterfaceC4174fU interfaceC4174fU, String str, boolean z) {
        C6471o31 c6471o31;
        Object nu1;
        boolean z2;
        Set set;
        ArrayList<String> arrayListG;
        int i;
        String str2;
        String str3;
        String strD;
        boolean z3 = true;
        if (interfaceC4174fU instanceof C6471o31) {
            c6471o31 = (C6471o31) interfaceC4174fU;
            int i2 = c6471o31.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6471o31.V = i2 - Integer.MIN_VALUE;
            } else {
                c6471o31 = new C6471o31(this, interfaceC4174fU);
            }
        } else {
            c6471o31 = new C6471o31(this, interfaceC4174fU);
        }
        Object objD = c6471o31.T;
        XU xu = XU.O;
        int i3 = c6471o31.V;
        try {
            if (i3 == 0) {
                Gg3.i(objD);
                C9561zb0 c9561zb0 = C9561zb0.a;
                if (!AbstractC8011tn2.o(str)) {
                    List<C1404Nm2> list = C9561zb0.j;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        for (C1404Nm2 c1404Nm2 : list) {
                            if (!AbstractC2894ag3.b(c1404Nm2.c, "boss") && AbstractC8011tn2.n(c1404Nm2.b, AbstractC5868ln2.s0(str).toString())) {
                                return Boolean.FALSE;
                            }
                        }
                    }
                }
                S72 s72D = S72.g.d(this.b.getApplicationContext());
                c6471o31.R = str;
                c6471o31.S = z;
                c6471o31.V = 1;
                objD = AbstractC7301r83.d(s72D.f, c6471o31);
                if (objD == xu) {
                    return xu;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z = c6471o31.S;
                str = c6471o31.R;
                Gg3.i(objD);
            }
            nu1 = ((C4205fb1) objD).h;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        String str4 = "";
        if (nu1 instanceof NU1) {
            nu1 = "";
        }
        String str5 = (String) nu1;
        if (!z && (strD = UH0.d(UH0.a, 0L, 3)) != null) {
            str4 = strD;
        }
        LQ1 lq1 = AbstractC5269ja0.a;
        Set set2 = MayaForegroundService.H6;
        if (z) {
            z2 = true;
        } else {
            C9561zb0 c9561zb1 = C9561zb0.a;
            if (C9561zb0.d()) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
        if (lowerCase.length() != 0 && !set2.contains(lowerCase)) {
            ArrayList arrayListG2 = AbstractC5269ja0.g(lowerCase);
            ArrayList arrayList = new ArrayList();
            Iterator it = arrayListG2.iterator();
            boolean z4 = false;
            while (true) {
                boolean zHasNext = it.hasNext();
                set = AbstractC5269ja0.D;
                if (!zHasNext) {
                    break;
                }
                Object next = it.next();
                if (z4) {
                    arrayList.add(next);
                } else if (!set.contains((String) next)) {
                    arrayList.add(next);
                    z4 = true;
                }
            }
            ArrayList arrayListG3 = AbstractC5269ja0.g(str5);
            ArrayList arrayList2 = new ArrayList();
            boolean z5 = false;
            for (Object obj : arrayListG3) {
                if (z5) {
                    arrayList2.add(obj);
                } else if (!set.contains((String) obj)) {
                    arrayList2.add(obj);
                    z5 = true;
                }
            }
            if ((!arrayList.isEmpty()) && (!arrayList2.isEmpty())) {
                if (!arrayList.isEmpty()) {
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (AbstractC5269ja0.E.contains((String) it2.next())) {
                            }
                        } else if (!AbstractC6552oM.l0(arrayList2, arrayList.size()).equals(arrayList)) {
                        }
                        if (z2) {
                            z3 = false;
                        } else {
                            arrayListG = AbstractC5269ja0.g(str4);
                            if (AbstractC5269ja0.e(arrayListG, arrayList, set2)) {
                                z3 = false;
                            } else {
                                i = 0;
                                for (String str6 : arrayListG) {
                                    int i4 = i + 1;
                                    str2 = (String) AbstractC6552oM.L(i4, arrayListG);
                                    if (str2 == null) {
                                        if (AbstractC5269ja0.k.contains(str6)) {
                                        }
                                    }
                                    i = i4;
                                }
                                z3 = false;
                            }
                        }
                    }
                } else if (!AbstractC6552oM.l0(arrayList2, arrayList.size()).equals(arrayList) && !AbstractC6552oM.l0(arrayList, arrayList2.size()).equals(arrayList2)) {
                    if (z2) {
                        z3 = false;
                    } else {
                        arrayListG = AbstractC5269ja0.g(str4);
                        if (AbstractC5269ja0.e(arrayListG, arrayList, set2)) {
                            z3 = false;
                        } else {
                            i = 0;
                            while (r11.hasNext()) {
                                int i5 = i + 1;
                                str2 = (String) AbstractC6552oM.L(i5, arrayListG);
                                if (str2 == null) {
                                    if (AbstractC5269ja0.k.contains(str6)) {
                                    }
                                }
                                i = i5;
                            }
                            z3 = false;
                        }
                    }
                }
            } else if (z2) {
                z3 = false;
            } else {
                arrayListG = AbstractC5269ja0.g(str4);
                if (AbstractC5269ja0.e(arrayListG, arrayList, set2)) {
                    z3 = false;
                } else {
                    i = 0;
                    while (r11.hasNext()) {
                        int i6 = i + 1;
                        str2 = (String) AbstractC6552oM.L(i6, arrayListG);
                        if (str2 == null && ((str3 = (String) AbstractC6552oM.L(i + 2, arrayListG)) == null || (!AbstractC5269ja0.m.contains(str3) && !AbstractC5269ja0.L.contains(str3)))) {
                            if ((AbstractC5269ja0.k.contains(str6) && !AbstractC5269ja0.Z.contains(str6) && !AbstractC5269ja0.A.contains(str6) && !AbstractC5269ja0.a0.contains(str6)) || !AbstractC5269ja0.c(str2)) {
                                if (AbstractC5269ja0.j.contains(str6) || AbstractC5269ja0.X.contains(str6)) {
                                    List list2 = AbstractC5269ja0.B;
                                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                        Iterator it3 = list2.iterator();
                                        while (it3.hasNext()) {
                                            if (AbstractC8011tn2.u(str2, (String) it3.next(), false)) {
                                            }
                                        }
                                    }
                                    if (!AbstractC5269ja0.C.contains(str2)) {
                                        List list3 = AbstractC5269ja0.e;
                                        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                            Iterator it4 = list3.iterator();
                                            while (it4.hasNext()) {
                                                if (AbstractC8011tn2.u(str2, (String) it4.next(), false)) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        i = i6;
                    }
                    z3 = false;
                }
            }
        }
        return Boolean.valueOf(z3);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0268  */
    /* JADX WARN: Code duplicated, block: B:102:0x0282 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:103:0x0283  */
    /* JADX WARN: Code duplicated, block: B:106:0x02a2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:107:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:110:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:113:0x02df  */
    /* JADX WARN: Code duplicated, block: B:115:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:117:0x0307  */
    /* JADX WARN: Code duplicated, block: B:119:0x031d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:120:0x031e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0328  */
    /* JADX WARN: Code duplicated, block: B:124:0x0335  */
    /* JADX WARN: Code duplicated, block: B:127:0x0353 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:128:0x0354  */
    /* JADX WARN: Code duplicated, block: B:133:0x0183 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x0187 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x010e  */
    /* JADX WARN: Code duplicated, block: B:42:0x011c  */
    /* JADX WARN: Code duplicated, block: B:44:0x012d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x0139  */
    /* JADX WARN: Code duplicated, block: B:49:0x0142  */
    /* JADX WARN: Code duplicated, block: B:51:0x0150  */
    /* JADX WARN: Code duplicated, block: B:55:0x015a  */
    /* JADX WARN: Code duplicated, block: B:57:0x015e  */
    /* JADX WARN: Code duplicated, block: B:61:0x0166  */
    /* JADX WARN: Code duplicated, block: B:64:0x0172  */
    /* JADX WARN: Code duplicated, block: B:67:0x0185 A[LOOP:0: B:62:0x016c->B:67:0x0185, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:71:0x018c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0193 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x0195  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:79:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:82:0x01af  */
    /* JADX WARN: Code duplicated, block: B:83:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:86:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:92:0x020d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:93:0x020e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0240  */
    /* JADX WARN: Code duplicated, block: B:98:0x0257  */
    /* JADX WARN: Instruction removed from duplicated block: B:115:0x02e7, please report this as an issue */
    public final Object i(String str, InterfaceC4174fU interfaceC4174fU) {
        C6739p31 c6739p31;
        Context applicationContext;
        C9561zb0 c9561zb0;
        String str2;
        I31 i31;
        String str3;
        boolean z;
        C1404Nm2 c1404Nm2B;
        C1404Nm2 c1404Nm2;
        C1404Nm2 c1404Nm3;
        Context context;
        I31 i32;
        List list;
        List list2;
        String strE;
        Iterator it;
        Object obj;
        Object next;
        String strD;
        List list3;
        int iIntValue;
        String str4;
        C1404Nm2 c1404Nm4;
        List list4;
        int i;
        MayaForegroundService mayaForegroundService;
        String str5;
        Object obj2;
        C1404Nm2 c1404Nm5;
        int i2;
        String str6;
        int size;
        Object objF;
        int i3;
        int i4;
        int i5;
        int i6;
        I31 i33;
        String str7;
        boolean zBooleanValue;
        String strL;
        Object objF2;
        boolean z2;
        String str8;
        I31 i34;
        if (interfaceC4174fU instanceof C6739p31) {
            c6739p31 = (C6739p31) interfaceC4174fU;
            int i7 = c6739p31.c0;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                c6739p31.c0 = i7 - Integer.MIN_VALUE;
            } else {
                c6739p31 = new C6739p31(this, interfaceC4174fU);
            }
        } else {
            c6739p31 = new C6739p31(this, interfaceC4174fU);
        }
        Object objH = c6739p31.a0;
        XU xu = XU.O;
        switch (c6739p31.c0) {
            case 0:
                Gg3.i(objH);
                applicationContext = this.b.getApplicationContext();
                int i8 = Build.VERSION.SDK_INT;
                if (i8 < 34 ? i8 < 33 ? AbstractC4986iW.d(applicationContext, "android.permission.READ_EXTERNAL_STORAGE") != 0 : AbstractC4986iW.d(applicationContext, "android.permission.READ_MEDIA_IMAGES") != 0 : !(AbstractC4986iW.d(applicationContext, "android.permission.READ_MEDIA_IMAGES") == 0 || AbstractC4986iW.d(applicationContext, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") == 0)) {
                    return new C0111Bb0("Gallery ki photos padhne ki permission nahi hai. User ko bolo Settings → Advanced → Permissions me Photos allow kare.", "needs_input", false);
                }
                C9561zb0 c9561zb1 = C9561zb0.a;
                ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                C7007q31 c7007q31 = new C7007q31(applicationContext, null);
                c6739p31.R = this;
                c6739p31.S = str;
                c6739p31.T = applicationContext;
                c6739p31.U = c9561zb1;
                c6739p31.c0 = 1;
                if (AbstractC5030if3.h(executorC8203uX, c7007q31, c6739p31) == xu) {
                    return xu;
                }
                c9561zb0 = c9561zb1;
                str2 = str;
                i31 = this;
                if (!AbstractC6078mb0.g(applicationContext)) {
                    AbstractC6078mb0.c(applicationContext);
                    i31.getClass();
                    return new C0111Bb0("Chehra pehchanne ka model abhi download ho raha hai — ek-do minute me dobara poochhna.", "needs_input", false);
                }
                c6739p31.R = i31;
                c6739p31.S = str2;
                c6739p31.T = applicationContext;
                c6739p31.U = c9561zb0;
                c6739p31.c0 = 2;
                objH = i31.h(c6739p31, str2, false);
                if (objH == xu) {
                    return xu;
                }
                if (!((Boolean) objH).booleanValue()) {
                    c9561zb0.getClass();
                    if (C9561zb0.b(str2) == null) {
                        LQ1 lq1 = AbstractC5269ja0.a;
                        str3 = " ki ";
                        strD = UH0.d(UH0.a, 0L, 3);
                        if (strD == null) {
                            strD = "";
                        }
                        if (AbstractC5269ja0.a(str2, strD, MayaForegroundService.H6)) {
                        }
                        c9561zb0.getClass();
                        if (z) {
                            it = C9561zb0.j.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (AbstractC2894ag3.b(((C1404Nm2) next).c, "boss")) {
                                        obj = next;
                                    }
                                } else {
                                    obj = null;
                                }
                            }
                            c1404Nm2B = (C1404Nm2) obj;
                        } else {
                            c1404Nm2B = C9561zb0.b(str2);
                        }
                        c1404Nm2 = c1404Nm2B;
                        if (c1404Nm2 == null) {
                            if (!z) {
                                c9561zb0.getClass();
                                if (!C9561zb0.j.isEmpty()) {
                                    list = C9561zb0.j;
                                    if (!list.isEmpty()) {
                                        list2 = list;
                                    } else {
                                        list2 = null;
                                    }
                                    if (list2 != null) {
                                        strE = AbstractC6079mb1.e(" Saved: ", AbstractC6552oM.Q(list2, null, null, null, C6724p01.Y, 31), ".");
                                    } else {
                                        strE = null;
                                    }
                                    StringBuilder sbN = AbstractC0094Ax.n("'", str2, "' naam se koi chehra saved nahi hai, isliye unki photos nahi dhoondh sakti.", strE != null ? strE : "", " Unka chehra save karne ke liye: '");
                                    sbN.append(str2);
                                    sbN.append(" ka chehra save karo' (wo saamne hon).");
                                    String string = sbN.toString();
                                    i31.getClass();
                                    return new C0111Bb0(string, "not_found", false);
                                }
                            }
                            i31.getClass();
                            return new C0111Bb0("User ka apna chehra abhi saved nahi hai, isliye photos me kisi ko nahi dhoondh sakti. Bolo: pehle 'mera chehra save karo' (1 minute, 5 views), phir 'meri photos dikhao' kaam karega.", "needs_input", false);
                        }
                        ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
                        C7274r31 c7274r31 = new C7274r31(applicationContext, c1404Nm2, null);
                        c6739p31.R = i31;
                        c6739p31.S = applicationContext;
                        c6739p31.T = c1404Nm2;
                        c6739p31.U = null;
                        c6739p31.c0 = 3;
                        objH = AbstractC5030if3.h(executorC8203uX2, c7274r31, c6739p31);
                        if (objH == xu) {
                            return xu;
                        }
                        c1404Nm3 = c1404Nm2;
                        context = applicationContext;
                        i32 = i31;
                        C5911ly1 c5911ly1 = (C5911ly1) objH;
                        list3 = (List) c5911ly1.O;
                        iIntValue = ((Number) c5911ly1.P).intValue();
                        File file = AbstractC3806e6.a;
                        AbstractC3806e6.c("FACE photos-of found=" + list3.size() + " pending=" + iIntValue);
                        if (iIntValue > 0) {
                            str4 = str3;
                            if (list3.isEmpty()) {
                                String str9 = "Gallery ki nayi 1500 photos me " + c1404Nm3.b + " ki koi photo nahi mili.";
                                i32.getClass();
                                return new C0111Bb0(str9, "nothing_to_do", true);
                            }
                            MayaForegroundService mayaForegroundService2 = i32.b;
                            String str10 = c1404Nm3.a;
                            c6739p31.R = i32;
                            c6739p31.S = c1404Nm3;
                            c6739p31.T = list3;
                            c6739p31.c0 = 6;
                            GD0 gd0 = MayaForegroundService.T5;
                            objH = mayaForegroundService2.t3(str10, null, c6739p31);
                            if (objH == xu) {
                                return xu;
                            }
                            c1404Nm4 = c1404Nm3;
                            list4 = list3;
                            zBooleanValue = ((Boolean) objH).booleanValue();
                            if (zBooleanValue) {
                                strL = AbstractC0707Gu0.l(list4.size(), c1404Nm4.b, str4, " photos mil gayi — screen pe khol di.");
                            } else {
                                strL = AbstractC0707Gu0.l(list4.size(), c1404Nm4.b, str4, " photos mili, par screen nahi khul payi — user Maya app khole, Settings → Advanced → Faces → Face Lock & more me dekh sakte hain.");
                            }
                            c6739p31.R = i32;
                            c6739p31.S = strL;
                            c6739p31.T = null;
                            c6739p31.Z = zBooleanValue;
                            c6739p31.c0 = 7;
                            objF2 = i32.f(list4, c6739p31);
                            if (objF2 == xu) {
                                return xu;
                            }
                            z2 = zBooleanValue;
                            objH = objF2;
                            str8 = strL;
                            i34 = i32;
                            return g(i34, z2, str8 + objH);
                        }
                        C5582kj0 c5582kj0 = C5582kj0.a;
                        C5582kj0.f(context, new C1562Pa0(17, i32.b, c1404Nm3));
                        i = (iIntValue / 240) + 1;
                        if (list3.isEmpty()) {
                            return new C0111Bb0(AbstractC1329Mu.e(iIntValue, i, "Gallery scan shuru kar diya — ", " photos check karni hain (lagbhag ", " minute). Ho jaane pe main khud bata dungi aur photos screen pe khol dungi. Abhi 'mil gayi' mat bolna."), null, true);
                        }
                        mayaForegroundService = i32.b;
                        str5 = c1404Nm3.a;
                        c6739p31.R = i32;
                        c6739p31.S = c1404Nm3;
                        c6739p31.T = list3;
                        c6739p31.V = iIntValue;
                        c6739p31.W = i;
                        c6739p31.c0 = 4;
                        GD0 gd1 = MayaForegroundService.T5;
                        obj2 = null;
                        if (mayaForegroundService.t3(str5, null, c6739p31) == xu) {
                            return xu;
                        }
                        c1404Nm5 = c1404Nm3;
                        i2 = i;
                        str6 = c1404Nm5.b;
                        size = list3.size();
                        c6739p31.R = i32;
                        c6739p31.S = str6;
                        c6739p31.T = obj2;
                        c6739p31.V = 1;
                        c6739p31.W = size;
                        c6739p31.X = iIntValue;
                        c6739p31.Y = i2;
                        c6739p31.c0 = 5;
                        objF = i32.f(list3, c6739p31);
                        if (objF == xu) {
                            return xu;
                        }
                        i3 = i2;
                        i4 = size;
                        i5 = iIntValue;
                        objH = objF;
                        i6 = 1;
                        i33 = i32;
                        str7 = str6;
                        return g(i33, i6 != 0, str7 + str3 + i4 + " photos abhi tak mili, screen pe khol di. Baaki " + i5 + " photos abhi check ho rahi hain (~" + i3 + " min) — ho jaane pe aur mil sakti hain." + objH);
                    }
                    str3 = " ki ";
                    z = false;
                    c9561zb0.getClass();
                    if (z) {
                        it = C9561zb0.j.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (AbstractC2894ag3.b(((C1404Nm2) next).c, "boss")) {
                                    obj = next;
                                }
                            } else {
                                obj = null;
                            }
                        }
                        c1404Nm2B = (C1404Nm2) obj;
                    } else {
                        c1404Nm2B = C9561zb0.b(str2);
                    }
                    c1404Nm2 = c1404Nm2B;
                    if (c1404Nm2 == null) {
                        if (!z) {
                            c9561zb0.getClass();
                            if (!C9561zb0.j.isEmpty()) {
                                list = C9561zb0.j;
                                if (!list.isEmpty()) {
                                    list2 = list;
                                } else {
                                    list2 = null;
                                }
                                if (list2 != null) {
                                    strE = AbstractC6079mb1.e(" Saved: ", AbstractC6552oM.Q(list2, null, null, null, C6724p01.Y, 31), ".");
                                } else {
                                    strE = null;
                                }
                                StringBuilder sbN2 = AbstractC0094Ax.n("'", str2, "' naam se koi chehra saved nahi hai, isliye unki photos nahi dhoondh sakti.", strE != null ? strE : "", " Unka chehra save karne ke liye: '");
                                sbN2.append(str2);
                                sbN2.append(" ka chehra save karo' (wo saamne hon).");
                                String string2 = sbN2.toString();
                                i31.getClass();
                                return new C0111Bb0(string2, "not_found", false);
                            }
                        }
                        i31.getClass();
                        return new C0111Bb0("User ka apna chehra abhi saved nahi hai, isliye photos me kisi ko nahi dhoondh sakti. Bolo: pehle 'mera chehra save karo' (1 minute, 5 views), phir 'meri photos dikhao' kaam karega.", "needs_input", false);
                    }
                    ExecutorC8203uX executorC8203uX3 = AbstractC5651l00.b;
                    C7274r31 c7274r32 = new C7274r31(applicationContext, c1404Nm2, null);
                    c6739p31.R = i31;
                    c6739p31.S = applicationContext;
                    c6739p31.T = c1404Nm2;
                    c6739p31.U = null;
                    c6739p31.c0 = 3;
                    objH = AbstractC5030if3.h(executorC8203uX3, c7274r32, c6739p31);
                    if (objH == xu) {
                        return xu;
                    }
                    c1404Nm3 = c1404Nm2;
                    context = applicationContext;
                    i32 = i31;
                    C5911ly1 c5911ly2 = (C5911ly1) objH;
                    list3 = (List) c5911ly2.O;
                    iIntValue = ((Number) c5911ly2.P).intValue();
                    File file2 = AbstractC3806e6.a;
                    AbstractC3806e6.c("FACE photos-of found=" + list3.size() + " pending=" + iIntValue);
                    if (iIntValue > 0) {
                        str4 = str3;
                        if (list3.isEmpty()) {
                            String str11 = "Gallery ki nayi 1500 photos me " + c1404Nm3.b + " ki koi photo nahi mili.";
                            i32.getClass();
                            return new C0111Bb0(str11, "nothing_to_do", true);
                        }
                        MayaForegroundService mayaForegroundService3 = i32.b;
                        String str12 = c1404Nm3.a;
                        c6739p31.R = i32;
                        c6739p31.S = c1404Nm3;
                        c6739p31.T = list3;
                        c6739p31.c0 = 6;
                        GD0 gd2 = MayaForegroundService.T5;
                        objH = mayaForegroundService3.t3(str12, null, c6739p31);
                        if (objH == xu) {
                            return xu;
                        }
                        c1404Nm4 = c1404Nm3;
                        list4 = list3;
                        zBooleanValue = ((Boolean) objH).booleanValue();
                        if (zBooleanValue) {
                            strL = AbstractC0707Gu0.l(list4.size(), c1404Nm4.b, str4, " photos mil gayi — screen pe khol di.");
                        } else {
                            strL = AbstractC0707Gu0.l(list4.size(), c1404Nm4.b, str4, " photos mili, par screen nahi khul payi — user Maya app khole, Settings → Advanced → Faces → Face Lock & more me dekh sakte hain.");
                        }
                        c6739p31.R = i32;
                        c6739p31.S = strL;
                        c6739p31.T = null;
                        c6739p31.Z = zBooleanValue;
                        c6739p31.c0 = 7;
                        objF2 = i32.f(list4, c6739p31);
                        if (objF2 == xu) {
                            return xu;
                        }
                        z2 = zBooleanValue;
                        objH = objF2;
                        str8 = strL;
                        i34 = i32;
                        return g(i34, z2, str8 + objH);
                    }
                    C5582kj0 c5582kj1 = C5582kj0.a;
                    C5582kj0.f(context, new C1562Pa0(17, i32.b, c1404Nm3));
                    i = (iIntValue / 240) + 1;
                    if (list3.isEmpty()) {
                        return new C0111Bb0(AbstractC1329Mu.e(iIntValue, i, "Gallery scan shuru kar diya — ", " photos check karni hain (lagbhag ", " minute). Ho jaane pe main khud bata dungi aur photos screen pe khol dungi. Abhi 'mil gayi' mat bolna."), null, true);
                    }
                    mayaForegroundService = i32.b;
                    str5 = c1404Nm3.a;
                    c6739p31.R = i32;
                    c6739p31.S = c1404Nm3;
                    c6739p31.T = list3;
                    c6739p31.V = iIntValue;
                    c6739p31.W = i;
                    c6739p31.c0 = 4;
                    GD0 gd3 = MayaForegroundService.T5;
                    obj2 = null;
                    if (mayaForegroundService.t3(str5, null, c6739p31) == xu) {
                        return xu;
                    }
                    c1404Nm5 = c1404Nm3;
                    i2 = i;
                    str6 = c1404Nm5.b;
                    size = list3.size();
                    c6739p31.R = i32;
                    c6739p31.S = str6;
                    c6739p31.T = obj2;
                    c6739p31.V = 1;
                    c6739p31.W = size;
                    c6739p31.X = iIntValue;
                    c6739p31.Y = i2;
                    c6739p31.c0 = 5;
                    objF = i32.f(list3, c6739p31);
                    if (objF == xu) {
                        return xu;
                    }
                    i3 = i2;
                    i4 = size;
                    i5 = iIntValue;
                    objH = objF;
                    i6 = 1;
                    i33 = i32;
                    str7 = str6;
                    if (i6 != 0) {
                    }
                    return g(i33, i6 != 0, str7 + str3 + i4 + " photos abhi tak mili, screen pe khol di. Baaki " + i5 + " photos abhi check ho rahi hain (~" + i3 + " min) — ho jaane pe aur mil sakti hain." + objH);
                }
                str3 = " ki ";
                z = true;
                c9561zb0.getClass();
                if (z) {
                    it = C9561zb0.j.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (AbstractC2894ag3.b(((C1404Nm2) next).c, "boss")) {
                                obj = next;
                            }
                        } else {
                            obj = null;
                        }
                    }
                    c1404Nm2B = (C1404Nm2) obj;
                } else {
                    c1404Nm2B = C9561zb0.b(str2);
                }
                c1404Nm2 = c1404Nm2B;
                if (c1404Nm2 == null) {
                    if (!z) {
                        c9561zb0.getClass();
                        if (!C9561zb0.j.isEmpty()) {
                            list = C9561zb0.j;
                            if (!list.isEmpty()) {
                                list2 = list;
                            } else {
                                list2 = null;
                            }
                            if (list2 != null) {
                                strE = AbstractC6079mb1.e(" Saved: ", AbstractC6552oM.Q(list2, null, null, null, C6724p01.Y, 31), ".");
                            } else {
                                strE = null;
                            }
                            StringBuilder sbN3 = AbstractC0094Ax.n("'", str2, "' naam se koi chehra saved nahi hai, isliye unki photos nahi dhoondh sakti.", strE != null ? strE : "", " Unka chehra save karne ke liye: '");
                            sbN3.append(str2);
                            sbN3.append(" ka chehra save karo' (wo saamne hon).");
                            String string3 = sbN3.toString();
                            i31.getClass();
                            return new C0111Bb0(string3, "not_found", false);
                        }
                    }
                    i31.getClass();
                    return new C0111Bb0("User ka apna chehra abhi saved nahi hai, isliye photos me kisi ko nahi dhoondh sakti. Bolo: pehle 'mera chehra save karo' (1 minute, 5 views), phir 'meri photos dikhao' kaam karega.", "needs_input", false);
                }
                ExecutorC8203uX executorC8203uX4 = AbstractC5651l00.b;
                C7274r31 c7274r33 = new C7274r31(applicationContext, c1404Nm2, null);
                c6739p31.R = i31;
                c6739p31.S = applicationContext;
                c6739p31.T = c1404Nm2;
                c6739p31.U = null;
                c6739p31.c0 = 3;
                objH = AbstractC5030if3.h(executorC8203uX4, c7274r33, c6739p31);
                if (objH == xu) {
                    return xu;
                }
                c1404Nm3 = c1404Nm2;
                context = applicationContext;
                i32 = i31;
                C5911ly1 c5911ly3 = (C5911ly1) objH;
                list3 = (List) c5911ly3.O;
                iIntValue = ((Number) c5911ly3.P).intValue();
                File file3 = AbstractC3806e6.a;
                AbstractC3806e6.c("FACE photos-of found=" + list3.size() + " pending=" + iIntValue);
                if (iIntValue > 0) {
                    str4 = str3;
                    if (list3.isEmpty()) {
                        String str13 = "Gallery ki nayi 1500 photos me " + c1404Nm3.b + " ki koi photo nahi mili.";
                        i32.getClass();
                        return new C0111Bb0(str13, "nothing_to_do", true);
                    }
                    MayaForegroundService mayaForegroundService4 = i32.b;
                    String str14 = c1404Nm3.a;
                    c6739p31.R = i32;
                    c6739p31.S = c1404Nm3;
                    c6739p31.T = list3;
                    c6739p31.c0 = 6;
                    GD0 gd4 = MayaForegroundService.T5;
                    objH = mayaForegroundService4.t3(str14, null, c6739p31);
                    if (objH == xu) {
                        return xu;
                    }
                    c1404Nm4 = c1404Nm3;
                    list4 = list3;
                    zBooleanValue = ((Boolean) objH).booleanValue();
                    if (zBooleanValue) {
                        strL = AbstractC0707Gu0.l(list4.size(), c1404Nm4.b, str4, " photos mil gayi — screen pe khol di.");
                    } else {
                        strL = AbstractC0707Gu0.l(list4.size(), c1404Nm4.b, str4, " photos mili, par screen nahi khul payi — user Maya app khole, Settings → Advanced → Faces → Face Lock & more me dekh sakte hain.");
                    }
                    c6739p31.R = i32;
                    c6739p31.S = strL;
                    c6739p31.T = null;
                    c6739p31.Z = zBooleanValue;
                    c6739p31.c0 = 7;
                    objF2 = i32.f(list4, c6739p31);
                    if (objF2 == xu) {
                        return xu;
                    }
                    z2 = zBooleanValue;
                    objH = objF2;
                    str8 = strL;
                    i34 = i32;
                    return g(i34, z2, str8 + objH);
                }
                C5582kj0 c5582kj2 = C5582kj0.a;
                C5582kj0.f(context, new C1562Pa0(17, i32.b, c1404Nm3));
                i = (iIntValue / 240) + 1;
                if (list3.isEmpty()) {
                    return new C0111Bb0(AbstractC1329Mu.e(iIntValue, i, "Gallery scan shuru kar diya — ", " photos check karni hain (lagbhag ", " minute). Ho jaane pe main khud bata dungi aur photos screen pe khol dungi. Abhi 'mil gayi' mat bolna."), null, true);
                }
                mayaForegroundService = i32.b;
                str5 = c1404Nm3.a;
                c6739p31.R = i32;
                c6739p31.S = c1404Nm3;
                c6739p31.T = list3;
                c6739p31.V = iIntValue;
                c6739p31.W = i;
                c6739p31.c0 = 4;
                GD0 gd5 = MayaForegroundService.T5;
                obj2 = null;
                if (mayaForegroundService.t3(str5, null, c6739p31) == xu) {
                    return xu;
                }
                c1404Nm5 = c1404Nm3;
                i2 = i;
                str6 = c1404Nm5.b;
                size = list3.size();
                c6739p31.R = i32;
                c6739p31.S = str6;
                c6739p31.T = obj2;
                c6739p31.V = 1;
                c6739p31.W = size;
                c6739p31.X = iIntValue;
                c6739p31.Y = i2;
                c6739p31.c0 = 5;
                objF = i32.f(list3, c6739p31);
                if (objF == xu) {
                    return xu;
                }
                i3 = i2;
                i4 = size;
                i5 = iIntValue;
                objH = objF;
                i6 = 1;
                i33 = i32;
                str7 = str6;
                if (i6 != 0) {
                }
                return g(i33, i6 != 0, str7 + str3 + i4 + " photos abhi tak mili, screen pe khol di. Baaki " + i5 + " photos abhi check ho rahi hain (~" + i3 + " min) — ho jaane pe aur mil sakti hain." + objH);
            case 1:
                c9561zb0 = c6739p31.U;
                applicationContext = (Context) c6739p31.T;
                str2 = (String) c6739p31.S;
                i31 = c6739p31.R;
                Gg3.i(objH);
                if (!AbstractC6078mb0.g(applicationContext)) {
                    AbstractC6078mb0.c(applicationContext);
                    i31.getClass();
                    return new C0111Bb0("Chehra pehchanne ka model abhi download ho raha hai — ek-do minute me dobara poochhna.", "needs_input", false);
                }
                c6739p31.R = i31;
                c6739p31.S = str2;
                c6739p31.T = applicationContext;
                c6739p31.U = c9561zb0;
                c6739p31.c0 = 2;
                objH = i31.h(c6739p31, str2, false);
                if (objH == xu) {
                    return xu;
                }
                if (!((Boolean) objH).booleanValue()) {
                    c9561zb0.getClass();
                    if (C9561zb0.b(str2) == null) {
                        LQ1 lq2 = AbstractC5269ja0.a;
                        str3 = " ki ";
                        strD = UH0.d(UH0.a, 0L, 3);
                        if (strD == null) {
                            strD = "";
                        }
                        if (AbstractC5269ja0.a(str2, strD, MayaForegroundService.H6)) {
                        }
                        c9561zb0.getClass();
                        if (z) {
                            it = C9561zb0.j.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (AbstractC2894ag3.b(((C1404Nm2) next).c, "boss")) {
                                        obj = next;
                                    }
                                } else {
                                    obj = null;
                                }
                            }
                            c1404Nm2B = (C1404Nm2) obj;
                        } else {
                            c1404Nm2B = C9561zb0.b(str2);
                        }
                        c1404Nm2 = c1404Nm2B;
                        if (c1404Nm2 == null) {
                            if (!z) {
                                c9561zb0.getClass();
                                if (!C9561zb0.j.isEmpty()) {
                                    list = C9561zb0.j;
                                    if (!list.isEmpty()) {
                                        list2 = list;
                                    } else {
                                        list2 = null;
                                    }
                                    if (list2 != null) {
                                        strE = AbstractC6079mb1.e(" Saved: ", AbstractC6552oM.Q(list2, null, null, null, C6724p01.Y, 31), ".");
                                    } else {
                                        strE = null;
                                    }
                                    StringBuilder sbN4 = AbstractC0094Ax.n("'", str2, "' naam se koi chehra saved nahi hai, isliye unki photos nahi dhoondh sakti.", strE != null ? strE : "", " Unka chehra save karne ke liye: '");
                                    sbN4.append(str2);
                                    sbN4.append(" ka chehra save karo' (wo saamne hon).");
                                    String string4 = sbN4.toString();
                                    i31.getClass();
                                    return new C0111Bb0(string4, "not_found", false);
                                }
                            }
                            i31.getClass();
                            return new C0111Bb0("User ka apna chehra abhi saved nahi hai, isliye photos me kisi ko nahi dhoondh sakti. Bolo: pehle 'mera chehra save karo' (1 minute, 5 views), phir 'meri photos dikhao' kaam karega.", "needs_input", false);
                        }
                        ExecutorC8203uX executorC8203uX5 = AbstractC5651l00.b;
                        C7274r31 c7274r34 = new C7274r31(applicationContext, c1404Nm2, null);
                        c6739p31.R = i31;
                        c6739p31.S = applicationContext;
                        c6739p31.T = c1404Nm2;
                        c6739p31.U = null;
                        c6739p31.c0 = 3;
                        objH = AbstractC5030if3.h(executorC8203uX5, c7274r34, c6739p31);
                        if (objH == xu) {
                            return xu;
                        }
                        c1404Nm3 = c1404Nm2;
                        context = applicationContext;
                        i32 = i31;
                        C5911ly1 c5911ly4 = (C5911ly1) objH;
                        list3 = (List) c5911ly4.O;
                        iIntValue = ((Number) c5911ly4.P).intValue();
                        File file4 = AbstractC3806e6.a;
                        AbstractC3806e6.c("FACE photos-of found=" + list3.size() + " pending=" + iIntValue);
                        if (iIntValue > 0) {
                            str4 = str3;
                            if (list3.isEmpty()) {
                                String str15 = "Gallery ki nayi 1500 photos me " + c1404Nm3.b + " ki koi photo nahi mili.";
                                i32.getClass();
                                return new C0111Bb0(str15, "nothing_to_do", true);
                            }
                            MayaForegroundService mayaForegroundService5 = i32.b;
                            String str16 = c1404Nm3.a;
                            c6739p31.R = i32;
                            c6739p31.S = c1404Nm3;
                            c6739p31.T = list3;
                            c6739p31.c0 = 6;
                            GD0 gd6 = MayaForegroundService.T5;
                            objH = mayaForegroundService5.t3(str16, null, c6739p31);
                            if (objH == xu) {
                                return xu;
                            }
                            c1404Nm4 = c1404Nm3;
                            list4 = list3;
                            zBooleanValue = ((Boolean) objH).booleanValue();
                            if (zBooleanValue) {
                                strL = AbstractC0707Gu0.l(list4.size(), c1404Nm4.b, str4, " photos mil gayi — screen pe khol di.");
                            } else {
                                strL = AbstractC0707Gu0.l(list4.size(), c1404Nm4.b, str4, " photos mili, par screen nahi khul payi — user Maya app khole, Settings → Advanced → Faces → Face Lock & more me dekh sakte hain.");
                            }
                            c6739p31.R = i32;
                            c6739p31.S = strL;
                            c6739p31.T = null;
                            c6739p31.Z = zBooleanValue;
                            c6739p31.c0 = 7;
                            objF2 = i32.f(list4, c6739p31);
                            if (objF2 == xu) {
                                return xu;
                            }
                            z2 = zBooleanValue;
                            objH = objF2;
                            str8 = strL;
                            i34 = i32;
                            return g(i34, z2, str8 + objH);
                        }
                        C5582kj0 c5582kj3 = C5582kj0.a;
                        C5582kj0.f(context, new C1562Pa0(17, i32.b, c1404Nm3));
                        i = (iIntValue / 240) + 1;
                        if (list3.isEmpty()) {
                            return new C0111Bb0(AbstractC1329Mu.e(iIntValue, i, "Gallery scan shuru kar diya — ", " photos check karni hain (lagbhag ", " minute). Ho jaane pe main khud bata dungi aur photos screen pe khol dungi. Abhi 'mil gayi' mat bolna."), null, true);
                        }
                        mayaForegroundService = i32.b;
                        str5 = c1404Nm3.a;
                        c6739p31.R = i32;
                        c6739p31.S = c1404Nm3;
                        c6739p31.T = list3;
                        c6739p31.V = iIntValue;
                        c6739p31.W = i;
                        c6739p31.c0 = 4;
                        GD0 gd7 = MayaForegroundService.T5;
                        obj2 = null;
                        if (mayaForegroundService.t3(str5, null, c6739p31) == xu) {
                            return xu;
                        }
                        c1404Nm5 = c1404Nm3;
                        i2 = i;
                        str6 = c1404Nm5.b;
                        size = list3.size();
                        c6739p31.R = i32;
                        c6739p31.S = str6;
                        c6739p31.T = obj2;
                        c6739p31.V = 1;
                        c6739p31.W = size;
                        c6739p31.X = iIntValue;
                        c6739p31.Y = i2;
                        c6739p31.c0 = 5;
                        objF = i32.f(list3, c6739p31);
                        if (objF == xu) {
                            return xu;
                        }
                        i3 = i2;
                        i4 = size;
                        i5 = iIntValue;
                        objH = objF;
                        i6 = 1;
                        i33 = i32;
                        str7 = str6;
                        if (i6 != 0) {
                        }
                        return g(i33, i6 != 0, str7 + str3 + i4 + " photos abhi tak mili, screen pe khol di. Baaki " + i5 + " photos abhi check ho rahi hain (~" + i3 + " min) — ho jaane pe aur mil sakti hain." + objH);
                    }
                    str3 = " ki ";
                    z = false;
                    c9561zb0.getClass();
                    if (z) {
                        it = C9561zb0.j.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (AbstractC2894ag3.b(((C1404Nm2) next).c, "boss")) {
                                    obj = next;
                                }
                            } else {
                                obj = null;
                            }
                        }
                        c1404Nm2B = (C1404Nm2) obj;
                    } else {
                        c1404Nm2B = C9561zb0.b(str2);
                    }
                    c1404Nm2 = c1404Nm2B;
                    if (c1404Nm2 == null) {
                        if (!z) {
                            c9561zb0.getClass();
                            if (!C9561zb0.j.isEmpty()) {
                                list = C9561zb0.j;
                                if (!list.isEmpty()) {
                                    list2 = list;
                                } else {
                                    list2 = null;
                                }
                                if (list2 != null) {
                                    strE = AbstractC6079mb1.e(" Saved: ", AbstractC6552oM.Q(list2, null, null, null, C6724p01.Y, 31), ".");
                                } else {
                                    strE = null;
                                }
                                StringBuilder sbN5 = AbstractC0094Ax.n("'", str2, "' naam se koi chehra saved nahi hai, isliye unki photos nahi dhoondh sakti.", strE != null ? strE : "", " Unka chehra save karne ke liye: '");
                                sbN5.append(str2);
                                sbN5.append(" ka chehra save karo' (wo saamne hon).");
                                String string5 = sbN5.toString();
                                i31.getClass();
                                return new C0111Bb0(string5, "not_found", false);
                            }
                        }
                        i31.getClass();
                        return new C0111Bb0("User ka apna chehra abhi saved nahi hai, isliye photos me kisi ko nahi dhoondh sakti. Bolo: pehle 'mera chehra save karo' (1 minute, 5 views), phir 'meri photos dikhao' kaam karega.", "needs_input", false);
                    }
                    ExecutorC8203uX executorC8203uX6 = AbstractC5651l00.b;
                    C7274r31 c7274r35 = new C7274r31(applicationContext, c1404Nm2, null);
                    c6739p31.R = i31;
                    c6739p31.S = applicationContext;
                    c6739p31.T = c1404Nm2;
                    c6739p31.U = null;
                    c6739p31.c0 = 3;
                    objH = AbstractC5030if3.h(executorC8203uX6, c7274r35, c6739p31);
                    if (objH == xu) {
                        return xu;
                    }
                    c1404Nm3 = c1404Nm2;
                    context = applicationContext;
                    i32 = i31;
                    C5911ly1 c5911ly5 = (C5911ly1) objH;
                    list3 = (List) c5911ly5.O;
                    iIntValue = ((Number) c5911ly5.P).intValue();
                    File file5 = AbstractC3806e6.a;
                    AbstractC3806e6.c("FACE photos-of found=" + list3.size() + " pending=" + iIntValue);
                    if (iIntValue > 0) {
                        str4 = str3;
                        if (list3.isEmpty()) {
                            String str17 = "Gallery ki nayi 1500 photos me " + c1404Nm3.b + " ki koi photo nahi mili.";
                            i32.getClass();
                            return new C0111Bb0(str17, "nothing_to_do", true);
                        }
                        MayaForegroundService mayaForegroundService6 = i32.b;
                        String str18 = c1404Nm3.a;
                        c6739p31.R = i32;
                        c6739p31.S = c1404Nm3;
                        c6739p31.T = list3;
                        c6739p31.c0 = 6;
                        GD0 gd8 = MayaForegroundService.T5;
                        objH = mayaForegroundService6.t3(str18, null, c6739p31);
                        if (objH == xu) {
                            return xu;
                        }
                        c1404Nm4 = c1404Nm3;
                        list4 = list3;
                        zBooleanValue = ((Boolean) objH).booleanValue();
                        if (zBooleanValue) {
                            strL = AbstractC0707Gu0.l(list4.size(), c1404Nm4.b, str4, " photos mil gayi — screen pe khol di.");
                        } else {
                            strL = AbstractC0707Gu0.l(list4.size(), c1404Nm4.b, str4, " photos mili, par screen nahi khul payi — user Maya app khole, Settings → Advanced → Faces → Face Lock & more me dekh sakte hain.");
                        }
                        c6739p31.R = i32;
                        c6739p31.S = strL;
                        c6739p31.T = null;
                        c6739p31.Z = zBooleanValue;
                        c6739p31.c0 = 7;
                        objF2 = i32.f(list4, c6739p31);
                        if (objF2 == xu) {
                            return xu;
                        }
                        z2 = zBooleanValue;
                        objH = objF2;
                        str8 = strL;
                        i34 = i32;
                        return g(i34, z2, str8 + objH);
                    }
                    C5582kj0 c5582kj4 = C5582kj0.a;
                    C5582kj0.f(context, new C1562Pa0(17, i32.b, c1404Nm3));
                    i = (iIntValue / 240) + 1;
                    if (list3.isEmpty()) {
                        return new C0111Bb0(AbstractC1329Mu.e(iIntValue, i, "Gallery scan shuru kar diya — ", " photos check karni hain (lagbhag ", " minute). Ho jaane pe main khud bata dungi aur photos screen pe khol dungi. Abhi 'mil gayi' mat bolna."), null, true);
                    }
                    mayaForegroundService = i32.b;
                    str5 = c1404Nm3.a;
                    c6739p31.R = i32;
                    c6739p31.S = c1404Nm3;
                    c6739p31.T = list3;
                    c6739p31.V = iIntValue;
                    c6739p31.W = i;
                    c6739p31.c0 = 4;
                    GD0 gd9 = MayaForegroundService.T5;
                    obj2 = null;
                    if (mayaForegroundService.t3(str5, null, c6739p31) == xu) {
                        return xu;
                    }
                    c1404Nm5 = c1404Nm3;
                    i2 = i;
                    str6 = c1404Nm5.b;
                    size = list3.size();
                    c6739p31.R = i32;
                    c6739p31.S = str6;
                    c6739p31.T = obj2;
                    c6739p31.V = 1;
                    c6739p31.W = size;
                    c6739p31.X = iIntValue;
                    c6739p31.Y = i2;
                    c6739p31.c0 = 5;
                    objF = i32.f(list3, c6739p31);
                    if (objF == xu) {
                        return xu;
                    }
                    i3 = i2;
                    i4 = size;
                    i5 = iIntValue;
                    objH = objF;
                    i6 = 1;
                    i33 = i32;
                    str7 = str6;
                    if (i6 != 0) {
                    }
                    return g(i33, i6 != 0, str7 + str3 + i4 + " photos abhi tak mili, screen pe khol di. Baaki " + i5 + " photos abhi check ho rahi hain (~" + i3 + " min) — ho jaane pe aur mil sakti hain." + objH);
                }
                str3 = " ki ";
                z = true;
                c9561zb0.getClass();
                if (z) {
                    it = C9561zb0.j.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (AbstractC2894ag3.b(((C1404Nm2) next).c, "boss")) {
                                obj = next;
                            }
                        } else {
                            obj = null;
                        }
                    }
                    c1404Nm2B = (C1404Nm2) obj;
                } else {
                    c1404Nm2B = C9561zb0.b(str2);
                }
                c1404Nm2 = c1404Nm2B;
                if (c1404Nm2 == null) {
                    if (!z) {
                        c9561zb0.getClass();
                        if (!C9561zb0.j.isEmpty()) {
                            list = C9561zb0.j;
                            if (!list.isEmpty()) {
                                list2 = list;
                            } else {
                                list2 = null;
                            }
                            if (list2 != null) {
                                strE = AbstractC6079mb1.e(" Saved: ", AbstractC6552oM.Q(list2, null, null, null, C6724p01.Y, 31), ".");
                            } else {
                                strE = null;
                            }
                            StringBuilder sbN6 = AbstractC0094Ax.n("'", str2, "' naam se koi chehra saved nahi hai, isliye unki photos nahi dhoondh sakti.", strE != null ? strE : "", " Unka chehra save karne ke liye: '");
                            sbN6.append(str2);
                            sbN6.append(" ka chehra save karo' (wo saamne hon).");
                            String string6 = sbN6.toString();
                            i31.getClass();
                            return new C0111Bb0(string6, "not_found", false);
                        }
                    }
                    i31.getClass();
                    return new C0111Bb0("User ka apna chehra abhi saved nahi hai, isliye photos me kisi ko nahi dhoondh sakti. Bolo: pehle 'mera chehra save karo' (1 minute, 5 views), phir 'meri photos dikhao' kaam karega.", "needs_input", false);
                }
                ExecutorC8203uX executorC8203uX7 = AbstractC5651l00.b;
                C7274r31 c7274r36 = new C7274r31(applicationContext, c1404Nm2, null);
                c6739p31.R = i31;
                c6739p31.S = applicationContext;
                c6739p31.T = c1404Nm2;
                c6739p31.U = null;
                c6739p31.c0 = 3;
                objH = AbstractC5030if3.h(executorC8203uX7, c7274r36, c6739p31);
                if (objH == xu) {
                    return xu;
                }
                c1404Nm3 = c1404Nm2;
                context = applicationContext;
                i32 = i31;
                C5911ly1 c5911ly6 = (C5911ly1) objH;
                list3 = (List) c5911ly6.O;
                iIntValue = ((Number) c5911ly6.P).intValue();
                File file6 = AbstractC3806e6.a;
                AbstractC3806e6.c("FACE photos-of found=" + list3.size() + " pending=" + iIntValue);
                if (iIntValue > 0) {
                    str4 = str3;
                    if (list3.isEmpty()) {
                        String str19 = "Gallery ki nayi 1500 photos me " + c1404Nm3.b + " ki koi photo nahi mili.";
                        i32.getClass();
                        return new C0111Bb0(str19, "nothing_to_do", true);
                    }
                    MayaForegroundService mayaForegroundService7 = i32.b;
                    String str110 = c1404Nm3.a;
                    c6739p31.R = i32;
                    c6739p31.S = c1404Nm3;
                    c6739p31.T = list3;
                    c6739p31.c0 = 6;
                    GD0 gd10 = MayaForegroundService.T5;
                    objH = mayaForegroundService7.t3(str110, null, c6739p31);
                    if (objH == xu) {
                        return xu;
                    }
                    c1404Nm4 = c1404Nm3;
                    list4 = list3;
                    zBooleanValue = ((Boolean) objH).booleanValue();
                    if (zBooleanValue) {
                        strL = AbstractC0707Gu0.l(list4.size(), c1404Nm4.b, str4, " photos mil gayi — screen pe khol di.");
                    } else {
                        strL = AbstractC0707Gu0.l(list4.size(), c1404Nm4.b, str4, " photos mili, par screen nahi khul payi — user Maya app khole, Settings → Advanced → Faces → Face Lock & more me dekh sakte hain.");
                    }
                    c6739p31.R = i32;
                    c6739p31.S = strL;
                    c6739p31.T = null;
                    c6739p31.Z = zBooleanValue;
                    c6739p31.c0 = 7;
                    objF2 = i32.f(list4, c6739p31);
                    if (objF2 == xu) {
                        return xu;
                    }
                    z2 = zBooleanValue;
                    objH = objF2;
                    str8 = strL;
                    i34 = i32;
                    return g(i34, z2, str8 + objH);
                }
                C5582kj0 c5582kj5 = C5582kj0.a;
                C5582kj0.f(context, new C1562Pa0(17, i32.b, c1404Nm3));
                i = (iIntValue / 240) + 1;
                if (list3.isEmpty()) {
                    return new C0111Bb0(AbstractC1329Mu.e(iIntValue, i, "Gallery scan shuru kar diya — ", " photos check karni hain (lagbhag ", " minute). Ho jaane pe main khud bata dungi aur photos screen pe khol dungi. Abhi 'mil gayi' mat bolna."), null, true);
                }
                mayaForegroundService = i32.b;
                str5 = c1404Nm3.a;
                c6739p31.R = i32;
                c6739p31.S = c1404Nm3;
                c6739p31.T = list3;
                c6739p31.V = iIntValue;
                c6739p31.W = i;
                c6739p31.c0 = 4;
                GD0 gd11 = MayaForegroundService.T5;
                obj2 = null;
                if (mayaForegroundService.t3(str5, null, c6739p31) == xu) {
                    return xu;
                }
                c1404Nm5 = c1404Nm3;
                i2 = i;
                str6 = c1404Nm5.b;
                size = list3.size();
                c6739p31.R = i32;
                c6739p31.S = str6;
                c6739p31.T = obj2;
                c6739p31.V = 1;
                c6739p31.W = size;
                c6739p31.X = iIntValue;
                c6739p31.Y = i2;
                c6739p31.c0 = 5;
                objF = i32.f(list3, c6739p31);
                if (objF == xu) {
                    return xu;
                }
                i3 = i2;
                i4 = size;
                i5 = iIntValue;
                objH = objF;
                i6 = 1;
                i33 = i32;
                str7 = str6;
                if (i6 != 0) {
                }
                return g(i33, i6 != 0, str7 + str3 + i4 + " photos abhi tak mili, screen pe khol di. Baaki " + i5 + " photos abhi check ho rahi hain (~" + i3 + " min) — ho jaane pe aur mil sakti hain." + objH);
            case 2:
                c9561zb0 = c6739p31.U;
                applicationContext = (Context) c6739p31.T;
                str2 = (String) c6739p31.S;
                i31 = c6739p31.R;
                Gg3.i(objH);
                if (!((Boolean) objH).booleanValue()) {
                    c9561zb0.getClass();
                    if (C9561zb0.b(str2) == null) {
                        LQ1 lq3 = AbstractC5269ja0.a;
                        str3 = " ki ";
                        strD = UH0.d(UH0.a, 0L, 3);
                        if (strD == null) {
                            strD = "";
                        }
                        if (AbstractC5269ja0.a(str2, strD, MayaForegroundService.H6)) {
                        }
                        c9561zb0.getClass();
                        if (z) {
                            it = C9561zb0.j.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (AbstractC2894ag3.b(((C1404Nm2) next).c, "boss")) {
                                        obj = next;
                                    }
                                } else {
                                    obj = null;
                                }
                            }
                            c1404Nm2B = (C1404Nm2) obj;
                        } else {
                            c1404Nm2B = C9561zb0.b(str2);
                        }
                        c1404Nm2 = c1404Nm2B;
                        if (c1404Nm2 == null) {
                            if (!z) {
                                c9561zb0.getClass();
                                if (!C9561zb0.j.isEmpty()) {
                                    list = C9561zb0.j;
                                    if (!list.isEmpty()) {
                                        list2 = list;
                                    } else {
                                        list2 = null;
                                    }
                                    if (list2 != null) {
                                        strE = AbstractC6079mb1.e(" Saved: ", AbstractC6552oM.Q(list2, null, null, null, C6724p01.Y, 31), ".");
                                    } else {
                                        strE = null;
                                    }
                                    StringBuilder sbN7 = AbstractC0094Ax.n("'", str2, "' naam se koi chehra saved nahi hai, isliye unki photos nahi dhoondh sakti.", strE != null ? strE : "", " Unka chehra save karne ke liye: '");
                                    sbN7.append(str2);
                                    sbN7.append(" ka chehra save karo' (wo saamne hon).");
                                    String string7 = sbN7.toString();
                                    i31.getClass();
                                    return new C0111Bb0(string7, "not_found", false);
                                }
                            }
                            i31.getClass();
                            return new C0111Bb0("User ka apna chehra abhi saved nahi hai, isliye photos me kisi ko nahi dhoondh sakti. Bolo: pehle 'mera chehra save karo' (1 minute, 5 views), phir 'meri photos dikhao' kaam karega.", "needs_input", false);
                        }
                        ExecutorC8203uX executorC8203uX8 = AbstractC5651l00.b;
                        C7274r31 c7274r37 = new C7274r31(applicationContext, c1404Nm2, null);
                        c6739p31.R = i31;
                        c6739p31.S = applicationContext;
                        c6739p31.T = c1404Nm2;
                        c6739p31.U = null;
                        c6739p31.c0 = 3;
                        objH = AbstractC5030if3.h(executorC8203uX8, c7274r37, c6739p31);
                        if (objH == xu) {
                            return xu;
                        }
                        c1404Nm3 = c1404Nm2;
                        context = applicationContext;
                        i32 = i31;
                        C5911ly1 c5911ly7 = (C5911ly1) objH;
                        list3 = (List) c5911ly7.O;
                        iIntValue = ((Number) c5911ly7.P).intValue();
                        File file7 = AbstractC3806e6.a;
                        AbstractC3806e6.c("FACE photos-of found=" + list3.size() + " pending=" + iIntValue);
                        if (iIntValue > 0) {
                            str4 = str3;
                            if (list3.isEmpty()) {
                                String str111 = "Gallery ki nayi 1500 photos me " + c1404Nm3.b + " ki koi photo nahi mili.";
                                i32.getClass();
                                return new C0111Bb0(str111, "nothing_to_do", true);
                            }
                            MayaForegroundService mayaForegroundService8 = i32.b;
                            String str112 = c1404Nm3.a;
                            c6739p31.R = i32;
                            c6739p31.S = c1404Nm3;
                            c6739p31.T = list3;
                            c6739p31.c0 = 6;
                            GD0 gd12 = MayaForegroundService.T5;
                            objH = mayaForegroundService8.t3(str112, null, c6739p31);
                            if (objH == xu) {
                                return xu;
                            }
                            c1404Nm4 = c1404Nm3;
                            list4 = list3;
                            zBooleanValue = ((Boolean) objH).booleanValue();
                            if (zBooleanValue) {
                                strL = AbstractC0707Gu0.l(list4.size(), c1404Nm4.b, str4, " photos mil gayi — screen pe khol di.");
                            } else {
                                strL = AbstractC0707Gu0.l(list4.size(), c1404Nm4.b, str4, " photos mili, par screen nahi khul payi — user Maya app khole, Settings → Advanced → Faces → Face Lock & more me dekh sakte hain.");
                            }
                            c6739p31.R = i32;
                            c6739p31.S = strL;
                            c6739p31.T = null;
                            c6739p31.Z = zBooleanValue;
                            c6739p31.c0 = 7;
                            objF2 = i32.f(list4, c6739p31);
                            if (objF2 == xu) {
                                return xu;
                            }
                            z2 = zBooleanValue;
                            objH = objF2;
                            str8 = strL;
                            i34 = i32;
                            return g(i34, z2, str8 + objH);
                        }
                        C5582kj0 c5582kj6 = C5582kj0.a;
                        C5582kj0.f(context, new C1562Pa0(17, i32.b, c1404Nm3));
                        i = (iIntValue / 240) + 1;
                        if (list3.isEmpty()) {
                            return new C0111Bb0(AbstractC1329Mu.e(iIntValue, i, "Gallery scan shuru kar diya — ", " photos check karni hain (lagbhag ", " minute). Ho jaane pe main khud bata dungi aur photos screen pe khol dungi. Abhi 'mil gayi' mat bolna."), null, true);
                        }
                        mayaForegroundService = i32.b;
                        str5 = c1404Nm3.a;
                        c6739p31.R = i32;
                        c6739p31.S = c1404Nm3;
                        c6739p31.T = list3;
                        c6739p31.V = iIntValue;
                        c6739p31.W = i;
                        c6739p31.c0 = 4;
                        GD0 gd13 = MayaForegroundService.T5;
                        obj2 = null;
                        if (mayaForegroundService.t3(str5, null, c6739p31) == xu) {
                            return xu;
                        }
                        c1404Nm5 = c1404Nm3;
                        i2 = i;
                        str6 = c1404Nm5.b;
                        size = list3.size();
                        c6739p31.R = i32;
                        c6739p31.S = str6;
                        c6739p31.T = obj2;
                        c6739p31.V = 1;
                        c6739p31.W = size;
                        c6739p31.X = iIntValue;
                        c6739p31.Y = i2;
                        c6739p31.c0 = 5;
                        objF = i32.f(list3, c6739p31);
                        if (objF == xu) {
                            return xu;
                        }
                        i3 = i2;
                        i4 = size;
                        i5 = iIntValue;
                        objH = objF;
                        i6 = 1;
                        i33 = i32;
                        str7 = str6;
                        if (i6 != 0) {
                        }
                        return g(i33, i6 != 0, str7 + str3 + i4 + " photos abhi tak mili, screen pe khol di. Baaki " + i5 + " photos abhi check ho rahi hain (~" + i3 + " min) — ho jaane pe aur mil sakti hain." + objH);
                    }
                    str3 = " ki ";
                    z = false;
                    c9561zb0.getClass();
                    if (z) {
                        it = C9561zb0.j.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (AbstractC2894ag3.b(((C1404Nm2) next).c, "boss")) {
                                    obj = next;
                                }
                            } else {
                                obj = null;
                            }
                        }
                        c1404Nm2B = (C1404Nm2) obj;
                    } else {
                        c1404Nm2B = C9561zb0.b(str2);
                    }
                    c1404Nm2 = c1404Nm2B;
                    if (c1404Nm2 == null) {
                        if (!z) {
                            c9561zb0.getClass();
                            if (!C9561zb0.j.isEmpty()) {
                                list = C9561zb0.j;
                                if (!list.isEmpty()) {
                                    list2 = list;
                                } else {
                                    list2 = null;
                                }
                                if (list2 != null) {
                                    strE = AbstractC6079mb1.e(" Saved: ", AbstractC6552oM.Q(list2, null, null, null, C6724p01.Y, 31), ".");
                                } else {
                                    strE = null;
                                }
                                StringBuilder sbN8 = AbstractC0094Ax.n("'", str2, "' naam se koi chehra saved nahi hai, isliye unki photos nahi dhoondh sakti.", strE != null ? strE : "", " Unka chehra save karne ke liye: '");
                                sbN8.append(str2);
                                sbN8.append(" ka chehra save karo' (wo saamne hon).");
                                String string8 = sbN8.toString();
                                i31.getClass();
                                return new C0111Bb0(string8, "not_found", false);
                            }
                        }
                        i31.getClass();
                        return new C0111Bb0("User ka apna chehra abhi saved nahi hai, isliye photos me kisi ko nahi dhoondh sakti. Bolo: pehle 'mera chehra save karo' (1 minute, 5 views), phir 'meri photos dikhao' kaam karega.", "needs_input", false);
                    }
                    ExecutorC8203uX executorC8203uX9 = AbstractC5651l00.b;
                    C7274r31 c7274r38 = new C7274r31(applicationContext, c1404Nm2, null);
                    c6739p31.R = i31;
                    c6739p31.S = applicationContext;
                    c6739p31.T = c1404Nm2;
                    c6739p31.U = null;
                    c6739p31.c0 = 3;
                    objH = AbstractC5030if3.h(executorC8203uX9, c7274r38, c6739p31);
                    if (objH == xu) {
                        return xu;
                    }
                    c1404Nm3 = c1404Nm2;
                    context = applicationContext;
                    i32 = i31;
                    C5911ly1 c5911ly8 = (C5911ly1) objH;
                    list3 = (List) c5911ly8.O;
                    iIntValue = ((Number) c5911ly8.P).intValue();
                    File file8 = AbstractC3806e6.a;
                    AbstractC3806e6.c("FACE photos-of found=" + list3.size() + " pending=" + iIntValue);
                    if (iIntValue > 0) {
                        str4 = str3;
                        if (list3.isEmpty()) {
                            String str113 = "Gallery ki nayi 1500 photos me " + c1404Nm3.b + " ki koi photo nahi mili.";
                            i32.getClass();
                            return new C0111Bb0(str113, "nothing_to_do", true);
                        }
                        MayaForegroundService mayaForegroundService9 = i32.b;
                        String str114 = c1404Nm3.a;
                        c6739p31.R = i32;
                        c6739p31.S = c1404Nm3;
                        c6739p31.T = list3;
                        c6739p31.c0 = 6;
                        GD0 gd14 = MayaForegroundService.T5;
                        objH = mayaForegroundService9.t3(str114, null, c6739p31);
                        if (objH == xu) {
                            return xu;
                        }
                        c1404Nm4 = c1404Nm3;
                        list4 = list3;
                        zBooleanValue = ((Boolean) objH).booleanValue();
                        if (zBooleanValue) {
                            strL = AbstractC0707Gu0.l(list4.size(), c1404Nm4.b, str4, " photos mil gayi — screen pe khol di.");
                        } else {
                            strL = AbstractC0707Gu0.l(list4.size(), c1404Nm4.b, str4, " photos mili, par screen nahi khul payi — user Maya app khole, Settings → Advanced → Faces → Face Lock & more me dekh sakte hain.");
                        }
                        c6739p31.R = i32;
                        c6739p31.S = strL;
                        c6739p31.T = null;
                        c6739p31.Z = zBooleanValue;
                        c6739p31.c0 = 7;
                        objF2 = i32.f(list4, c6739p31);
                        if (objF2 == xu) {
                            return xu;
                        }
                        z2 = zBooleanValue;
                        objH = objF2;
                        str8 = strL;
                        i34 = i32;
                        return g(i34, z2, str8 + objH);
                    }
                    C5582kj0 c5582kj7 = C5582kj0.a;
                    C5582kj0.f(context, new C1562Pa0(17, i32.b, c1404Nm3));
                    i = (iIntValue / 240) + 1;
                    if (list3.isEmpty()) {
                        return new C0111Bb0(AbstractC1329Mu.e(iIntValue, i, "Gallery scan shuru kar diya — ", " photos check karni hain (lagbhag ", " minute). Ho jaane pe main khud bata dungi aur photos screen pe khol dungi. Abhi 'mil gayi' mat bolna."), null, true);
                    }
                    mayaForegroundService = i32.b;
                    str5 = c1404Nm3.a;
                    c6739p31.R = i32;
                    c6739p31.S = c1404Nm3;
                    c6739p31.T = list3;
                    c6739p31.V = iIntValue;
                    c6739p31.W = i;
                    c6739p31.c0 = 4;
                    GD0 gd15 = MayaForegroundService.T5;
                    obj2 = null;
                    if (mayaForegroundService.t3(str5, null, c6739p31) == xu) {
                        return xu;
                    }
                    c1404Nm5 = c1404Nm3;
                    i2 = i;
                    str6 = c1404Nm5.b;
                    size = list3.size();
                    c6739p31.R = i32;
                    c6739p31.S = str6;
                    c6739p31.T = obj2;
                    c6739p31.V = 1;
                    c6739p31.W = size;
                    c6739p31.X = iIntValue;
                    c6739p31.Y = i2;
                    c6739p31.c0 = 5;
                    objF = i32.f(list3, c6739p31);
                    if (objF == xu) {
                        return xu;
                    }
                    i3 = i2;
                    i4 = size;
                    i5 = iIntValue;
                    objH = objF;
                    i6 = 1;
                    i33 = i32;
                    str7 = str6;
                    if (i6 != 0) {
                    }
                    return g(i33, i6 != 0, str7 + str3 + i4 + " photos abhi tak mili, screen pe khol di. Baaki " + i5 + " photos abhi check ho rahi hain (~" + i3 + " min) — ho jaane pe aur mil sakti hain." + objH);
                }
                str3 = " ki ";
                z = true;
                c9561zb0.getClass();
                if (z) {
                    it = C9561zb0.j.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (AbstractC2894ag3.b(((C1404Nm2) next).c, "boss")) {
                                obj = next;
                            }
                        } else {
                            obj = null;
                        }
                    }
                    c1404Nm2B = (C1404Nm2) obj;
                } else {
                    c1404Nm2B = C9561zb0.b(str2);
                }
                c1404Nm2 = c1404Nm2B;
                if (c1404Nm2 == null) {
                    if (!z) {
                        c9561zb0.getClass();
                        if (!C9561zb0.j.isEmpty()) {
                            list = C9561zb0.j;
                            if (!list.isEmpty()) {
                                list2 = list;
                            } else {
                                list2 = null;
                            }
                            if (list2 != null) {
                                strE = AbstractC6079mb1.e(" Saved: ", AbstractC6552oM.Q(list2, null, null, null, C6724p01.Y, 31), ".");
                            } else {
                                strE = null;
                            }
                            StringBuilder sbN9 = AbstractC0094Ax.n("'", str2, "' naam se koi chehra saved nahi hai, isliye unki photos nahi dhoondh sakti.", strE != null ? strE : "", " Unka chehra save karne ke liye: '");
                            sbN9.append(str2);
                            sbN9.append(" ka chehra save karo' (wo saamne hon).");
                            String string9 = sbN9.toString();
                            i31.getClass();
                            return new C0111Bb0(string9, "not_found", false);
                        }
                    }
                    i31.getClass();
                    return new C0111Bb0("User ka apna chehra abhi saved nahi hai, isliye photos me kisi ko nahi dhoondh sakti. Bolo: pehle 'mera chehra save karo' (1 minute, 5 views), phir 'meri photos dikhao' kaam karega.", "needs_input", false);
                }
                ExecutorC8203uX executorC8203uX10 = AbstractC5651l00.b;
                C7274r31 c7274r39 = new C7274r31(applicationContext, c1404Nm2, null);
                c6739p31.R = i31;
                c6739p31.S = applicationContext;
                c6739p31.T = c1404Nm2;
                c6739p31.U = null;
                c6739p31.c0 = 3;
                objH = AbstractC5030if3.h(executorC8203uX10, c7274r39, c6739p31);
                if (objH == xu) {
                    return xu;
                }
                c1404Nm3 = c1404Nm2;
                context = applicationContext;
                i32 = i31;
                C5911ly1 c5911ly9 = (C5911ly1) objH;
                list3 = (List) c5911ly9.O;
                iIntValue = ((Number) c5911ly9.P).intValue();
                File file9 = AbstractC3806e6.a;
                AbstractC3806e6.c("FACE photos-of found=" + list3.size() + " pending=" + iIntValue);
                if (iIntValue > 0) {
                    str4 = str3;
                    if (list3.isEmpty()) {
                        String str115 = "Gallery ki nayi 1500 photos me " + c1404Nm3.b + " ki koi photo nahi mili.";
                        i32.getClass();
                        return new C0111Bb0(str115, "nothing_to_do", true);
                    }
                    MayaForegroundService mayaForegroundService10 = i32.b;
                    String str116 = c1404Nm3.a;
                    c6739p31.R = i32;
                    c6739p31.S = c1404Nm3;
                    c6739p31.T = list3;
                    c6739p31.c0 = 6;
                    GD0 gd16 = MayaForegroundService.T5;
                    objH = mayaForegroundService10.t3(str116, null, c6739p31);
                    if (objH == xu) {
                        return xu;
                    }
                    c1404Nm4 = c1404Nm3;
                    list4 = list3;
                    zBooleanValue = ((Boolean) objH).booleanValue();
                    if (zBooleanValue) {
                        strL = AbstractC0707Gu0.l(list4.size(), c1404Nm4.b, str4, " photos mil gayi — screen pe khol di.");
                    } else {
                        strL = AbstractC0707Gu0.l(list4.size(), c1404Nm4.b, str4, " photos mili, par screen nahi khul payi — user Maya app khole, Settings → Advanced → Faces → Face Lock & more me dekh sakte hain.");
                    }
                    c6739p31.R = i32;
                    c6739p31.S = strL;
                    c6739p31.T = null;
                    c6739p31.Z = zBooleanValue;
                    c6739p31.c0 = 7;
                    objF2 = i32.f(list4, c6739p31);
                    if (objF2 == xu) {
                        return xu;
                    }
                    z2 = zBooleanValue;
                    objH = objF2;
                    str8 = strL;
                    i34 = i32;
                    return g(i34, z2, str8 + objH);
                }
                C5582kj0 c5582kj8 = C5582kj0.a;
                C5582kj0.f(context, new C1562Pa0(17, i32.b, c1404Nm3));
                i = (iIntValue / 240) + 1;
                if (list3.isEmpty()) {
                    return new C0111Bb0(AbstractC1329Mu.e(iIntValue, i, "Gallery scan shuru kar diya — ", " photos check karni hain (lagbhag ", " minute). Ho jaane pe main khud bata dungi aur photos screen pe khol dungi. Abhi 'mil gayi' mat bolna."), null, true);
                }
                mayaForegroundService = i32.b;
                str5 = c1404Nm3.a;
                c6739p31.R = i32;
                c6739p31.S = c1404Nm3;
                c6739p31.T = list3;
                c6739p31.V = iIntValue;
                c6739p31.W = i;
                c6739p31.c0 = 4;
                GD0 gd17 = MayaForegroundService.T5;
                obj2 = null;
                if (mayaForegroundService.t3(str5, null, c6739p31) == xu) {
                    return xu;
                }
                c1404Nm5 = c1404Nm3;
                i2 = i;
                str6 = c1404Nm5.b;
                size = list3.size();
                c6739p31.R = i32;
                c6739p31.S = str6;
                c6739p31.T = obj2;
                c6739p31.V = 1;
                c6739p31.W = size;
                c6739p31.X = iIntValue;
                c6739p31.Y = i2;
                c6739p31.c0 = 5;
                objF = i32.f(list3, c6739p31);
                if (objF == xu) {
                    return xu;
                }
                i3 = i2;
                i4 = size;
                i5 = iIntValue;
                objH = objF;
                i6 = 1;
                i33 = i32;
                str7 = str6;
                if (i6 != 0) {
                }
                return g(i33, i6 != 0, str7 + str3 + i4 + " photos abhi tak mili, screen pe khol di. Baaki " + i5 + " photos abhi check ho rahi hain (~" + i3 + " min) — ho jaane pe aur mil sakti hain." + objH);
            case 3:
                c1404Nm3 = (C1404Nm2) c6739p31.T;
                context = (Context) c6739p31.S;
                i32 = c6739p31.R;
                Gg3.i(objH);
                str3 = " ki ";
                C5911ly1 c5911ly10 = (C5911ly1) objH;
                list3 = (List) c5911ly10.O;
                iIntValue = ((Number) c5911ly10.P).intValue();
                File file10 = AbstractC3806e6.a;
                AbstractC3806e6.c("FACE photos-of found=" + list3.size() + " pending=" + iIntValue);
                if (iIntValue > 0) {
                    str4 = str3;
                    if (list3.isEmpty()) {
                        String str117 = "Gallery ki nayi 1500 photos me " + c1404Nm3.b + " ki koi photo nahi mili.";
                        i32.getClass();
                        return new C0111Bb0(str117, "nothing_to_do", true);
                    }
                    MayaForegroundService mayaForegroundService11 = i32.b;
                    String str118 = c1404Nm3.a;
                    c6739p31.R = i32;
                    c6739p31.S = c1404Nm3;
                    c6739p31.T = list3;
                    c6739p31.c0 = 6;
                    GD0 gd18 = MayaForegroundService.T5;
                    objH = mayaForegroundService11.t3(str118, null, c6739p31);
                    if (objH == xu) {
                        return xu;
                    }
                    c1404Nm4 = c1404Nm3;
                    list4 = list3;
                    zBooleanValue = ((Boolean) objH).booleanValue();
                    if (zBooleanValue) {
                        strL = AbstractC0707Gu0.l(list4.size(), c1404Nm4.b, str4, " photos mil gayi — screen pe khol di.");
                    } else {
                        strL = AbstractC0707Gu0.l(list4.size(), c1404Nm4.b, str4, " photos mili, par screen nahi khul payi — user Maya app khole, Settings → Advanced → Faces → Face Lock & more me dekh sakte hain.");
                    }
                    c6739p31.R = i32;
                    c6739p31.S = strL;
                    c6739p31.T = null;
                    c6739p31.Z = zBooleanValue;
                    c6739p31.c0 = 7;
                    objF2 = i32.f(list4, c6739p31);
                    if (objF2 == xu) {
                        return xu;
                    }
                    z2 = zBooleanValue;
                    objH = objF2;
                    str8 = strL;
                    i34 = i32;
                    return g(i34, z2, str8 + objH);
                }
                C5582kj0 c5582kj9 = C5582kj0.a;
                C5582kj0.f(context, new C1562Pa0(17, i32.b, c1404Nm3));
                i = (iIntValue / 240) + 1;
                if (list3.isEmpty()) {
                    return new C0111Bb0(AbstractC1329Mu.e(iIntValue, i, "Gallery scan shuru kar diya — ", " photos check karni hain (lagbhag ", " minute). Ho jaane pe main khud bata dungi aur photos screen pe khol dungi. Abhi 'mil gayi' mat bolna."), null, true);
                }
                mayaForegroundService = i32.b;
                str5 = c1404Nm3.a;
                c6739p31.R = i32;
                c6739p31.S = c1404Nm3;
                c6739p31.T = list3;
                c6739p31.V = iIntValue;
                c6739p31.W = i;
                c6739p31.c0 = 4;
                GD0 gd19 = MayaForegroundService.T5;
                obj2 = null;
                if (mayaForegroundService.t3(str5, null, c6739p31) == xu) {
                    return xu;
                }
                c1404Nm5 = c1404Nm3;
                i2 = i;
                str6 = c1404Nm5.b;
                size = list3.size();
                c6739p31.R = i32;
                c6739p31.S = str6;
                c6739p31.T = obj2;
                c6739p31.V = 1;
                c6739p31.W = size;
                c6739p31.X = iIntValue;
                c6739p31.Y = i2;
                c6739p31.c0 = 5;
                objF = i32.f(list3, c6739p31);
                if (objF == xu) {
                    return xu;
                }
                i3 = i2;
                i4 = size;
                i5 = iIntValue;
                objH = objF;
                i6 = 1;
                i33 = i32;
                str7 = str6;
                if (i6 != 0) {
                }
                return g(i33, i6 != 0, str7 + str3 + i4 + " photos abhi tak mili, screen pe khol di. Baaki " + i5 + " photos abhi check ho rahi hain (~" + i3 + " min) — ho jaane pe aur mil sakti hain." + objH);
            case 4:
                i2 = c6739p31.W;
                int i9 = c6739p31.V;
                List list5 = (List) c6739p31.T;
                c1404Nm5 = (C1404Nm2) c6739p31.S;
                I31 i35 = c6739p31.R;
                Gg3.i(objH);
                str3 = " ki ";
                iIntValue = i9;
                obj2 = null;
                list3 = list5;
                i32 = i35;
                str6 = c1404Nm5.b;
                size = list3.size();
                c6739p31.R = i32;
                c6739p31.S = str6;
                c6739p31.T = obj2;
                c6739p31.V = 1;
                c6739p31.W = size;
                c6739p31.X = iIntValue;
                c6739p31.Y = i2;
                c6739p31.c0 = 5;
                objF = i32.f(list3, c6739p31);
                if (objF == xu) {
                    return xu;
                }
                i3 = i2;
                i4 = size;
                i5 = iIntValue;
                objH = objF;
                i6 = 1;
                i33 = i32;
                str7 = str6;
                if (i6 != 0) {
                }
                return g(i33, i6 != 0, str7 + str3 + i4 + " photos abhi tak mili, screen pe khol di. Baaki " + i5 + " photos abhi check ho rahi hain (~" + i3 + " min) — ho jaane pe aur mil sakti hain." + objH);
            case 5:
                i3 = c6739p31.Y;
                i5 = c6739p31.X;
                i4 = c6739p31.W;
                i6 = c6739p31.V;
                str7 = (String) c6739p31.S;
                i33 = c6739p31.R;
                Gg3.i(objH);
                str3 = " ki ";
                if (i6 != 0) {
                }
                return g(i33, i6 != 0, str7 + str3 + i4 + " photos abhi tak mili, screen pe khol di. Baaki " + i5 + " photos abhi check ho rahi hain (~" + i3 + " min) — ho jaane pe aur mil sakti hain." + objH);
            case 6:
                list4 = (List) c6739p31.T;
                c1404Nm4 = (C1404Nm2) c6739p31.S;
                I31 i36 = c6739p31.R;
                Gg3.i(objH);
                i32 = i36;
                str4 = " ki ";
                zBooleanValue = ((Boolean) objH).booleanValue();
                if (zBooleanValue) {
                    strL = AbstractC0707Gu0.l(list4.size(), c1404Nm4.b, str4, " photos mil gayi — screen pe khol di.");
                } else {
                    strL = AbstractC0707Gu0.l(list4.size(), c1404Nm4.b, str4, " photos mili, par screen nahi khul payi — user Maya app khole, Settings → Advanced → Faces → Face Lock & more me dekh sakte hain.");
                }
                c6739p31.R = i32;
                c6739p31.S = strL;
                c6739p31.T = null;
                c6739p31.Z = zBooleanValue;
                c6739p31.c0 = 7;
                objF2 = i32.f(list4, c6739p31);
                if (objF2 == xu) {
                    return xu;
                }
                z2 = zBooleanValue;
                objH = objF2;
                str8 = strL;
                i34 = i32;
                return g(i34, z2, str8 + objH);
            case 7:
                z2 = c6739p31.Z;
                str8 = (String) c6739p31.S;
                i34 = c6739p31.R;
                Gg3.i(objH);
                return g(i34, z2, str8 + objH);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object j(String str, int i, String str2, boolean z, InterfaceC4174fU interfaceC4174fU) {
        C7542s31 c7542s31;
        I31 i31;
        if (interfaceC4174fU instanceof C7542s31) {
            c7542s31 = (C7542s31) interfaceC4174fU;
            int i2 = c7542s31.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7542s31.U = i2 - Integer.MIN_VALUE;
            } else {
                c7542s31 = new C7542s31(this, interfaceC4174fU);
            }
        } else {
            c7542s31 = new C7542s31(this, interfaceC4174fU);
        }
        C7542s31 c7542s32 = c7542s31;
        Object objA = c7542s32.S;
        XU xu = XU.O;
        int i3 = c7542s32.U;
        if (i3 == 0) {
            Gg3.i(objA);
            C6518oD1 c6518oD1 = (C6518oD1) this.b.e5.getValue();
            c7542s32.R = this;
            c7542s32.U = 1;
            objA = c6518oD1.a(str, i, str2, z, c7542s32);
            if (objA == xu) {
                return xu;
            }
            i31 = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i31 = c7542s32.R;
            Gg3.i(objA);
        }
        C4912iD1 c4912iD1 = (C4912iD1) objA;
        boolean z2 = c4912iD1.a;
        i31.getClass();
        return new C0111Bb0(c4912iD1.b, c4912iD1.c, z2);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:54:0x0101  */
    /* JADX WARN: Code duplicated, block: B:56:0x0109  */
    /* JADX WARN: Code duplicated, block: B:58:0x0110  */
    /* JADX WARN: Code duplicated, block: B:73:0x017c  */
    /* JADX WARN: Code duplicated, block: B:74:0x017e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0181 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0183  */
    /* JADX WARN: Code duplicated, block: B:78:0x0186  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:80:0x018a  */
    /* JADX WARN: Code duplicated, block: B:81:0x018d  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a5  */
    public final Object k(boolean z, boolean z2, InterfaceC4174fU interfaceC4174fU) {
        C8078u31 c8078u31;
        I31 i31;
        boolean z3;
        I31 i32;
        String str;
        int i;
        boolean z4;
        I31 i33;
        long jElapsedRealtime;
        C8078u31 c8078u32;
        boolean zC;
        boolean z5;
        boolean z6;
        String str2;
        String str3;
        if (interfaceC4174fU instanceof C8078u31) {
            c8078u31 = (C8078u31) interfaceC4174fU;
            int i2 = c8078u31.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8078u31.Z = i2 - Integer.MIN_VALUE;
            } else {
                c8078u31 = new C8078u31(this, interfaceC4174fU);
            }
        } else {
            c8078u31 = new C8078u31(this, interfaceC4174fU);
        }
        Object objH = c8078u31.X;
        XU xu = XU.O;
        int i3 = c8078u31.Z;
        if (i3 != 0) {
            if (i3 == 1) {
                i = c8078u31.V;
                z3 = c8078u31.R;
                str = c8078u31.U;
                i32 = c8078u31.T;
                Gg3.i(objH);
                boolean z7 = i != 0;
                String str4 = str + objH;
                String str5 = z3 ? null : "nothing_to_do";
                i32.getClass();
                return new C0111Bb0(str4, str5, z7);
            }
            if (i3 == 2) {
                z2 = c8078u31.R;
                i31 = c8078u31.T;
                Gg3.i(objH);
                C9561zb0 c9561zb0 = C9561zb0.a;
                if (C9561zb0.f()) {
                    i31.getClass();
                    return new C0111Bb0("Pehle apna chehra save karo — warna watchman har chehre ko anjaan samjhega, tumhe bhi.", "needs_input", false);
                }
                WatchmanActivity watchmanActivity = WatchmanActivity.q0;
                if (Zf3.c()) {
                    return g(i31, true, "Watchman pehle se chal raha hai.");
                }
                MayaForegroundService mayaForegroundService = i31.b;
                try {
                    mayaForegroundService.startActivity(new Intent(mayaForegroundService, (Class<?>) WatchmanActivity.class).addFlags(268435456).putExtra("names", z2));
                } catch (Throwable unused) {
                }
                z4 = z2;
                C8078u31 c8078u33 = c8078u31;
                i33 = i31;
                jElapsedRealtime = SystemClock.elapsedRealtime() + 3500;
                c8078u32 = c8078u33;
            } else if (i3 == 3) {
                jElapsedRealtime = c8078u31.W;
                boolean z8 = c8078u31.R;
                I31 i34 = c8078u31.T;
                Gg3.i(objH);
                z4 = z8;
                c8078u32 = c8078u31;
                i33 = i34;
            } else {
                if (i3 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                zC = c8078u31.S;
                z5 = c8078u31.R;
                i33 = c8078u31.T;
                Gg3.i(objH);
            }
            if (objH != null) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (zC) {
                i33.getClass();
                return new C0111Bb0("Watchman screen nahi khul payi — user Maya app me Settings → Advanced → Faces → Face Lock & more se start kare.", "blocked_by_os", false);
            }
            if (z6) {
                str2 = "Anjaan chehra dikha to photo Telegram pe bhej dungi.";
            } else {
                str2 = "Telegram connect nahi hai, isliye alert sirf phone pe aur 'Who tried to get in' list me aayega.";
            }
            if (z5) {
                str3 = " Saved log aaye to unka naam bolungi; anjaan ke liye alert jaise pehle.";
            } else {
                str3 = "";
            }
            return g(i33, true, "Watchman screen khul gayi aur camera nazar rakh raha hai. User ko bolo phone ko stand pe darwaze ki taraf rakhe aur charger laga de. " + str2 + str3);
        }
        Gg3.i(objH);
        if (!z) {
            WatchmanActivity watchmanActivity2 = WatchmanActivity.q0;
            WatchmanActivity watchmanActivity3 = WatchmanActivity.q0;
            if (watchmanActivity3 == null) {
                z3 = false;
            } else {
                watchmanActivity3.runOnUiThread(new RunnableC1963Sw1(watchmanActivity3, 23));
                z3 = true;
            }
            String str6 = z3 ? "Watchman band kar diya. " : "Watchman pehle se band hai. ";
            c8078u31.T = this;
            c8078u31.U = str6;
            c8078u31.R = z3;
            c8078u31.V = 1;
            c8078u31.Z = 1;
            objH = AbstractC5030if3.h(AbstractC5651l00.b, new C8614w31(this.b, null), c8078u31);
            if (objH == xu) {
                return xu;
            }
            i32 = this;
            str = str6;
            i = 1;
            if (i != 0) {
            }
            String str7 = str + objH;
            if (z3) {
            }
            i32.getClass();
            return new C0111Bb0(str7, str5, z7);
        }
        MayaForegroundService mayaForegroundService2 = this.b;
        GD0 gd0 = MayaForegroundService.T5;
        if (!mayaForegroundService2.u2()) {
            return new C0111Bb0("Camera ki permission band hai (Maya app ki Settings → Advanced → Permissions → 'Camera' → Allow karo).", "needs_permission", false);
        }
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        C8346v31 c8346v31 = new C8346v31(this.b, null);
        c8078u31.T = this;
        c8078u31.R = z2;
        c8078u31.Z = 2;
        if (AbstractC5030if3.h(executorC8203uX, c8346v31, c8078u31) == xu) {
            return xu;
        }
        i31 = this;
        C9561zb0 c9561zb1 = C9561zb0.a;
        if (C9561zb0.f()) {
            i31.getClass();
            return new C0111Bb0("Pehle apna chehra save karo — warna watchman har chehre ko anjaan samjhega, tumhe bhi.", "needs_input", false);
        }
        WatchmanActivity watchmanActivity4 = WatchmanActivity.q0;
        if (Zf3.c()) {
            return g(i31, true, "Watchman pehle se chal raha hai.");
        }
        MayaForegroundService mayaForegroundService3 = i31.b;
        mayaForegroundService3.startActivity(new Intent(mayaForegroundService3, (Class<?>) WatchmanActivity.class).addFlags(268435456).putExtra("names", z2));
        z4 = z2;
        C8078u31 c8078u34 = c8078u31;
        i33 = i31;
        jElapsedRealtime = SystemClock.elapsedRealtime() + 3500;
        c8078u32 = c8078u34;
        do {
            WatchmanActivity watchmanActivity5 = WatchmanActivity.q0;
            if (Zf3.c() || SystemClock.elapsedRealtime() >= jElapsedRealtime) {
                zC = Zf3.c();
                C8179uR c8179uRI = C8179uR.c.I(i33.b.getApplicationContext());
                c8078u32.T = i33;
                c8078u32.R = z4;
                c8078u32.S = zC;
                c8078u32.Z = 4;
                Object objA = c8179uRI.a("telegram", c8078u32);
                if (objA == xu) {
                    return xu;
                }
                boolean z9 = z4;
                objH = objA;
                z5 = z9;
                if (objH != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (zC) {
                    i33.getClass();
                    return new C0111Bb0("Watchman screen nahi khul payi — user Maya app me Settings → Advanced → Faces → Face Lock & more se start kare.", "blocked_by_os", false);
                }
                if (z6) {
                    str2 = "Anjaan chehra dikha to photo Telegram pe bhej dungi.";
                } else {
                    str2 = "Telegram connect nahi hai, isliye alert sirf phone pe aur 'Who tried to get in' list me aayega.";
                }
                if (z5) {
                    str3 = " Saved log aaye to unka naam bolungi; anjaan ke liye alert jaise pehle.";
                } else {
                    str3 = "";
                }
                return g(i33, true, "Watchman screen khul gayi aur camera nazar rakh raha hai. User ko bolo phone ko stand pe darwaze ki taraf rakhe aur charger laga de. " + str2 + str3);
            }
            c8078u32.T = i33;
            c8078u32.R = z4;
            c8078u32.W = jElapsedRealtime;
            c8078u32.Z = 3;
        } while (R03.b(100L, c8078u32) != xu);
        return xu;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(InterfaceC4174fU interfaceC4174fU) {
        C8882x31 c8882x31;
        String str;
        int i;
        I31 i31;
        if (interfaceC4174fU instanceof C8882x31) {
            c8882x31 = (C8882x31) interfaceC4174fU;
            int i2 = c8882x31.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8882x31.W = i2 - Integer.MIN_VALUE;
            } else {
                c8882x31 = new C8882x31(this, interfaceC4174fU);
            }
        } else {
            c8882x31 = new C8882x31(this, interfaceC4174fU);
        }
        Object obj = c8882x31.U;
        XU xu = XU.O;
        int i3 = c8882x31.W;
        if (i3 == 0) {
            Gg3.i(obj);
            H53 h53 = C0835Ia0.b;
            MayaForegroundService mayaForegroundService = this.b;
            if (h53.m(mayaForegroundService.getApplicationContext()).a.getLong("watch_started_at", 0L) <= 0) {
                return new C0111Bb0("Watchman abhi tak kabhi chala nahi — 'darwaze pe nazar rakho' bolo to shuru karun.", "nothing_to_do", false);
            }
            WatchmanActivity watchmanActivity = WatchmanActivity.q0;
            String str2 = Zf3.c() ? "Watchman abhi chal raha hai. " : "Watchman abhi band hai. ";
            c8882x31.R = this;
            c8882x31.S = str2;
            c8882x31.T = 1;
            c8882x31.W = 1;
            Object objH = AbstractC5030if3.h(AbstractC5651l00.b, new C8614w31(mayaForegroundService, null), c8882x31);
            if (objH == xu) {
                return xu;
            }
            str = str2;
            obj = objH;
            i = 1;
            i31 = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = c8882x31.T;
            str = c8882x31.S;
            i31 = c8882x31.R;
            Gg3.i(obj);
        }
        return g(i31, i != 0, str + obj);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:102:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:104:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:105:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:108:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:109:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:112:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:114:0x0308 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x030a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x030c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x030e  */
    /* JADX WARN: Code duplicated, block: B:120:0x0317  */
    /* JADX WARN: Code duplicated, block: B:121:0x031a  */
    /* JADX WARN: Code duplicated, block: B:122:0x032a  */
    /* JADX WARN: Code duplicated, block: B:126:0x0359  */
    /* JADX WARN: Code duplicated, block: B:127:0x035c  */
    /* JADX WARN: Code duplicated, block: B:134:0x0311 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0136  */
    /* JADX WARN: Code duplicated, block: B:62:0x0150  */
    /* JADX WARN: Code duplicated, block: B:64:0x0165 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x0166  */
    /* JADX WARN: Code duplicated, block: B:68:0x016f  */
    /* JADX WARN: Code duplicated, block: B:70:0x0187  */
    /* JADX WARN: Code duplicated, block: B:73:0x01a9 A[LOOP:2: B:71:0x01a3->B:73:0x01a9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:0x0204  */
    /* JADX WARN: Code duplicated, block: B:84:0x020f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0223 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:87:0x0224  */
    /* JADX WARN: Code duplicated, block: B:90:0x022b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0232  */
    /* JADX WARN: Code duplicated, block: B:95:0x0269 A[LOOP:0: B:93:0x0263->B:95:0x0269, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:98:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:99:0x02ac  */
    /* JADX WARN: Instruction removed from duplicated block: B:60:0x0136, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:68:0x016f, please report this as an issue */
    public final Object m(String str, InterfaceC4174fU interfaceC4174fU) {
        C9150y31 c9150y31;
        Context context;
        String str2;
        I31 i31;
        I31 i32;
        C9036xd1 c9036xd1;
        Object objH;
        C9036xd1 c9036xd2;
        I31 i33;
        List list;
        ArrayList arrayList;
        Iterator it;
        C3174bj0 c3174bj0;
        Object objH2;
        C3174bj0 c3174bj1;
        I31 i34;
        List list2;
        long j;
        long jC;
        ArrayList arrayList2;
        Iterator it2;
        String strF;
        ArrayList arrayList3;
        Iterator it3;
        String str3;
        String strJ;
        C3134bb0 c3134bb0;
        int iOrdinal;
        String string;
        if (interfaceC4174fU instanceof C9150y31) {
            c9150y31 = (C9150y31) interfaceC4174fU;
            int i = c9150y31.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c9150y31.W = i - Integer.MIN_VALUE;
            } else {
                c9150y31 = new C9150y31(this, interfaceC4174fU);
            }
        } else {
            c9150y31 = new C9150y31(this, interfaceC4174fU);
        }
        Object objH3 = c9150y31.U;
        XU xu = XU.O;
        int i2 = c9150y31.W;
        if (i2 == 0) {
            Gg3.i(objH3);
            Context applicationContext = this.b.getApplicationContext();
            int i3 = Build.VERSION.SDK_INT;
            if (i3 < 34 ? i3 < 33 ? AbstractC4986iW.d(applicationContext, "android.permission.READ_EXTERNAL_STORAGE") != 0 : AbstractC4986iW.d(applicationContext, "android.permission.READ_MEDIA_IMAGES") != 0 : !(AbstractC4986iW.d(applicationContext, "android.permission.READ_MEDIA_IMAGES") == 0 || AbstractC4986iW.d(applicationContext, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") == 0)) {
                return new C0111Bb0("Gallery ki photos padhne ki permission nahi hai. User ko bolo Settings → Advanced → Permissions me Photos allow kare.", "needs_input", false);
            }
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C9418z31 c9418z31 = new C9418z31(applicationContext, null);
            c9150y31.R = this;
            c9150y31.S = str;
            c9150y31.T = applicationContext;
            c9150y31.W = 1;
            if (AbstractC5030if3.h(executorC8203uX, c9418z31, c9150y31) == xu) {
                return xu;
            }
            context = applicationContext;
            str2 = str;
            i31 = this;
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    context = c9150y31.T;
                    str2 = (String) c9150y31.S;
                    i31 = c9150y31.R;
                    Gg3.i(objH3);
                    c9036xd1 = (C9036xd1) objH3;
                    if (c9036xd1 == null) {
                        String str4 = "'" + str2 + "' naam ya path ki koi photo nahi mili — poora path do (jaise /sdcard/Maya/photo.jpg).";
                        i31.getClass();
                        return new C0111Bb0(str4, "not_found", false);
                    }
                    AX ax = AbstractC5651l00.a;
                    C31 c31 = new C31(context, c9036xd1, null);
                    c9150y31.R = i31;
                    c9150y31.S = c9036xd1;
                    c9150y31.T = null;
                    c9150y31.W = 3;
                    objH = AbstractC5030if3.h(ax, c31, c9150y31);
                    if (objH == xu) {
                        return xu;
                    }
                    c9036xd2 = c9036xd1;
                    objH3 = objH;
                    i33 = i31;
                } else {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            context = (Context) c9150y31.S;
                            i32 = c9150y31.R;
                            Gg3.i(objH3);
                            c3174bj0 = (C3174bj0) objH3;
                            if (c3174bj0 == null) {
                                i32.getClass();
                                return new C0111Bb0("Gallery me koi photo nahi mili.", "not_found", false);
                            }
                            AX ax2 = AbstractC5651l00.a;
                            D31 d31 = new D31(context, c3174bj0, null);
                            c9150y31.R = i32;
                            c9150y31.S = c3174bj0;
                            c9150y31.W = 5;
                            objH2 = AbstractC5030if3.h(ax2, d31, c9150y31);
                            if (objH2 == xu) {
                                return xu;
                            }
                            c3174bj1 = c3174bj0;
                            objH3 = objH2;
                            i34 = i32;
                        } else {
                            if (i2 != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            c3174bj1 = (C3174bj0) c9150y31.S;
                            i34 = c9150y31.R;
                            Gg3.i(objH3);
                        }
                        list2 = (List) objH3;
                        if (list2 == null) {
                            return g(i34, false, "Photo khul nahi paayi, ya chehra model is phone pe nahi chal raha.");
                        }
                        MayaForegroundService mayaForegroundService = i34.b;
                        GD0 gd0 = MayaForegroundService.T5;
                        mayaForegroundService.J2(list2);
                        j = 60;
                        jC = AbstractC9316yf3.c(((System.currentTimeMillis() / ((long) 1000)) - c3174bj1.c) / j, 0L);
                        File file = AbstractC3806e6.a;
                        int size = list2.size();
                        arrayList2 = new ArrayList(AbstractC7088qM.r(list2, 10));
                        it2 = list2.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(AbstractC5868ln2.p0(3, ((P90) it2.next()).b.a.name()));
                        }
                        AbstractC3806e6.c("FACE photo n=" + size + " kinds=" + arrayList2 + " age=" + jC + "m");
                        if (jC < 1) {
                            strF = "abhi-abhi li gayi";
                        } else if (jC < 60) {
                            strF = AbstractC1329Mu.f(jC, " minute pehle ki");
                        } else if (jC < 1440) {
                            strF = AbstractC1329Mu.f(jC / j, " ghante pehle ki");
                        } else {
                            strF = AbstractC1329Mu.f(jC / ((long) 1440), " din pehle ki");
                        }
                        if (list2.isEmpty()) {
                            strJ = AbstractC6079mb1.e("Gallery ki sabse nayi photo (", strF, ") me koi chehra nahi mila.");
                        } else {
                            arrayList3 = new ArrayList(AbstractC7088qM.r(list2, 10));
                            it3 = list2.iterator();
                            while (it3.hasNext()) {
                                C3401cb0 c3401cb0 = ((P90) it3.next()).b;
                                c3134bb0 = c3401cb0.b;
                                iOrdinal = c3401cb0.a.ordinal();
                                if (iOrdinal != 0) {
                                    String strH = K73.h(c3134bb0.c);
                                    String strD = K73.d(c3134bb0.a);
                                    StringBuilder sb = new StringBuilder();
                                    AbstractC0707Gu0.p(sb, c3134bb0.b, " (", strH, ") — pakka");
                                    sb.append(strD);
                                    string = sb.toString();
                                } else if (iOrdinal != 1) {
                                    string = NK.h(new StringBuilder("shayad "), c3134bb0.b, " — pakka nahi");
                                } else if (iOrdinal != 2) {
                                    string = "ek anjaan chehra";
                                } else {
                                    if (iOrdinal == 3) {
                                        throw new C6288nN();
                                    }
                                    string = "ek chehra bahut chhota hai, pehchana nahi ja sakta";
                                }
                                arrayList3.add(string);
                            }
                            int size2 = list2.size();
                            if (list2.size() == 1) {
                                str3 = "a";
                            } else {
                                str3 = "e";
                            }
                            strJ = AbstractC1329Mu.j(AbstractC1329Mu.l("Gallery ki sabse nayi photo (", size2, strF, ") me ", " chehr"), str3, ": ", AbstractC6552oM.Q(arrayList3, "; ", null, null, null, 62), ". Sirf 'pakka' waalon ka naam lo. Photo unhe bhejni ho to PEHLE user se poochho, 'haan' ke baad har ek ke phone contact naam pe whatsapp_send_file (type=image, query khali — wahi sabse nayi photo jaati hai) chalao. Anjaan ka naam guess mat karo.");
                        }
                        return new C0111Bb0(strJ, null, true);
                    }
                    c9036xd2 = (C9036xd1) c9150y31.S;
                    i33 = c9150y31.R;
                    Gg3.i(objH3);
                }
                list = (List) objH3;
                if (list == null) {
                    return g(i33, false, "Photo '" + c9036xd2.a + "' khul nahi paayi, ya chehra model is phone pe nahi chal raha.");
                }
                MayaForegroundService mayaForegroundService2 = i33.b;
                GD0 gd1 = MayaForegroundService.T5;
                mayaForegroundService2.J2(list);
                File file2 = AbstractC3806e6.a;
                int size3 = list.size();
                arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
                it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(AbstractC5868ln2.p0(3, ((P90) it.next()).b.a.name()));
                }
                AbstractC3806e6.c("FACE photo by-path n=" + size3 + " kinds=" + arrayList);
                return new C0111Bb0(AbstractC1258Mc0.j("Photo '", c9036xd2.a, "': ", K73.e(list)), null, true);
            }
            context = c9150y31.T;
            str2 = (String) c9150y31.S;
            i31 = c9150y31.R;
            Gg3.i(objH3);
        }
        if (!AbstractC6078mb0.g(context)) {
            AbstractC6078mb0.c(context);
            i31.getClass();
            return new C0111Bb0("Chehra pehchanne ka model abhi download ho raha hai — ek-do minute me dobara poochhna.", "needs_input", false);
        }
        C9561zb0 c9561zb0 = C9561zb0.a;
        if (C9561zb0.f()) {
            i31.getClass();
            return new C0111Bb0("Koi chehra save nahi hai, isliye photo me kisi ko naam se nahi pehchan sakti.", "needs_input", false);
        }
        if (!AbstractC8011tn2.o(str2)) {
            if (AbstractC6089md1.b(str2)) {
                String str5 = "'" + str2 + "' Termux ke private folder me hai — pehle termux_run se use /sdcard me copy karo, phir us path ke saath dobara chalao.";
                i31.getClass();
                return new C0111Bb0(str5, "needs_input", false);
            }
            ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
            A31 a31 = new A31(null, context, str2);
            c9150y31.R = i31;
            c9150y31.S = str2;
            c9150y31.T = context;
            c9150y31.W = 2;
            objH3 = AbstractC5030if3.h(executorC8203uX2, a31, c9150y31);
            if (objH3 == xu) {
                return xu;
            }
            c9036xd1 = (C9036xd1) objH3;
            if (c9036xd1 == null) {
                String str6 = "'" + str2 + "' naam ya path ki koi photo nahi mili — poora path do (jaise /sdcard/Maya/photo.jpg).";
                i31.getClass();
                return new C0111Bb0(str6, "not_found", false);
            }
            AX ax3 = AbstractC5651l00.a;
            C31 c32 = new C31(context, c9036xd1, null);
            c9150y31.R = i31;
            c9150y31.S = c9036xd1;
            c9150y31.T = null;
            c9150y31.W = 3;
            objH = AbstractC5030if3.h(ax3, c32, c9150y31);
            if (objH == xu) {
                return xu;
            }
            c9036xd2 = c9036xd1;
            objH3 = objH;
            i33 = i31;
            list = (List) objH3;
            if (list == null) {
                return g(i33, false, "Photo '" + c9036xd2.a + "' khul nahi paayi, ya chehra model is phone pe nahi chal raha.");
            }
            MayaForegroundService mayaForegroundService3 = i33.b;
            GD0 gd2 = MayaForegroundService.T5;
            mayaForegroundService3.J2(list);
            File file3 = AbstractC3806e6.a;
            int size4 = list.size();
            arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
            it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractC5868ln2.p0(3, ((P90) it.next()).b.a.name()));
            }
            AbstractC3806e6.c("FACE photo by-path n=" + size4 + " kinds=" + arrayList);
            return new C0111Bb0(AbstractC1258Mc0.j("Photo '", c9036xd2.a, "': ", K73.e(list)), null, true);
        }
        ExecutorC8203uX executorC8203uX3 = AbstractC5651l00.b;
        B31 b31 = new B31(context, null);
        c9150y31.R = i31;
        c9150y31.S = context;
        c9150y31.T = null;
        c9150y31.W = 4;
        objH3 = AbstractC5030if3.h(executorC8203uX3, b31, c9150y31);
        if (objH3 == xu) {
            return xu;
        }
        i32 = i31;
        c3174bj0 = (C3174bj0) objH3;
        if (c3174bj0 == null) {
            i32.getClass();
            return new C0111Bb0("Gallery me koi photo nahi mili.", "not_found", false);
        }
        AX ax4 = AbstractC5651l00.a;
        D31 d32 = new D31(context, c3174bj0, null);
        c9150y31.R = i32;
        c9150y31.S = c3174bj0;
        c9150y31.W = 5;
        objH2 = AbstractC5030if3.h(ax4, d32, c9150y31);
        if (objH2 == xu) {
            return xu;
        }
        c3174bj1 = c3174bj0;
        objH3 = objH2;
        i34 = i32;
        list2 = (List) objH3;
        if (list2 == null) {
            return g(i34, false, "Photo khul nahi paayi, ya chehra model is phone pe nahi chal raha.");
        }
        MayaForegroundService mayaForegroundService4 = i34.b;
        GD0 gd3 = MayaForegroundService.T5;
        mayaForegroundService4.J2(list2);
        j = 60;
        jC = AbstractC9316yf3.c(((System.currentTimeMillis() / ((long) 1000)) - c3174bj1.c) / j, 0L);
        File file4 = AbstractC3806e6.a;
        int size5 = list2.size();
        arrayList2 = new ArrayList(AbstractC7088qM.r(list2, 10));
        it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(AbstractC5868ln2.p0(3, ((P90) it2.next()).b.a.name()));
        }
        AbstractC3806e6.c("FACE photo n=" + size5 + " kinds=" + arrayList2 + " age=" + jC + "m");
        if (jC < 1) {
            strF = "abhi-abhi li gayi";
        } else if (jC < 60) {
            strF = AbstractC1329Mu.f(jC, " minute pehle ki");
        } else if (jC < 1440) {
            strF = AbstractC1329Mu.f(jC / j, " ghante pehle ki");
        } else {
            strF = AbstractC1329Mu.f(jC / ((long) 1440), " din pehle ki");
        }
        if (list2.isEmpty()) {
            strJ = AbstractC6079mb1.e("Gallery ki sabse nayi photo (", strF, ") me koi chehra nahi mila.");
        } else {
            arrayList3 = new ArrayList(AbstractC7088qM.r(list2, 10));
            it3 = list2.iterator();
            while (it3.hasNext()) {
                C3401cb0 c3401cb1 = ((P90) it3.next()).b;
                c3134bb0 = c3401cb1.b;
                iOrdinal = c3401cb1.a.ordinal();
                if (iOrdinal != 0) {
                    String strH2 = K73.h(c3134bb0.c);
                    String strD2 = K73.d(c3134bb0.a);
                    StringBuilder sb2 = new StringBuilder();
                    AbstractC0707Gu0.p(sb2, c3134bb0.b, " (", strH2, ") — pakka");
                    sb2.append(strD2);
                    string = sb2.toString();
                } else if (iOrdinal != 1) {
                    string = NK.h(new StringBuilder("shayad "), c3134bb0.b, " — pakka nahi");
                } else if (iOrdinal != 2) {
                    string = "ek anjaan chehra";
                } else {
                    if (iOrdinal == 3) {
                        throw new C6288nN();
                    }
                    string = "ek chehra bahut chhota hai, pehchana nahi ja sakta";
                }
                arrayList3.add(string);
            }
            int size6 = list2.size();
            if (list2.size() == 1) {
                str3 = "a";
            } else {
                str3 = "e";
            }
            strJ = AbstractC1329Mu.j(AbstractC1329Mu.l("Gallery ki sabse nayi photo (", size6, strF, ") me ", " chehr"), str3, ": ", AbstractC6552oM.Q(arrayList3, "; ", null, null, null, 62), ". Sirf 'pakka' waalon ka naam lo. Photo unhe bhejni ho to PEHLE user se poochho, 'haan' ke baad har ek ke phone contact naam pe whatsapp_send_file (type=image, query khali — wahi sabse nayi photo jaati hai) chalao. Anjaan ka naam guess mat karo.");
        }
        return new C0111Bb0(strJ, null, true);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x019b  */
    /* JADX WARN: Code duplicated, block: B:102:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:111:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:113:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:116:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:118:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:120:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:127:0x020b  */
    /* JADX WARN: Code duplicated, block: B:130:0x0214  */
    /* JADX WARN: Code duplicated, block: B:132:0x021d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:134:0x0221  */
    /* JADX WARN: Code duplicated, block: B:136:0x0227  */
    /* JADX WARN: Code duplicated, block: B:139:0x022e  */
    /* JADX WARN: Code duplicated, block: B:142:0x0238  */
    /* JADX WARN: Code duplicated, block: B:147:0x0250 A[LOOP:4: B:114:0x01d4->B:147:0x0250, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:150:0x026e  */
    /* JADX WARN: Code duplicated, block: B:169:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:181:0x0303 A[Catch: all -> 0x034e, TRY_LEAVE, TryCatch #3 {all -> 0x034e, blocks: (B:199:0x038d, B:204:0x0396, B:205:0x0398, B:167:0x02cc, B:181:0x0303, B:187:0x0351, B:171:0x02e0, B:173:0x02e8, B:175:0x02ee), top: B:214:0x02cc }] */
    /* JADX WARN: Code duplicated, block: B:186:0x0350  */
    /* JADX WARN: Code duplicated, block: B:190:0x0369 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:191:0x036a  */
    /* JADX WARN: Code duplicated, block: B:194:0x0374 A[Catch: all -> 0x038b, TRY_LEAVE, TryCatch #2 {all -> 0x038b, blocks: (B:192:0x036e, B:194:0x0374), top: B:212:0x036e }] */
    /* JADX WARN: Code duplicated, block: B:223:0x0257 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x0257 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x0246 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x0246 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:0x0246 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x024e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:? A[LOOP:5: B:140:0x0232->B:242:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Instruction removed from duplicated block: B:181:0x0303, please report this as an issue */
    public final Object n(String str, InterfaceC4174fU interfaceC4174fU) {
        E31 e31;
        String strD;
        MayaForegroundService mayaForegroundService;
        I31 i31;
        I31 i32;
        String str2;
        Set set;
        int iMin;
        String strI2;
        int i;
        String str3;
        String str4;
        boolean z;
        List list;
        Iterator it;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        long j;
        long jCurrentTimeMillis;
        C6614ob0 c6614ob0;
        C6346nb0 c6346nb0;
        long j2;
        long j3;
        C6346nb0 c6346nb1;
        MayaForegroundService mayaForegroundService2;
        long j4;
        Object objO;
        String str5;
        long j5;
        boolean z2;
        InterfaceC0460Ek1 interfaceC0460Ek3;
        C0111Bb0 c0111Bb0;
        int i2 = 2;
        int i3 = 1;
        if (interfaceC4174fU instanceof E31) {
            e31 = (E31) interfaceC4174fU;
            int i4 = e31.Y;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                e31.Y = i4 - Integer.MIN_VALUE;
            } else {
                e31 = new E31(this, interfaceC4174fU);
            }
        } else {
            e31 = new E31(this, interfaceC4174fU);
        }
        Object objD = e31.W;
        XU xu = XU.O;
        int i5 = e31.Y;
        boolean z3 = false;
        if (i5 != 0) {
            if (i5 == 1) {
                i32 = (I31) e31.R;
                Gg3.i(objD);
                C8592vz c8592vz = (C8592vz) objD;
                return g(i32, c8592vz.a, c8592vz.b);
            }
            if (i5 == 2) {
                MayaForegroundService mayaForegroundService3 = e31.U;
                InterfaceC0460Ek1 interfaceC0460Ek4 = (InterfaceC0460Ek1) e31.T;
                String str6 = (String) e31.S;
                i31 = (I31) e31.R;
                Gg3.i(objD);
                mayaForegroundService = mayaForegroundService3;
                strD = str6;
                interfaceC0460Ek1 = interfaceC0460Ek4;
                interfaceC0460Ek2 = interfaceC0460Ek1;
                try {
                    j = C4133fJ2.b.get();
                    jCurrentTimeMillis = System.currentTimeMillis();
                    c6614ob0 = mayaForegroundService.U4;
                    c6346nb0 = c6614ob0.b;
                    if (c6346nb0 == null && AbstractC2894ag3.b(c6346nb0.b, strD) && c6346nb0.c == j) {
                        long j6 = c6614ob0.a;
                        j2 = j;
                        j3 = jCurrentTimeMillis - c6346nb0.a;
                        if (0 > j3 && j3 <= j6) {
                            c6346nb1 = c6346nb0;
                        }
                        if (c6346nb1 != null) {
                            File file = AbstractC3806e6.a;
                            AbstractC3806e6.c("FACE whose repeat " + (jCurrentTimeMillis - c6346nb1.a) + "ms — kept quiet");
                            String str7 = "Ye scan abhi " + ((jCurrentTimeMillis - c6346nb1.a) / ((long) 1000)) + " second pehle ho chuka aur user ko jawab mil chuka hai. DOBARA mat bolo — chup raho jab tak user kuch naya na pooche.";
                            i31.getClass();
                            C0111Bb0 c0111Bb1 = new C0111Bb0(str7, "nothing_to_do", true);
                            ((C0772Hk1) interfaceC0460Ek2).f(null);
                            return c0111Bb1;
                        }
                        mayaForegroundService.W4 = true;
                        try {
                            e31.R = strD;
                            e31.S = interfaceC0460Ek2;
                            e31.T = mayaForegroundService;
                            e31.U = null;
                            j4 = j2;
                            e31.V = j4;
                            e31.Y = 3;
                            objO = i31.o(strD, e31);
                            if (objO == xu) {
                                return xu;
                            }
                            str5 = strD;
                            mayaForegroundService2 = mayaForegroundService;
                            j5 = j4;
                            objD = objO;
                            interfaceC0460Ek3 = interfaceC0460Ek2;
                        } catch (Throwable th) {
                            th = th;
                            mayaForegroundService2 = mayaForegroundService;
                            z2 = false;
                            mayaForegroundService2.W4 = z2;
                            throw th;
                        }
                    } else {
                        j2 = j;
                    }
                    if (c6346nb1 != null) {
                        File file2 = AbstractC3806e6.a;
                        AbstractC3806e6.c("FACE whose repeat " + (jCurrentTimeMillis - c6346nb1.a) + "ms — kept quiet");
                        String str8 = "Ye scan abhi " + ((jCurrentTimeMillis - c6346nb1.a) / ((long) 1000)) + " second pehle ho chuka aur user ko jawab mil chuka hai. DOBARA mat bolo — chup raho jab tak user kuch naya na pooche.";
                        i31.getClass();
                        C0111Bb0 c0111Bb2 = new C0111Bb0(str8, "nothing_to_do", true);
                        ((C0772Hk1) interfaceC0460Ek2).f(null);
                        return c0111Bb2;
                    }
                    mayaForegroundService.W4 = true;
                    e31.R = strD;
                    e31.S = interfaceC0460Ek2;
                    e31.T = mayaForegroundService;
                    e31.U = null;
                    j4 = j2;
                    e31.V = j4;
                    e31.Y = 3;
                    objO = i31.o(strD, e31);
                    if (objO == xu) {
                        return xu;
                    }
                    str5 = strD;
                    mayaForegroundService2 = mayaForegroundService;
                    j5 = j4;
                    objD = objO;
                    interfaceC0460Ek3 = interfaceC0460Ek2;
                } catch (Throwable th2) {
                    ((C0772Hk1) interfaceC0460Ek2).f(null);
                    throw th2;
                }
            } else {
                if (i5 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j7 = e31.V;
                mayaForegroundService2 = (MayaForegroundService) e31.T;
                InterfaceC0460Ek1 interfaceC0460Ek5 = (InterfaceC0460Ek1) e31.S;
                String str9 = (String) e31.R;
                try {
                    Gg3.i(objD);
                    str5 = str9;
                    j5 = j7;
                    interfaceC0460Ek3 = interfaceC0460Ek5;
                } catch (Throwable th3) {
                    th = th3;
                    z2 = false;
                }
            }
            try {
                c0111Bb0 = (C0111Bb0) objD;
                if (c0111Bb0.a) {
                    C6614ob0 c6614ob1 = mayaForegroundService2.U4;
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    String str10 = c0111Bb0.b;
                    c6614ob1.getClass();
                    c6614ob1.b = new C6346nb0(jCurrentTimeMillis2, j5, str5, str10);
                }
                mayaForegroundService2.W4 = false;
                ((C0772Hk1) interfaceC0460Ek3).f(null);
                return c0111Bb0;
            } catch (Throwable th4) {
                th = th4;
                z2 = false;
                mayaForegroundService2.W4 = z2;
                throw th;
            }
        }
        Gg3.i(objD);
        String strD2 = UH0.d(UH0.a, 0L, 3);
        if (strD2 == null) {
            strD2 = "";
        }
        if (!AbstractC8011tn2.o(strD2)) {
            ArrayList arrayListG = AbstractC5269ja0.g(strD2);
            if (!arrayListG.isEmpty()) {
                Iterator it2 = arrayListG.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        String str11 = (String) it2.next();
                        if (!AbstractC5269ja0.c(str11) && !AbstractC5269ja0.q.contains(str11) && !AbstractC5269ja0.w.contains(str11)) {
                            List list2 = AbstractC5269ja0.e;
                            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                Iterator it3 = list2.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        continue;
                                    } else if (AbstractC8011tn2.u(str11, (String) it3.next(), false)) {
                                    }
                                }
                            }
                        }
                        Iterator it4 = arrayListG.iterator();
                        int i6 = 0;
                        while (true) {
                            if (it4.hasNext()) {
                                int i7 = i6 + 1;
                                String str12 = (String) it4.next();
                                if (AbstractC5269ja0.o.contains(str12) || AbstractC5269ja0.v.contains(str12)) {
                                    String str13 = (String) AbstractC6552oM.L(i7, arrayListG);
                                    if ((AbstractC5269ja0.r.contains(str12) && !AbstractC5269ja0.x.contains(str12)) || str13 == null || (!AbstractC5269ja0.s.contains(str13) && !AbstractC5269ja0.y.contains(str13))) {
                                        if ((!AbstractC8011tn2.u(str12, "bhul", z3) && !AbstractC8011tn2.u(str12, "bhool", z3) && !AbstractC8011tn2.u(str12, "भूल", z3)) || str13 == null) {
                                            str2 = (String) AbstractC6552oM.L(i6 - 1, arrayListG);
                                            Set set2 = AbstractC5269ja0.L;
                                            set = AbstractC5269ja0.m;
                                            if (str2 != null) {
                                                iMin = Math.min(i6 + i2, arrayListG.size() - i3);
                                                if (i7 <= iMin) {
                                                    i = i7;
                                                    while (true) {
                                                        str3 = (String) arrayListG.get(i);
                                                        if (set.contains(str3)) {
                                                            str4 = (String) AbstractC6552oM.L(i + 1, arrayListG);
                                                            if (str4 == null) {
                                                                z = z3;
                                                            } else {
                                                                z = z3;
                                                            }
                                                            if (AbstractC2894ag3.b(str3, "na")) {
                                                                if (str4 != null) {
                                                                    list = AbstractC5269ja0.u;
                                                                    if (list instanceof Collection) {
                                                                        it = list.iterator();
                                                                        while (true) {
                                                                            if (!it.hasNext()) {
                                                                                continue;
                                                                            } else if (AbstractC8011tn2.u(str4, (String) it.next(), false)) {
                                                                            }
                                                                        }
                                                                    } else {
                                                                        it = list.iterator();
                                                                        while (true) {
                                                                            if (!it.hasNext()) {
                                                                                continue;
                                                                            } else if (AbstractC8011tn2.u(str4, (String) it.next(), false)) {
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    continue;
                                                                }
                                                            } else if (str4 != null) {
                                                                list = AbstractC5269ja0.u;
                                                                if (list instanceof Collection) {
                                                                    it = list.iterator();
                                                                    while (true) {
                                                                        if (!it.hasNext()) {
                                                                            continue;
                                                                        } else if (AbstractC8011tn2.u(str4, (String) it.next(), false)) {
                                                                        }
                                                                    }
                                                                } else {
                                                                    it = list.iterator();
                                                                    while (true) {
                                                                        if (!it.hasNext()) {
                                                                            continue;
                                                                        } else if (AbstractC8011tn2.u(str4, (String) it.next(), false)) {
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                continue;
                                                            }
                                                            if (i != iMin) {
                                                                i++;
                                                                z3 = false;
                                                            }
                                                        } else {
                                                            str4 = (String) AbstractC6552oM.L(i + 1, arrayListG);
                                                            if (str4 == null) {
                                                                z = z3;
                                                            } else {
                                                                z = z3;
                                                            }
                                                            if (AbstractC2894ag3.b(str3, "na")) {
                                                                if (str4 != null) {
                                                                    list = AbstractC5269ja0.u;
                                                                    if (list instanceof Collection) {
                                                                        it = list.iterator();
                                                                        while (true) {
                                                                            if (!it.hasNext()) {
                                                                                continue;
                                                                            } else if (AbstractC8011tn2.u(str4, (String) it.next(), false)) {
                                                                            }
                                                                        }
                                                                    } else {
                                                                        it = list.iterator();
                                                                        while (true) {
                                                                            if (!it.hasNext()) {
                                                                                continue;
                                                                            } else if (AbstractC8011tn2.u(str4, (String) it.next(), false)) {
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    continue;
                                                                }
                                                            } else if (str4 != null) {
                                                                list = AbstractC5269ja0.u;
                                                                if (list instanceof Collection) {
                                                                    it = list.iterator();
                                                                    while (true) {
                                                                        if (!it.hasNext()) {
                                                                            continue;
                                                                        } else if (AbstractC8011tn2.u(str4, (String) it.next(), false)) {
                                                                        }
                                                                    }
                                                                } else {
                                                                    it = list.iterator();
                                                                    while (true) {
                                                                        if (!it.hasNext()) {
                                                                            continue;
                                                                        } else if (AbstractC8011tn2.u(str4, (String) it.next(), false)) {
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                continue;
                                                            }
                                                            if (i != iMin) {
                                                                i++;
                                                                z3 = false;
                                                            }
                                                        }
                                                    }
                                                }
                                                AbstractC3806e6.c("FACE whose_face asked OFF -> off path, no scan");
                                                MayaForegroundService mayaForegroundService4 = this.b;
                                                GD0 gd0 = MayaForegroundService.T5;
                                                mayaForegroundService4.getClass();
                                                strI2 = MayaForegroundService.I2("serviceFaceOff", new C5911ly1[0]);
                                                if (strI2 == null) {
                                                    strI2 = "User face feature band karna chahta hai: camera mat kholo. Face Lock Settings → Advanced → Faces me band hota hai; saved chehra forget_face se.";
                                                }
                                                return new C0111Bb0(strI2, "needs_input", false);
                                            }
                                            iMin = Math.min(i6 + i2, arrayListG.size() - i3);
                                            if (i7 <= iMin) {
                                                i = i7;
                                                while (true) {
                                                    str3 = (String) arrayListG.get(i);
                                                    if (set.contains(str3)) {
                                                        str4 = (String) AbstractC6552oM.L(i + 1, arrayListG);
                                                        if (str4 == null) {
                                                            z = z3;
                                                        } else {
                                                            z = z3;
                                                        }
                                                        if (AbstractC2894ag3.b(str3, "na")) {
                                                            if (str4 != null) {
                                                                list = AbstractC5269ja0.u;
                                                                if (list instanceof Collection) {
                                                                    it = list.iterator();
                                                                    while (true) {
                                                                        if (!it.hasNext()) {
                                                                            continue;
                                                                        } else if (AbstractC8011tn2.u(str4, (String) it.next(), false)) {
                                                                        }
                                                                    }
                                                                } else {
                                                                    it = list.iterator();
                                                                    while (true) {
                                                                        if (!it.hasNext()) {
                                                                            continue;
                                                                        } else if (AbstractC8011tn2.u(str4, (String) it.next(), false)) {
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                continue;
                                                            }
                                                        } else if (str4 != null) {
                                                            list = AbstractC5269ja0.u;
                                                            if (list instanceof Collection) {
                                                                it = list.iterator();
                                                                while (true) {
                                                                    if (!it.hasNext()) {
                                                                        continue;
                                                                    } else if (AbstractC8011tn2.u(str4, (String) it.next(), false)) {
                                                                    }
                                                                }
                                                            } else {
                                                                it = list.iterator();
                                                                while (true) {
                                                                    if (!it.hasNext()) {
                                                                        continue;
                                                                    } else if (AbstractC8011tn2.u(str4, (String) it.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            continue;
                                                        }
                                                        if (i != iMin) {
                                                            i++;
                                                            z3 = false;
                                                        }
                                                    } else {
                                                        str4 = (String) AbstractC6552oM.L(i + 1, arrayListG);
                                                        if (str4 == null) {
                                                            z = z3;
                                                        } else {
                                                            z = z3;
                                                        }
                                                        if (AbstractC2894ag3.b(str3, "na")) {
                                                            if (str4 != null) {
                                                                list = AbstractC5269ja0.u;
                                                                if (list instanceof Collection) {
                                                                    it = list.iterator();
                                                                    while (true) {
                                                                        if (!it.hasNext()) {
                                                                            continue;
                                                                        } else if (AbstractC8011tn2.u(str4, (String) it.next(), false)) {
                                                                        }
                                                                    }
                                                                } else {
                                                                    it = list.iterator();
                                                                    while (true) {
                                                                        if (!it.hasNext()) {
                                                                            continue;
                                                                        } else if (AbstractC8011tn2.u(str4, (String) it.next(), false)) {
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                continue;
                                                            }
                                                        } else if (str4 != null) {
                                                            list = AbstractC5269ja0.u;
                                                            if (list instanceof Collection) {
                                                                it = list.iterator();
                                                                while (true) {
                                                                    if (!it.hasNext()) {
                                                                        continue;
                                                                    } else if (AbstractC8011tn2.u(str4, (String) it.next(), false)) {
                                                                    }
                                                                }
                                                            } else {
                                                                it = list.iterator();
                                                                while (true) {
                                                                    if (!it.hasNext()) {
                                                                        continue;
                                                                    } else if (AbstractC8011tn2.u(str4, (String) it.next(), false)) {
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            continue;
                                                        }
                                                        if (i != iMin) {
                                                            i++;
                                                            z3 = false;
                                                        }
                                                    }
                                                }
                                            }
                                            AbstractC3806e6.c("FACE whose_face asked OFF -> off path, no scan");
                                            MayaForegroundService mayaForegroundService5 = this.b;
                                            GD0 gd1 = MayaForegroundService.T5;
                                            mayaForegroundService5.getClass();
                                            strI2 = MayaForegroundService.I2("serviceFaceOff", new C5911ly1[0]);
                                            if (strI2 == null) {
                                                strI2 = "User face feature band karna chahta hai: camera mat kholo. Face Lock Settings → Advanced → Faces me band hota hai; saved chehra forget_face se.";
                                            }
                                            return new C0111Bb0(strI2, "needs_input", false);
                                        }
                                        List list3 = AbstractC5269ja0.t;
                                        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                            Iterator it5 = list3.iterator();
                                            while (true) {
                                                if (it5.hasNext()) {
                                                    if (AbstractC8011tn2.u(str13, (String) it5.next(), z3)) {
                                                    }
                                                } else if (!AbstractC5269ja0.z.contains(str13)) {
                                                    continue;
                                                } else {
                                                    str2 = (String) AbstractC6552oM.L(i6 - 1, arrayListG);
                                                    Set set3 = AbstractC5269ja0.L;
                                                    set = AbstractC5269ja0.m;
                                                    if (str2 != null || (!set.contains(str2) && !set3.contains(str2) && !str2.equals("dont") && !str2.equals("don"))) {
                                                        iMin = Math.min(i6 + i2, arrayListG.size() - i3);
                                                        if (i7 <= iMin) {
                                                            i = i7;
                                                            while (true) {
                                                                str3 = (String) arrayListG.get(i);
                                                                if (set.contains(str3) || set3.contains(str3)) {
                                                                    str4 = (String) AbstractC6552oM.L(i + 1, arrayListG);
                                                                    if (str4 == null && (AbstractC8011tn2.u(str4, "kar", z3) || AbstractC8011tn2.u(str4, "kr", z3) || AbstractC8011tn2.u(str4, "कर", z3))) {
                                                                        z = true;
                                                                    } else {
                                                                        z = z3;
                                                                    }
                                                                    if ((AbstractC2894ag3.b(str3, "na") && !AbstractC2894ag3.b(str3, "ना")) || z) {
                                                                        if (str4 != null) {
                                                                            list = AbstractC5269ja0.u;
                                                                            if ((list instanceof Collection) || !list.isEmpty()) {
                                                                                it = list.iterator();
                                                                                while (true) {
                                                                                    if (!it.hasNext()) {
                                                                                        continue;
                                                                                    } else if (AbstractC8011tn2.u(str4, (String) it.next(), false)) {
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            continue;
                                                                        }
                                                                    }
                                                                }
                                                                if (i != iMin) {
                                                                    i++;
                                                                    z3 = false;
                                                                }
                                                            }
                                                        }
                                                        AbstractC3806e6.c("FACE whose_face asked OFF -> off path, no scan");
                                                        MayaForegroundService mayaForegroundService6 = this.b;
                                                        GD0 gd2 = MayaForegroundService.T5;
                                                        mayaForegroundService6.getClass();
                                                        strI2 = MayaForegroundService.I2("serviceFaceOff", new C5911ly1[0]);
                                                        if (strI2 == null) {
                                                            strI2 = "User face feature band karna chahta hai: camera mat kholo. Face Lock Settings → Advanced → Faces me band hota hai; saved chehra forget_face se.";
                                                        }
                                                        return new C0111Bb0(strI2, "needs_input", false);
                                                    }
                                                }
                                            }
                                        } else {
                                            if (!AbstractC5269ja0.z.contains(str13)) {
                                                str2 = (String) AbstractC6552oM.L(i6 - 1, arrayListG);
                                                Set set4 = AbstractC5269ja0.L;
                                                set = AbstractC5269ja0.m;
                                                if (str2 != null) {
                                                    iMin = Math.min(i6 + i2, arrayListG.size() - i3);
                                                    if (i7 <= iMin) {
                                                        i = i7;
                                                        while (true) {
                                                            str3 = (String) arrayListG.get(i);
                                                            if (set.contains(str3)) {
                                                                str4 = (String) AbstractC6552oM.L(i + 1, arrayListG);
                                                                if (str4 == null) {
                                                                    z = z3;
                                                                } else {
                                                                    z = z3;
                                                                }
                                                                if (AbstractC2894ag3.b(str3, "na")) {
                                                                    if (str4 != null) {
                                                                        list = AbstractC5269ja0.u;
                                                                        if (list instanceof Collection) {
                                                                            it = list.iterator();
                                                                            while (true) {
                                                                                if (!it.hasNext()) {
                                                                                    continue;
                                                                                } else if (AbstractC8011tn2.u(str4, (String) it.next(), false)) {
                                                                                }
                                                                            }
                                                                        } else {
                                                                            it = list.iterator();
                                                                            while (true) {
                                                                                if (!it.hasNext()) {
                                                                                    continue;
                                                                                } else if (AbstractC8011tn2.u(str4, (String) it.next(), false)) {
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        continue;
                                                                    }
                                                                } else if (str4 != null) {
                                                                    list = AbstractC5269ja0.u;
                                                                    if (list instanceof Collection) {
                                                                        it = list.iterator();
                                                                        while (true) {
                                                                            if (!it.hasNext()) {
                                                                                continue;
                                                                            } else if (AbstractC8011tn2.u(str4, (String) it.next(), false)) {
                                                                            }
                                                                        }
                                                                    } else {
                                                                        it = list.iterator();
                                                                        while (true) {
                                                                            if (!it.hasNext()) {
                                                                                continue;
                                                                            } else if (AbstractC8011tn2.u(str4, (String) it.next(), false)) {
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    continue;
                                                                }
                                                                if (i != iMin) {
                                                                    i++;
                                                                    z3 = false;
                                                                }
                                                            } else {
                                                                str4 = (String) AbstractC6552oM.L(i + 1, arrayListG);
                                                                if (str4 == null) {
                                                                    z = z3;
                                                                } else {
                                                                    z = z3;
                                                                }
                                                                if (AbstractC2894ag3.b(str3, "na")) {
                                                                    if (str4 != null) {
                                                                        list = AbstractC5269ja0.u;
                                                                        if (list instanceof Collection) {
                                                                            it = list.iterator();
                                                                            while (true) {
                                                                                if (!it.hasNext()) {
                                                                                    continue;
                                                                                } else if (AbstractC8011tn2.u(str4, (String) it.next(), false)) {
                                                                                }
                                                                            }
                                                                        } else {
                                                                            it = list.iterator();
                                                                            while (true) {
                                                                                if (!it.hasNext()) {
                                                                                    continue;
                                                                                } else if (AbstractC8011tn2.u(str4, (String) it.next(), false)) {
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        continue;
                                                                    }
                                                                } else if (str4 != null) {
                                                                    list = AbstractC5269ja0.u;
                                                                    if (list instanceof Collection) {
                                                                        it = list.iterator();
                                                                        while (true) {
                                                                            if (!it.hasNext()) {
                                                                                continue;
                                                                            } else if (AbstractC8011tn2.u(str4, (String) it.next(), false)) {
                                                                            }
                                                                        }
                                                                    } else {
                                                                        it = list.iterator();
                                                                        while (true) {
                                                                            if (!it.hasNext()) {
                                                                                continue;
                                                                            } else if (AbstractC8011tn2.u(str4, (String) it.next(), false)) {
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    continue;
                                                                }
                                                                if (i != iMin) {
                                                                    i++;
                                                                    z3 = false;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    AbstractC3806e6.c("FACE whose_face asked OFF -> off path, no scan");
                                                    MayaForegroundService mayaForegroundService7 = this.b;
                                                    GD0 gd3 = MayaForegroundService.T5;
                                                    mayaForegroundService7.getClass();
                                                    strI2 = MayaForegroundService.I2("serviceFaceOff", new C5911ly1[0]);
                                                    if (strI2 == null) {
                                                        strI2 = "User face feature band karna chahta hai: camera mat kholo. Face Lock Settings → Advanced → Faces me band hota hai; saved chehra forget_face se.";
                                                    }
                                                    return new C0111Bb0(strI2, "needs_input", false);
                                                }
                                                iMin = Math.min(i6 + i2, arrayListG.size() - i3);
                                                if (i7 <= iMin) {
                                                    i = i7;
                                                    while (true) {
                                                        str3 = (String) arrayListG.get(i);
                                                        if (set.contains(str3)) {
                                                            str4 = (String) AbstractC6552oM.L(i + 1, arrayListG);
                                                            if (str4 == null) {
                                                                z = z3;
                                                            } else {
                                                                z = z3;
                                                            }
                                                            if (AbstractC2894ag3.b(str3, "na")) {
                                                                if (str4 != null) {
                                                                    list = AbstractC5269ja0.u;
                                                                    if (list instanceof Collection) {
                                                                        it = list.iterator();
                                                                        while (true) {
                                                                            if (!it.hasNext()) {
                                                                                continue;
                                                                            } else if (AbstractC8011tn2.u(str4, (String) it.next(), false)) {
                                                                            }
                                                                        }
                                                                    } else {
                                                                        it = list.iterator();
                                                                        while (true) {
                                                                            if (!it.hasNext()) {
                                                                                continue;
                                                                            } else if (AbstractC8011tn2.u(str4, (String) it.next(), false)) {
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    continue;
                                                                }
                                                            } else if (str4 != null) {
                                                                list = AbstractC5269ja0.u;
                                                                if (list instanceof Collection) {
                                                                    it = list.iterator();
                                                                    while (true) {
                                                                        if (!it.hasNext()) {
                                                                            continue;
                                                                        } else if (AbstractC8011tn2.u(str4, (String) it.next(), false)) {
                                                                        }
                                                                    }
                                                                } else {
                                                                    it = list.iterator();
                                                                    while (true) {
                                                                        if (!it.hasNext()) {
                                                                            continue;
                                                                        } else if (AbstractC8011tn2.u(str4, (String) it.next(), false)) {
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                continue;
                                                            }
                                                            if (i != iMin) {
                                                                i++;
                                                                z3 = false;
                                                            }
                                                        } else {
                                                            str4 = (String) AbstractC6552oM.L(i + 1, arrayListG);
                                                            if (str4 == null) {
                                                                z = z3;
                                                            } else {
                                                                z = z3;
                                                            }
                                                            if (AbstractC2894ag3.b(str3, "na")) {
                                                                if (str4 != null) {
                                                                    list = AbstractC5269ja0.u;
                                                                    if (list instanceof Collection) {
                                                                        it = list.iterator();
                                                                        while (true) {
                                                                            if (!it.hasNext()) {
                                                                                continue;
                                                                            } else if (AbstractC8011tn2.u(str4, (String) it.next(), false)) {
                                                                            }
                                                                        }
                                                                    } else {
                                                                        it = list.iterator();
                                                                        while (true) {
                                                                            if (!it.hasNext()) {
                                                                                continue;
                                                                            } else if (AbstractC8011tn2.u(str4, (String) it.next(), false)) {
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    continue;
                                                                }
                                                            } else if (str4 != null) {
                                                                list = AbstractC5269ja0.u;
                                                                if (list instanceof Collection) {
                                                                    it = list.iterator();
                                                                    while (true) {
                                                                        if (!it.hasNext()) {
                                                                            continue;
                                                                        } else if (AbstractC8011tn2.u(str4, (String) it.next(), false)) {
                                                                        }
                                                                    }
                                                                } else {
                                                                    it = list.iterator();
                                                                    while (true) {
                                                                        if (!it.hasNext()) {
                                                                            continue;
                                                                        } else if (AbstractC8011tn2.u(str4, (String) it.next(), false)) {
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                continue;
                                                            }
                                                            if (i != iMin) {
                                                                i++;
                                                                z3 = false;
                                                            }
                                                        }
                                                    }
                                                }
                                                AbstractC3806e6.c("FACE whose_face asked OFF -> off path, no scan");
                                                MayaForegroundService mayaForegroundService8 = this.b;
                                                GD0 gd4 = MayaForegroundService.T5;
                                                mayaForegroundService8.getClass();
                                                strI2 = MayaForegroundService.I2("serviceFaceOff", new C5911ly1[0]);
                                                if (strI2 == null) {
                                                    strI2 = "User face feature band karna chahta hai: camera mat kholo. Face Lock Settings → Advanced → Faces me band hota hai; saved chehra forget_face se.";
                                                }
                                                return new C0111Bb0(strI2, "needs_input", false);
                                            }
                                            continue;
                                        }
                                    }
                                } else {
                                    List list4 = AbstractC5269ja0.p;
                                    if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                                        Iterator it6 = list4.iterator();
                                        while (true) {
                                            if (!it6.hasNext()) {
                                                continue;
                                            } else if (AbstractC8011tn2.u(str12, (String) it6.next(), z3)) {
                                                String str14 = (String) AbstractC6552oM.L(i7, arrayListG);
                                                if (AbstractC5269ja0.r.contains(str12)) {
                                                }
                                            }
                                        }
                                    }
                                }
                                i6 = i7;
                                i2 = 2;
                                i3 = 1;
                                z3 = false;
                            }
                        }
                    }
                }
            }
        }
        if ((!AbstractC8011tn2.o(strD2)) && AbstractC5269ja0.b(strD2) == 2) {
            AbstractC3806e6.c("FACE redirect whose_face -> scanner");
            C5930m21 c5930m21 = this.b.N4;
            String strD3 = AbstractC5269ja0.d(strD2, str);
            e31.R = this;
            e31.Y = 1;
            objD = c5930m21.d(e31, strD3, false);
            if (objD == xu) {
                return xu;
            }
            i32 = this;
            C8592vz c8592vz2 = (C8592vz) objD;
            return g(i32, c8592vz2.a, c8592vz2.b);
        }
        strD = AbstractC5269ja0.d(strD2, str);
        mayaForegroundService = this.b;
        C0772Hk1 c0772Hk1 = mayaForegroundService.V4;
        e31.R = this;
        e31.S = strD;
        e31.T = c0772Hk1;
        e31.U = mayaForegroundService;
        e31.Y = 2;
        if (c0772Hk1.d(e31, null) == xu) {
            return xu;
        }
        i31 = this;
        interfaceC0460Ek1 = c0772Hk1;
        interfaceC0460Ek2 = interfaceC0460Ek1;
        j = C4133fJ2.b.get();
        jCurrentTimeMillis = System.currentTimeMillis();
        c6614ob0 = mayaForegroundService.U4;
        c6346nb0 = c6614ob0.b;
        if (c6346nb0 == null) {
            j2 = j;
        } else {
            long j8 = c6614ob0.a;
            j2 = j;
            j3 = jCurrentTimeMillis - c6346nb0.a;
            c6346nb1 = 0 > j3 ? null : null;
        }
        if (c6346nb1 != null) {
            File file3 = AbstractC3806e6.a;
            AbstractC3806e6.c("FACE whose repeat " + (jCurrentTimeMillis - c6346nb1.a) + "ms — kept quiet");
            String str15 = "Ye scan abhi " + ((jCurrentTimeMillis - c6346nb1.a) / ((long) 1000)) + " second pehle ho chuka aur user ko jawab mil chuka hai. DOBARA mat bolo — chup raho jab tak user kuch naya na pooche.";
            i31.getClass();
            C0111Bb0 c0111Bb3 = new C0111Bb0(str15, "nothing_to_do", true);
            ((C0772Hk1) interfaceC0460Ek2).f(null);
            return c0111Bb3;
        }
        mayaForegroundService.W4 = true;
        e31.R = strD;
        e31.S = interfaceC0460Ek2;
        e31.T = mayaForegroundService;
        e31.U = null;
        j4 = j2;
        e31.V = j4;
        e31.Y = 3;
        objO = i31.o(strD, e31);
        if (objO == xu) {
            return xu;
        }
        str5 = strD;
        mayaForegroundService2 = mayaForegroundService;
        j5 = j4;
        objD = objO;
        interfaceC0460Ek3 = interfaceC0460Ek2;
        c0111Bb0 = (C0111Bb0) objD;
        if (c0111Bb0.a) {
            C6614ob0 c6614ob2 = mayaForegroundService2.U4;
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            String str16 = c0111Bb0.b;
            c6614ob2.getClass();
            c6614ob2.b = new C6346nb0(jCurrentTimeMillis3, j5, str5, str16);
        }
        mayaForegroundService2.W4 = false;
        ((C0772Hk1) interfaceC0460Ek3).f(null);
        return c0111Bb0;
        mayaForegroundService2.W4 = z2;
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0151  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:83:0x01be  */
    /* JADX WARN: Code duplicated, block: B:96:0x01f1 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:95:0x01ef -> B:13:0x0044). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object o(java.lang.String r21, defpackage.InterfaceC4174fU r22) {
        /*
            Method dump skipped, instruction units count: 770
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.I31.o(java.lang.String, fU):java.lang.Object");
    }
}
