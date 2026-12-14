package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: m21, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5930m21 {
    public final /* synthetic */ MayaForegroundService a;

    public /* synthetic */ C5930m21(MayaForegroundService mayaForegroundService) {
        this.a = mayaForegroundService;
    }

    public static void j(String str) {
        C2544Yl2 c2544Yl2 = MayaForegroundService.V6;
        List list = (List) c2544Yl2.getValue();
        int iLastIndexOf = list.lastIndexOf(str);
        if (iLastIndexOf >= 0) {
            ArrayList arrayList = new ArrayList(list);
            arrayList.remove(iLastIndexOf);
            c2544Yl2.getClass();
            c2544Yl2.j(null, arrayList);
        }
    }

    public static boolean q() {
        GD0 gd0 = MayaForegroundService.T5;
        if (MayaForegroundService.G6) {
            C7324rE0 c7324rE0 = MainActivity.n0;
            if (MainActivity.o0) {
                return true;
            }
        }
        return false;
    }

    public C5911ly1 a() {
        int size;
        List listQ0;
        MayaForegroundService mayaForegroundService = this.a;
        synchronized (mayaForegroundService.w1) {
            if (!mayaForegroundService.x1) {
                MayaForegroundService.F2("cancel with no active recording");
                return new C5911ly1(Boolean.TRUE, "Koi training chal hi nahi rahi thi — kuch hataya nahi. Sab theek hai.");
            }
            synchronized (mayaForegroundService.B1) {
                size = mayaForegroundService.B1.size();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (size > 0 && jCurrentTimeMillis > mayaForegroundService.D1) {
                mayaForegroundService.D1 = jCurrentTimeMillis + 60000;
                MayaForegroundService.F2("cancel armed for '" + mayaForegroundService.y1 + "' (" + size + " steps) — waiting for confirm");
                return new C5911ly1(Boolean.FALSE, "Ruko — '" + mayaForegroundService.y1 + "' ke " + size + " step record ho chuke hain, cancel karne pe sab chale jayenge. User se PAKKA poochho; wo dobara saaf-saaf 'haan cancel karo' bole tabhi ye tool phir call karna. Save karna ho to `save_macro`.");
            }
            String str = mayaForegroundService.y1;
            String str2 = mayaForegroundService.z1;
            String str3 = (String) AbstractC6552oM.K(mayaForegroundService.A1);
            List list = mayaForegroundService.A1;
            synchronized (mayaForegroundService.B1) {
                listQ0 = AbstractC6552oM.q0(mayaForegroundService.B1);
            }
            mayaForegroundService.E1 = new C3105bU0(str, str2, str3, listQ0, jCurrentTimeMillis, list);
            mayaForegroundService.x1 = false;
            mayaForegroundService.D1 = 0L;
            synchronized (mayaForegroundService.B1) {
                mayaForegroundService.B1.clear();
            }
            C3907eU0 c3907eU0 = mayaForegroundService.u1;
            if (c3907eU0 == null) {
                c3907eU0 = null;
            }
            c3907eU0.c();
            MayaForegroundService.O1();
            MayaForegroundService.F2("CANCELLED '" + mayaForegroundService.y1 + "' (" + size + " steps dropped, backup kept)");
            return new C5911ly1(Boolean.TRUE, "Theek hai, ye nahi seekha — hata diya. (Galti se hua ho to usi naam se phir 'ye task seekho' bolo, " + size + " step wapas mil jayenge.)");
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0091  */
    /* JADX WARN: Code duplicated, block: B:43:0x0096  */
    /* JADX WARN: Code duplicated, block: B:45:0x0099  */
    /* JADX WARN: Code duplicated, block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(InterfaceC4174fU interfaceC4174fU) {
        F81 f81;
        Object nu1;
        C1761Qy c1761Qy;
        C5930m21 c5930m21;
        if (interfaceC4174fU instanceof F81) {
            f81 = (F81) interfaceC4174fU;
            int i = f81.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                f81.U = i - Integer.MIN_VALUE;
            } else {
                f81 = new F81(this, interfaceC4174fU);
            }
        } else {
            f81 = new F81(this, interfaceC4174fU);
        }
        Object objH = f81.S;
        XU xu = XU.O;
        int i2 = f81.U;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    c5930m21 = f81.R;
                    Gg3.i(objH);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(objH);
                }
                nu1 = (C1761Qy) objH;
                if (nu1 instanceof NU1) {
                    nu1 = null;
                }
                c1761Qy = (C1761Qy) nu1;
                if (c1761Qy != null) {
                    return null;
                }
                if (!c1761Qy.a) {
                    c1761Qy = null;
                }
                if (c1761Qy != null) {
                    return c1761Qy.c;
                }
                return null;
            }
            Gg3.i(objH);
            GD0 gd0 = MayaForegroundService.T5;
            MayaForegroundService mayaForegroundService = this.a;
            if (!mayaForegroundService.u2()) {
                return null;
            }
            f81.R = this;
            f81.U = 1;
            if (mayaForegroundService.c2(f81) == xu) {
                return xu;
            }
            c5930m21 = this;
            MayaForegroundService mayaForegroundService2 = c5930m21.a;
            C5109iz c5109iz = mayaForegroundService2.T;
            if (c5109iz == null) {
                c5109iz = new C5109iz(mayaForegroundService2.getApplicationContext());
                c5930m21.a.T = c5109iz;
            }
            f81.R = null;
            f81.U = 2;
            AX ax = AbstractC5651l00.a;
            objH = AbstractC5030if3.h(AbstractC8996xU0.a, new C4843hz(c5109iz, "front", null), f81);
            if (objH == xu) {
                return xu;
            }
            nu1 = (C1761Qy) objH;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        c1761Qy = (C1761Qy) nu1;
        if (c1761Qy != null) {
            return null;
        }
        if (!c1761Qy.a) {
            c1761Qy = null;
        }
        if (c1761Qy != null) {
            return c1761Qy.c;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object c(InterfaceC4174fU interfaceC4174fU) {
        C3521d21 c3521d21;
        long jElapsedRealtime;
        C5930m21 c5930m21;
        if (interfaceC4174fU instanceof C3521d21) {
            c3521d21 = (C3521d21) interfaceC4174fU;
            int i = c3521d21.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3521d21.V = i - Integer.MIN_VALUE;
            } else {
                c3521d21 = new C3521d21(this, interfaceC4174fU);
            }
        } else {
            c3521d21 = new C3521d21(this, interfaceC4174fU);
        }
        Object obj = c3521d21.T;
        XU xu = XU.O;
        int i2 = c3521d21.V;
        if (i2 == 0) {
            Gg3.i(obj);
            GD0 gd0 = MayaForegroundService.T5;
            if (!MayaForegroundService.G6 && !((Boolean) MayaForegroundService.B6.getValue()).booleanValue()) {
                return new C8592vz("Scanner pehle se band hai.", null, true);
            }
            C2544Yl2 c2544Yl2 = MayaForegroundService.B6;
            Boolean bool = Boolean.FALSE;
            c2544Yl2.getClass();
            c2544Yl2.j(null, bool);
            C2544Yl2 c2544Yl3 = MayaForegroundService.E6;
            c2544Yl3.j(null, new Integer(((Number) c2544Yl3.getValue()).intValue() + 1));
            jElapsedRealtime = SystemClock.elapsedRealtime() + 3500;
            c5930m21 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jElapsedRealtime = c3521d21.S;
            c5930m21 = c3521d21.R;
            Gg3.i(obj);
        }
        do {
            GD0 gd1 = MayaForegroundService.T5;
            if (!MayaForegroundService.G6 || SystemClock.elapsedRealtime() >= jElapsedRealtime) {
                C5109iz c5109iz = c5930m21.a.T;
                boolean z = false;
                if (c5109iz != null && c5109iz.l != null) {
                    z = true;
                }
                if (MayaForegroundService.G6) {
                    C6334nY1 c6334nY1 = c5930m21.a.j5;
                    synchronized (c6334nY1) {
                        c6334nY1.a = Long.MIN_VALUE;
                        c6334nY1.e = null;
                        c6334nY1.i = null;
                    }
                    c5930m21.a.q3();
                }
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("SCAN close pageGone=" + (!MayaForegroundService.G6) + " rec=" + z);
                return new C8592vz(z ? "Scanner band kar diya — par video recording abhi chal rahi hai, wo 'recording stop karo' bolne pe rukegi. Ab frames nahi aa rahe." : "Scanner aur camera band kar diya. Ab tumhe koi frame nahi dikh raha — dekhne ke liye dobara kholna padega.", null, true);
            }
            c3521d21.R = c5930m21;
            c3521d21.S = jElapsedRealtime;
            c3521d21.V = 1;
        } while (R03.b(100L, c3521d21) != xu);
        return xu;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x01ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:? A[LOOP:1: B:52:0x00ef->B:128:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x0154 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x016c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:? A[LOOP:2: B:70:0x015a->B:131:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:60:0x011c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x0156  */
    /* JADX WARN: Code duplicated, block: B:72:0x0160  */
    /* JADX WARN: Code duplicated, block: B:78:0x017a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object d(InterfaceC4174fU interfaceC4174fU, String str, boolean z) {
        C3788e21 c3788e21;
        String strD;
        C5930m21 c5930m21;
        String str2;
        String str3;
        String strE;
        List list;
        Iterator it;
        boolean z2;
        boolean z3;
        long jElapsedRealtime;
        C5930m21 c5930m22;
        boolean z4;
        ArrayList arrayListG;
        Iterator it2;
        if (interfaceC4174fU instanceof C3788e21) {
            c3788e21 = (C3788e21) interfaceC4174fU;
            int i = c3788e21.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3788e21.Y = i - Integer.MIN_VALUE;
            } else {
                c3788e21 = new C3788e21(this, interfaceC4174fU);
            }
        } else {
            c3788e21 = new C3788e21(this, interfaceC4174fU);
        }
        Object objN = c3788e21.W;
        XU xu = XU.O;
        int i2 = c3788e21.Y;
        if (i2 == 0) {
            Gg3.i(objN);
            MayaForegroundService mayaForegroundService = this.a;
            GD0 gd0 = MayaForegroundService.T5;
            if (!mayaForegroundService.u2()) {
                return new C8592vz("Camera ki permission band hai, isliye camera NAHI khula (Maya app ki Settings → Advanced → Permissions → 'Camera' → Allow karo), phir dobara bolein.", "needs_permission", false);
            }
            strD = UH0.d(UH0.a, 0L, 3);
            if (strD == null) {
                strD = "";
            }
            int iB = AbstractC8011tn2.o(strD) ? 3 : AbstractC5269ja0.b(strD);
            if (this.a.W4) {
                AbstractC3806e6.c("FACE look_through_camera during face scan — not opened");
                return new C8592vz("Face scan abhi chal raha hai — camera DOBARA mat kholo, kuch mat bolo. Uska jawab aate hi wahi batana.", null, true);
            }
            if (z) {
                AbstractC3806e6.c("FACE redirect look_through_camera(purpose=face) -> face scan");
                I31 i31 = this.a.i5;
                c3788e21.Y = 1;
                objN = i31.n(str, c3788e21);
                if (objN == xu) {
                    return xu;
                }
                C0111Bb0 c0111Bb0 = (C0111Bb0) objN;
                return new C8592vz(c0111Bb0.b, c0111Bb0.c, c0111Bb0.a);
            }
            if (iB == 1) {
                ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                C4056f21 c4056f21 = new C4056f21(this.a, null);
                c3788e21.R = this;
                c3788e21.S = str;
                c3788e21.T = strD;
                c3788e21.Y = 2;
                Object objH = AbstractC5030if3.h(executorC8203uX, c4056f21, c3788e21);
                if (objH == xu) {
                    return xu;
                }
                c5930m21 = this;
                str2 = strD;
                objN = objH;
                str3 = str;
                if (!((Boolean) objN).booleanValue()) {
                    arrayListG = AbstractC5269ja0.g(str2);
                    if (!arrayListG.isEmpty()) {
                        it2 = arrayListG.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (AbstractC5269ja0.c((String) it2.next())) {
                                }
                            }
                        }
                    }
                    strD = str2;
                    str = str3;
                }
                AbstractC3806e6.c("FACE redirect look_through_camera -> face scan");
                I31 i32 = c5930m21.a.i5;
                c3788e21.R = null;
                c3788e21.S = null;
                c3788e21.T = null;
                c3788e21.Y = 3;
                objN = i32.n(str3, c3788e21);
                if (objN == xu) {
                    return xu;
                }
                C0111Bb0 c0111Bb1 = (C0111Bb0) objN;
                return new C8592vz(c0111Bb1.b, c0111Bb1.c, c0111Bb1.a);
            }
            c5930m21 = this;
            MayaForegroundService mayaForegroundService2 = c5930m21.a;
            List list2 = AbstractC6066mY1.a;
            strE = AbstractC6079mb1.e(" ", AbstractC2951au1.g("\\s+", AbstractC2951au1.g("[^a-z0-9\\s]", strD.toLowerCase(Locale.ROOT), " "), " "), " ");
            list = AbstractC6066mY1.a;
            if (!(list instanceof Collection)) {
                it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z2 = false;
                        break;
                    }
                    if (AbstractC5868ln2.x(strE, (String) it.next(), false)) {
                        z2 = true;
                        break;
                    }
                }
            } else {
                it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z2 = false;
                        break;
                    }
                    if (AbstractC5868ln2.x(strE, (String) it.next(), false)) {
                        z2 = true;
                        break;
                    }
                }
            }
            mayaForegroundService2.X4 = z2;
            GD0 gd1 = MayaForegroundService.T5;
            MayaForegroundService.D6 = AbstractC8011tn2.u(str, "front", false) ? "front" : "back";
            if (!q()) {
            }
            C2544Yl2 c2544Yl2 = MayaForegroundService.B6;
            Boolean bool = Boolean.TRUE;
            c2544Yl2.getClass();
            c2544Yl2.j(null, bool);
            C7324rE0 c7324rE0 = MainActivity.n0;
            z3 = MainActivity.o0;
            if (!z3) {
                MayaForegroundService mayaForegroundService3 = c5930m21.a;
                Intent intent = new Intent(c5930m21.a, (Class<?>) MainActivity.class);
                intent.addFlags(805306368);
                intent.putExtra("open_route", "scanner");
                mayaForegroundService3.startActivity(intent);
            }
            jElapsedRealtime = SystemClock.elapsedRealtime() + 3500;
            c5930m22 = c5930m21;
            z4 = z3;
        } else {
            if (i2 == 1) {
                Gg3.i(objN);
                C0111Bb0 c0111Bb2 = (C0111Bb0) objN;
                return new C8592vz(c0111Bb2.b, c0111Bb2.c, c0111Bb2.a);
            }
            if (i2 == 2) {
                str2 = c3788e21.T;
                str3 = c3788e21.S;
                c5930m21 = c3788e21.R;
                Gg3.i(objN);
                if (!((Boolean) objN).booleanValue()) {
                    arrayListG = AbstractC5269ja0.g(str2);
                    if (!arrayListG.isEmpty()) {
                        it2 = arrayListG.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (AbstractC5269ja0.c((String) it2.next())) {
                                }
                            }
                        }
                    }
                    strD = str2;
                    str = str3;
                    MayaForegroundService mayaForegroundService4 = c5930m21.a;
                    List list3 = AbstractC6066mY1.a;
                    strE = AbstractC6079mb1.e(" ", AbstractC2951au1.g("\\s+", AbstractC2951au1.g("[^a-z0-9\\s]", strD.toLowerCase(Locale.ROOT), " "), " "), " ");
                    list = AbstractC6066mY1.a;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z2 = false;
                                break;
                            }
                            if (AbstractC5868ln2.x(strE, (String) it.next(), false)) {
                                z2 = true;
                                break;
                            }
                        }
                    } else {
                        z2 = false;
                        break;
                    }
                    mayaForegroundService4.X4 = z2;
                    GD0 gd2 = MayaForegroundService.T5;
                    MayaForegroundService.D6 = AbstractC8011tn2.u(str, "front", false) ? "front" : "back";
                    if (!q() && c5930m21.a.j5.a()) {
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - c5930m21.a.Y4;
                        if (jElapsedRealtime2 < 15000) {
                            C4133fJ2 c4133fJ2 = C4133fJ2.a;
                            if (!C4133fJ2.b(c5930m21.a.Z4)) {
                                File file = AbstractC3806e6.a;
                                AbstractC3806e6.c("SCAN repeat " + jElapsedRealtime2 + "ms — kept quiet");
                                return new C8592vz("Scanner abhi-abhi isi sawaal pe khula hai aur jawab ho raha hai — is call pe DOBARA kuch mat bolo.", null, true);
                            }
                        }
                        c5930m21.a.getClass();
                        return new C8592vz("Scanner pehle se khula hai aur live frames aa rahe hain — abhi jo dikh raha hai usi se user ke sawaal ka jawab do. ".concat(MayaForegroundService.p3()), null, true);
                    }
                    C2544Yl2 c2544Yl3 = MayaForegroundService.B6;
                    Boolean bool2 = Boolean.TRUE;
                    c2544Yl3.getClass();
                    c2544Yl3.j(null, bool2);
                    C7324rE0 c7324rE1 = MainActivity.n0;
                    z3 = MainActivity.o0;
                    if (!z3) {
                        try {
                            MayaForegroundService mayaForegroundService5 = c5930m21.a;
                            Intent intent2 = new Intent(c5930m21.a, (Class<?>) MainActivity.class);
                            intent2.addFlags(805306368);
                            intent2.putExtra("open_route", "scanner");
                            mayaForegroundService5.startActivity(intent2);
                        } catch (Exception unused) {
                        }
                    }
                    jElapsedRealtime = SystemClock.elapsedRealtime() + 3500;
                    c5930m22 = c5930m21;
                    z4 = z3;
                }
                AbstractC3806e6.c("FACE redirect look_through_camera -> face scan");
                I31 i33 = c5930m21.a.i5;
                c3788e21.R = null;
                c3788e21.S = null;
                c3788e21.T = null;
                c3788e21.Y = 3;
                objN = i33.n(str3, c3788e21);
                if (objN == xu) {
                    return xu;
                }
                C0111Bb0 c0111Bb3 = (C0111Bb0) objN;
                return new C8592vz(c0111Bb3.b, c0111Bb3.c, c0111Bb3.a);
            }
            if (i2 == 3) {
                Gg3.i(objN);
                C0111Bb0 c0111Bb4 = (C0111Bb0) objN;
                return new C8592vz(c0111Bb4.b, c0111Bb4.c, c0111Bb4.a);
            }
            if (i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jElapsedRealtime = c3788e21.V;
            z4 = c3788e21.U;
            c5930m22 = c3788e21.R;
            Gg3.i(objN);
        }
        do {
            c5930m22.getClass();
            if (q() || SystemClock.elapsedRealtime() >= jElapsedRealtime) {
                File file2 = AbstractC3806e6.a;
                boolean zQ = q();
                boolean z5 = c5930m22.a.X4;
                StringBuilder sbD = AbstractC2868ab2.d("SCAN open onScreen=", " wasForeground=", " chatty=", zQ, z4);
                sbD.append(z5);
                AbstractC3806e6.c(sbD.toString());
                if (q()) {
                    c5930m22.a.Y4 = SystemClock.elapsedRealtime();
                    c5930m22.a.Z4 = C4133fJ2.b.get();
                }
                if (q()) {
                    c5930m22.a.getClass();
                    return new C8592vz("Camera scanner screen pe khul gaya, par frames ABHI aane shuru ho rahe hain — abhi kuch describe mat karo. Bas ek chhoti line bolo (\"haan, dekh rahi hoon...\"). 2-3 second me system tumhe khud bolega ki ab batao kya dikh raha hai, aur view badalne par bhi bolega — user ke dobara poochhne ka intezaar nahi karna. User kabhi bhi beech me tok sakta hai; \"scanner/camera band karo\" bole to isi tool ko action='close' ke saath call karo. ".concat(MayaForegroundService.p3()), null, true);
                }
                C7324rE0 c7324rE2 = MainActivity.n0;
                boolean z6 = !MainActivity.o0;
                return new C8592vz(z6 ? "Scanner abhi khula NAHI hai — Maya app screen pe nahi hai aur phone ne mujhe khud saamne aane nahi diya. User ko bolo Maya app khole, scanner apne aap khul jayega. ('Display over other apps' permission on ho to main khud khol sakti hoon.) Jab tak frames na aayein, kuch dikhne ka dawa mat karo." : "Scanner abhi khula NAHI hai — screen nahi badli. User ko bolo neeche 'Scan' tab dabaye. Jab tak frames na aayein, kuch dikhne ka dawa mat karo.", z6 ? "blocked_by_os" : "error", false);
            }
            c3788e21.R = c5930m22;
            c3788e21.S = null;
            c3788e21.T = null;
            c3788e21.U = z4;
            c3788e21.V = jElapsedRealtime;
            c3788e21.Y = 4;
        } while (R03.b(100L, c3788e21) != xu);
        return xu;
    }

    public void e(float f, boolean z) {
        EnumC5004ia1 enumC5004ia1 = (EnumC5004ia1) MayaForegroundService.h6.getValue();
        C3937eb1 c3937eb1 = this.a.P;
        boolean z2 = false;
        if (c3937eb1 != null && c3937eb1.g0.i0()) {
            z2 = true;
        }
        C2544Yl2 c2544Yl2 = MayaForegroundService.l6;
        Boolean boolValueOf = Boolean.valueOf(z2);
        c2544Yl2.getClass();
        c2544Yl2.j(null, boolValueOf);
        if (z && (enumC5004ia1 == EnumC5004ia1.R || z2)) {
            C2544Yl2 c2544Yl3 = MayaForegroundService.a7;
            Float fValueOf = Float.valueOf(f);
            c2544Yl3.getClass();
            c2544Yl3.j(null, fValueOf);
            return;
        }
        if (z || enumC5004ia1 != EnumC5004ia1.Q || z2) {
            return;
        }
        C2544Yl2 c2544Yl4 = MayaForegroundService.a7;
        Float fValueOf2 = Float.valueOf(f);
        c2544Yl4.getClass();
        c2544Yl4.j(null, fValueOf2);
    }

    public void f() {
        GD0 gd0 = MayaForegroundService.T5;
        this.a.p2();
    }

    public void g(C3307cE c3307cE) {
        String lowerCase;
        String strName;
        String strName2;
        boolean z = false;
        if (c3307cE.a) {
            MayaForegroundService mayaForegroundService = this.a;
            mayaForegroundService.o3 = null;
            synchronized (mayaForegroundService.i4) {
                C8604w11 c8604w11 = mayaForegroundService.j4;
                if (c8604w11 != null && c8604w11.d && !AbstractC8011tn2.u(c3307cE.b, "[", false)) {
                    c8604w11.c = c3307cE;
                    c8604w11.d = false;
                }
            }
            this.a.x2 = 0;
            OO0 oo0 = OO0.j;
            XO0 xo0 = this.a.j3;
            C4423gP0 c4423gP0 = AbstractC4691hP0.a;
            C4423gP0 c4423gP1 = AbstractC4691hP0.a;
            boolean z2 = this.a.M2 > 0;
            synchronized (oo0) {
                if (xo0 != null && z2) {
                    try {
                        XO0 xo1 = c4423gP1.e;
                        if (xo1 == null) {
                            xo1 = XO0.FAST;
                        }
                        if (xo0 == xo1 && !oo0.b()) {
                            oo0.d = 0;
                        }
                        if (xo0 == OO0.a(c4423gP1)) {
                            oo0.f = 0;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            C2817aP0 c2817aP0 = C2817aP0.f;
            synchronized (c2817aP0) {
                if (c2817aP0.d != 1) {
                    c2817aP0.d = 1;
                    File file = AbstractC3806e6.a;
                    XO0 xo2 = this.a.j3;
                    if (xo2 == null || (strName2 = xo2.name()) == null) {
                        strName2 = "-";
                    }
                    AbstractC3806e6.c("LIVE quota retry ok engine=".concat(strName2));
                }
            }
            MayaForegroundService.i0(this.a, true, c3307cE.b);
            C6334nY1 c6334nY1 = this.a.j5;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            synchronized (c6334nY1) {
                if (c6334nY1.a() && c6334nY1.b) {
                    c6334nY1.c = jElapsedRealtime;
                    int[] iArr = c6334nY1.e;
                    if (iArr != null) {
                        c6334nY1.i = iArr;
                    }
                }
            }
        } else {
            MayaForegroundService mayaForegroundService2 = this.a;
            mayaForegroundService2.p3 = null;
            mayaForegroundService2.M2++;
            MayaForegroundService mayaForegroundService3 = this.a;
            mayaForegroundService3.A0 = 0;
            MayaForegroundService.i0(mayaForegroundService3, false, c3307cE.b);
            MayaForegroundService mayaForegroundService4 = this.a;
            String str = c3307cE.b;
            mayaForegroundService4.getClass();
            String string = AbstractC5868ln2.s0(str).toString();
            if (string.length() != 0) {
                try {
                    mayaForegroundService4.B2(string);
                    C9169y70 c9169y70 = (C9169y70) mayaForegroundService4.a1.getValue();
                    EnumC7293r70 enumC7293r70 = EnumC7293r70.O;
                    String strP0 = AbstractC5868ln2.p0(200, string);
                    S2 s2 = S2.O;
                    Context applicationContext = mayaForegroundService4.getApplicationContext();
                    C3937eb1 c3937eb1 = mayaForegroundService4.P;
                    if (c3937eb1 != null && c3937eb1.g0.i0()) {
                        z = true;
                    }
                    C9169y70.h(c9169y70, enumC7293r70, strP0, s2, C0675Gm0.R(8, applicationContext, z, mayaForegroundService4.n2()), null, null, null, null, 240);
                } catch (Throwable unused) {
                }
            }
        }
        MayaForegroundService mayaForegroundService5 = this.a;
        GD0 gd0 = MayaForegroundService.T5;
        mayaForegroundService5.X2(c3307cE);
        MayaForegroundService mayaForegroundService6 = this.a;
        try {
            Context applicationContext2 = mayaForegroundService6.getApplicationContext();
            if (mayaForegroundService6.m3.length() > 0) {
                lowerCase = "agentic";
            } else {
                XO0 xo3 = mayaForegroundService6.j3;
                lowerCase = (xo3 == null || (strName = xo3.name()) == null) ? "-" : strName.toLowerCase(Locale.ROOT);
            }
            Ki3.H(applicationContext2, lowerCase, WM0.w.v(mayaForegroundService6.getApplicationContext()).s(), Zf3.a);
        } catch (Throwable unused2) {
        }
    }

    public void h(String str, boolean z) {
        C8604w11 c8604w11;
        int i;
        C3307cE c3307cE = new C3307cE(str, z, false);
        if (z) {
            MayaForegroundService mayaForegroundService = this.a;
            mayaForegroundService.o3 = c3307cE;
            C3937eb1 c3937eb1 = mayaForegroundService.P;
            if (c3937eb1 != null) {
                C4736ha1 c4736ha1S0 = c3937eb1.s0();
                synchronized (mayaForegroundService.i4) {
                    c8604w11 = mayaForegroundService.j4;
                    if (c8604w11 == null || c8604w11.a != c4736ha1S0.a) {
                        C8604w11 c8604w12 = new C8604w11(c4736ha1S0.a, new C8803wk2(c4736ha1S0.g, mayaForegroundService.k4.a));
                        c8604w12.c = c3307cE;
                        mayaForegroundService.j4 = c8604w12;
                    } else {
                        if (c8604w11.d) {
                            c8604w11.c = c3307cE;
                        }
                        c8604w11 = null;
                    }
                }
                if (c8604w11 != null && (i = c8604w11.f) >= 0) {
                    try {
                        C2276Vw2 c2276Vw2 = C2276Vw2.a;
                        C2276Vw2.l(i, 1.0d);
                    } catch (Throwable unused) {
                    }
                }
                AbstractC5030if3.f(mayaForegroundService.O, null, 0, new G61(mayaForegroundService, null), 3);
            }
        } else {
            this.a.p3 = c3307cE;
        }
        MayaForegroundService mayaForegroundService2 = this.a;
        GD0 gd0 = MayaForegroundService.T5;
        mayaForegroundService2.Y1();
    }

    public void i(boolean z) {
        this.a.Y0 = z;
        if (!z) {
            C2544Yl2 c2544Yl2 = MayaForegroundService.V6;
            Q50 q50 = Q50.O;
            c2544Yl2.getClass();
            c2544Yl2.j(null, q50);
        }
        if (z) {
            return;
        }
        MayaForegroundService mayaForegroundService = this.a;
        System.currentTimeMillis();
        mayaForegroundService.getClass();
    }

    /* JADX WARN: Code duplicated, block: B:76:0x01b0  */
    public void k(String str, JSONObject jSONObject, boolean z, String str2, long j, boolean z2, String str3) {
        C6758p70 c6758p70;
        EnumC2167Uv1 enumC2167Uv1;
        String str4 = str3;
        if (str.equals("make_call") && z) {
            MayaForegroundService mayaForegroundService = this.a;
            synchronized (mayaForegroundService.U3) {
                mayaForegroundService.T3 = C1441Nw.a(mayaForegroundService.T3, false, true, false, 5);
            }
        }
        C9140y11 c9140y11 = this.a.F3;
        if (c9140y11 != null && c9140y11.e > 0) {
            c9140y11.h.add(new C4732hZ1(str, str2, str4, z));
        }
        MayaForegroundService mayaForegroundService2 = this.a;
        synchronized (mayaForegroundService2.w1) {
            try {
                if (!mayaForegroundService2.x1 || !z || C4711hU0.c.contains(str) || C4705hS2.d.contains(str)) {
                    MayaForegroundService.F2("tool " + str + " ok=" + z + " rec=" + mayaForegroundService2.x1);
                } else {
                    mayaForegroundService2.B1.add(new C4175fU0(str, jSONObject));
                    MayaForegroundService.l0(mayaForegroundService2);
                    mayaForegroundService2.Y2();
                    MayaForegroundService.F2("step " + mayaForegroundService2.B1.size() + " captured: " + str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        MayaForegroundService mayaForegroundService3 = this.a;
        mayaForegroundService3.getClass();
        try {
            List list = AbstractC7561s70.a;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                linkedHashMap.put(next, jSONObject.optString(next));
            }
            String strA = AbstractC7561s70.a(str, linkedHashMap);
            Context applicationContext = mayaForegroundService3.getApplicationContext();
            C3937eb1 c3937eb1 = mayaForegroundService3.P;
            C7026q70 c7026q70R = C0675Gm0.R(8, applicationContext, c3937eb1 != null && c3937eb1.g0.i0(), mayaForegroundService3.n2());
            List list2 = AbstractC2271Vv1.a;
            C5911ly1 c5911ly1 = z ? null : new C5911ly1(EnumC2167Uv1.U, EnumC2606Zb0.R);
            C9169y70 c9169y70 = (C9169y70) mayaForegroundService3.a1.getValue();
            EnumC7293r70 enumC7293r70 = EnumC7293r70.P;
            S2 s2 = S2.P;
            Long lH = C9169y70.h(c9169y70, enumC7293r70, strA, s2, c7026q70R, Collections.singletonList(str), c5911ly1 != null ? (EnumC2167Uv1) c5911ly1.O : null, c5911ly1 != null ? (EnumC2606Zb0) c5911ly1.P : null, null, 128);
            if (lH != null) {
                long jLongValue = lH.longValue();
                List listSingletonList = Collections.singletonList(str);
                C6758p70 c6758p71 = new C6758p70(jLongValue, jLongValue, enumC7293r70, strA, s2, listSingletonList, c7026q70R, (EnumC2167Uv1) null, (EnumC2606Zb0) null, (List) null, 1920);
                C6758p70 c6758p72 = mayaForegroundService3.i1;
                if (c6758p72 != null) {
                    c6758p70 = c6758p71;
                    boolean zA2 = MayaForegroundService.A2(c6758p72, c6758p70);
                    long j2 = jLongValue - c6758p72.b;
                    if (j2 < 0 || j2 > 60000) {
                        enumC2167Uv1 = null;
                    } else {
                        List list3 = c6758p72.f;
                        boolean z3 = (list3.isEmpty() ^ true) && list3.equals(listSingletonList);
                        if (z3 && zA2) {
                            enumC2167Uv1 = EnumC2167Uv1.S;
                        } else if (!z3 || AbstractC2894ag3.b(c6758p72.d, strA)) {
                            enumC2167Uv1 = null;
                        } else {
                            enumC2167Uv1 = EnumC2167Uv1.Q;
                        }
                    }
                    if (enumC2167Uv1 != null) {
                        mayaForegroundService3.Q1(enumC2167Uv1, c6758p72);
                    }
                } else {
                    c6758p70 = c6758p71;
                }
                mayaForegroundService3.i1 = c6758p70;
                FU0 fu0 = new FU0();
                fu0.put("tool", str);
                fu0.put("summary", strA);
                if (str2 != null) {
                    String str5 = AbstractC8011tn2.o(str2) ^ true ? str2 : null;
                    if (str5 != null) {
                    }
                }
                fu0.put("via_gateway", String.valueOf(z2));
                if (!z && str4 != null) {
                    if (!(!AbstractC8011tn2.o(str3))) {
                        str4 = null;
                    }
                    if (str4 != null) {
                    }
                }
                C5911ly1 c5911ly2 = c5911ly1;
                mayaForegroundService3.P2("tool", str, fu0.b(), Boolean.valueOf(z), j > 0 ? Long.valueOf(j) : null);
                if (!z && !AbstractC6552oM.B(AbstractC7318rC2.a, str2)) {
                    C5746lL1.h.j(mayaForegroundService3.getApplicationContext()).f(str);
                }
                if (c5911ly2 == null) {
                    C2020Tk2 c2020Tk2 = mayaForegroundService3.f1;
                    if (c2020Tk2 != null) {
                        c2020Tk2.g(null);
                    }
                    mayaForegroundService3.b1 = lH;
                    mayaForegroundService3.c1 = System.currentTimeMillis();
                    mayaForegroundService3.d1 = false;
                    mayaForegroundService3.e1 = str;
                    mayaForegroundService3.f1 = AbstractC5030if3.f(mayaForegroundService3.O, null, 0, new J51(mayaForegroundService3, jLongValue, str, null), 3);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public void l() {
        C3937eb1 c3937eb1;
        this.a.Q0 = System.currentTimeMillis();
        MayaForegroundService mayaForegroundService = this.a;
        mayaForegroundService.S0 = mayaForegroundService.Q0;
        C6334nY1 c6334nY1 = this.a.j5;
        synchronized (c6334nY1) {
            c6334nY1.d = 0;
        }
        MayaForegroundService mayaForegroundService2 = this.a;
        mayaForegroundService2.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - mayaForegroundService2.T2 < 60000 || (c3937eb1 = mayaForegroundService2.P) == null || mayaForegroundService2.e0) {
            return;
        }
        mayaForegroundService2.T2 = jCurrentTimeMillis;
        String strV = H53.v(jCurrentTimeMillis);
        try {
            if (c3937eb1.Z != null) {
                return;
            }
            c3937eb1.A0("[CLOCK] Abhi ka sahi time: " + strV + ". Isi ko use karo — ye phone ki local ghadi hai, UTC kabhi mat bolna; get_current_time sirf doosre timezone ke liye.");
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Serializable m(InterfaceC4174fU interfaceC4174fU) {
        I81 i81;
        Serializable nu1;
        if (interfaceC4174fU instanceof I81) {
            i81 = (I81) interfaceC4174fU;
            int i = i81.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                i81.T = i - Integer.MIN_VALUE;
            } else {
                i81 = new I81(this, interfaceC4174fU);
            }
        } else {
            i81 = new I81(this, interfaceC4174fU);
        }
        Object objD = i81.R;
        XU xu = XU.O;
        int i2 = i81.T;
        try {
            if (i2 == 0) {
                Gg3.i(objD);
                S72 s72D = S72.g.d(this.a.getApplicationContext());
                i81.T = 1;
                objD = AbstractC7301r83.d(s72D.f, i81);
                if (objD == xu) {
                    return xu;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objD);
            }
            nu1 = ((C4205fb1) objD).h;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return nu1 instanceof NU1 ? "" : nu1;
    }

    public C7586sC2 n(String str, Map map) {
        C2627Zg1 c2627Zg1;
        String string;
        Object next;
        String string2;
        String str2;
        C2020Tk2 c2020Tk2 = this.a.F1;
        if (c2020Tk2 != null && c2020Tk2.c()) {
            return new C7586sC2("Ek task already chal raha hai, ruko.", "nothing_to_do");
        }
        C2736a6 c2736a6 = this.a.G1;
        if ((c2736a6 != null && c2736a6.m()) || ((c2627Zg1 = this.a.H1) != null && c2627Zg1.k())) {
            return new C7586sC2("Abhi ek agent/mission task chal raha hai — pehle usse khatam hone do.", "nothing_to_do");
        }
        C3907eU0 c3907eU0 = this.a.u1;
        if (c3907eU0 == null) {
            c3907eU0 = null;
        }
        C2837aU0 c2837aU0E = c3907eU0.e(str);
        if (c2837aU0E == null) {
            C3907eU0 c3907eU1 = this.a.u1;
            String strQ = AbstractC6552oM.Q((c3907eU1 != null ? c3907eU1 : null).a(), ", ", null, null, C6724p01.a0, 30);
            return new C7586sC2(AbstractC1258Mc0.j("'", str, "' naam ka koi task mujhe sikhaya nahi gaya. ", AbstractC8011tn2.o(strQ) ? "Abhi tak koi task sikhaya hi nahi hai — pehle sikhao na." : AbstractC6079mb1.e("Ye aate hain mujhe: ", strQ, ".")), "not_found");
        }
        List<String> listB = c2837aU0E.b();
        String str3 = (String) map.get("*");
        if (str3 == null || (string = AbstractC5868ln2.s0(str3).toString()) == null || string.length() == 0) {
            string = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str4 : listB) {
            Iterator it = map.entrySet().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!AbstractC8011tn2.n((String) ((Map.Entry) next).getKey(), str4));
            Map.Entry entry = (Map.Entry) next;
            if (entry == null || (str2 = (String) entry.getValue()) == null || (string2 = AbstractC5868ln2.s0(str2).toString()) == null) {
                string2 = listB.size() == 1 ? string : null;
            }
            if (string2 != null && string2.length() != 0) {
                linkedHashMap.put(str4, string2);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB) {
            if (!linkedHashMap.keySet().contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        if (!(!arrayList.isEmpty())) {
            MayaForegroundService mayaForegroundService = this.a;
            String str5 = "play '" + c2837aU0E.b + "' with slots " + AbstractC6552oM.Q(linkedHashMap.keySet(), ",", null, null, null, 62);
            mayaForegroundService.getClass();
            MayaForegroundService.F2(str5);
            MayaForegroundService mayaForegroundService2 = this.a;
            C2020Tk2 c2020Tk3 = mayaForegroundService2.F1;
            if (c2020Tk3 != null) {
                c2020Tk3.g(null);
            }
            mayaForegroundService2.F1 = AbstractC5030if3.f(mayaForegroundService2.O, null, 0, new M71(c2837aU0E, mayaForegroundService2, linkedHashMap, null), 3);
            return null;
        }
        MayaForegroundService mayaForegroundService3 = this.a;
        String str6 = "play '" + c2837aU0E.b + "' waiting for slots: " + AbstractC6552oM.Q(arrayList, ",", null, null, null, 62);
        mayaForegroundService3.getClass();
        MayaForegroundService.F2(str6);
        return new C7586sC2("Is task ke liye ye cheezein chahiye: " + AbstractC6552oM.Q(arrayList, ", ", null, null, null, 62) + ". Boss se poochho aur `play_macro` dobara call karo (param me '" + AbstractC6552oM.I(arrayList) + "=<value>' bhej dena) — bina value ke chalane se purani hi cheez repeat ho jayegi.", "needs_input");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0082  */
    /* JADX WARN: Code duplicated, block: B:32:0x008b  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object o(int i, InterfaceC4174fU interfaceC4174fU, String str) {
        C4324g21 c4324g21;
        C5930m21 c5930m21;
        boolean zBooleanValue;
        String strG;
        MayaForegroundService mayaForegroundService;
        C5109iz c5109iz;
        if (interfaceC4174fU instanceof C4324g21) {
            c4324g21 = (C4324g21) interfaceC4174fU;
            int i2 = c4324g21.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4324g21.W = i2 - Integer.MIN_VALUE;
            } else {
                c4324g21 = new C4324g21(this, interfaceC4174fU);
            }
        } else {
            c4324g21 = new C4324g21(this, interfaceC4174fU);
        }
        Object objE0 = c4324g21.U;
        XU xu = XU.O;
        int i3 = c4324g21.W;
        if (i3 == 0) {
            Gg3.i(objE0);
            GD0 gd0 = MayaForegroundService.T5;
            MayaForegroundService mayaForegroundService2 = this.a;
            if (!mayaForegroundService2.u2()) {
                return new C8592vz("Camera ki permission band hai, isliye camera NAHI khula (Maya app ki Settings → Advanced → Permissions → 'Camera' → Allow karo), phir dobara bolein.", "needs_permission", false);
            }
            C5109iz c5109iz2 = mayaForegroundService2.T;
            if (c5109iz2 != null && c5109iz2.g != null) {
                int i4 = AbstractC9316yf3.i(i, 1, 60);
                c4324g21.R = i;
                c4324g21.W = 1;
                objE0 = MayaForegroundService.E0(mayaForegroundService2, str, i4, c4324g21);
                if (objE0 == xu) {
                    return xu;
                }
                zBooleanValue = ((Boolean) objE0).booleanValue();
                if (zBooleanValue) {
                    strG = AbstractC1329Mu.g("Scanner me ", i, " second ka video record ho raha hai 🎥 — khud save ho jayega.");
                } else {
                    strG = "Video start nahi hua 🥺";
                }
                return new C8592vz(strG, null, zBooleanValue);
            }
            c4324g21.S = this;
            c4324g21.T = str;
            c4324g21.R = i;
            c4324g21.W = 2;
            if (mayaForegroundService2.c2(c4324g21) == xu) {
                return xu;
            }
            c5930m21 = this;
            mayaForegroundService = c5930m21.a;
            c5109iz = mayaForegroundService.T;
            if (c5109iz == null) {
                c5109iz = new C5109iz(mayaForegroundService.getApplicationContext());
                c5930m21.a.T = c5109iz;
            }
            c4324g21.S = null;
            c4324g21.T = null;
            c4324g21.W = 3;
            AX ax = AbstractC5651l00.a;
            objE0 = AbstractC5030if3.h(AbstractC8996xU0.a, new C2593Yy(i, c5109iz, str, null), c4324g21);
            if (objE0 == xu) {
                return xu;
            }
        } else {
            if (i3 == 1) {
                i = c4324g21.R;
                Gg3.i(objE0);
                zBooleanValue = ((Boolean) objE0).booleanValue();
                if (zBooleanValue) {
                    strG = AbstractC1329Mu.g("Scanner me ", i, " second ka video record ho raha hai 🎥 — khud save ho jayega.");
                } else {
                    strG = "Video start nahi hua 🥺";
                }
                return new C8592vz(strG, null, zBooleanValue);
            }
            if (i3 == 2) {
                i = c4324g21.R;
                str = c4324g21.T;
                c5930m21 = c4324g21.S;
                Gg3.i(objE0);
                mayaForegroundService = c5930m21.a;
                c5109iz = mayaForegroundService.T;
                if (c5109iz == null) {
                    c5109iz = new C5109iz(mayaForegroundService.getApplicationContext());
                    c5930m21.a.T = c5109iz;
                }
                c4324g21.S = null;
                c4324g21.T = null;
                c4324g21.W = 3;
                AX ax2 = AbstractC5651l00.a;
                objE0 = AbstractC5030if3.h(AbstractC8996xU0.a, new C2593Yy(i, c5109iz, str, null), c4324g21);
                if (objE0 == xu) {
                    return xu;
                }
            } else {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objE0);
            }
        }
        C1761Qy c1761Qy = (C1761Qy) objE0;
        return new C8592vz(c1761Qy.b, null, c1761Qy.a);
    }

    public void p() {
        int i;
        MayaForegroundService mayaForegroundService = this.a;
        if (mayaForegroundService.w0) {
            mayaForegroundService.w0 = false;
            int i2 = mayaForegroundService.b4;
            mayaForegroundService.b4 = 0;
            if (mayaForegroundService.K5 && ((i = mayaForegroundService.M5) == R.string.system_ring_ongoing_title || i == R.string.system_status_ring_push)) {
                if (i2 == 0 || i2 == R.string.system_ring_ongoing_title || i2 == R.string.system_status_ring_push) {
                    i2 = MayaForegroundService.Y5;
                }
                try {
                    mayaForegroundService.Z3(i2);
                } catch (Throwable unused) {
                }
            }
            if (mayaForegroundService.v0) {
                AbstractC3806e6.c("RING release: a phone call holds the audio");
                return;
            }
            AbstractC3806e6.c("RING release: hotword and session back");
            mayaForegroundService.j3();
            mayaForegroundService.v3();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object r(InterfaceC4174fU interfaceC4174fU) {
        C4592h21 c4592h21;
        if (interfaceC4174fU instanceof C4592h21) {
            c4592h21 = (C4592h21) interfaceC4174fU;
            int i = c4592h21.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4592h21.T = i - Integer.MIN_VALUE;
            } else {
                c4592h21 = new C4592h21(this, interfaceC4174fU);
            }
        } else {
            c4592h21 = new C4592h21(this, interfaceC4174fU);
        }
        Object objF = c4592h21.R;
        XU xu = XU.O;
        int i2 = c4592h21.T;
        if (i2 == 0) {
            Gg3.i(objF);
            A11 a11 = this.a.Q4;
            c4592h21.T = 1;
            objF = a11.f("", "", c4592h21);
            if (objF == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objF);
        }
        C3799e42 c3799e42 = (C3799e42) objF;
        if (c3799e42.a) {
            AbstractC3806e6.c("SELFIE redirect take_photo -> coach");
            return new C8592vz(c3799e42.b, null, true);
        }
        AbstractC3806e6.c("SELFIE redirect take_photo: coach not shown, plain shot");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0081  */
    /* JADX WARN: Code duplicated, block: B:41:0x009b  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00be  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object s(String str, InterfaceC4174fU interfaceC4174fU) {
        C4860i21 c4860i21;
        C5930m21 c5930m21;
        boolean zBooleanValue;
        String str2;
        MayaForegroundService mayaForegroundService;
        C5109iz c5109iz;
        C5930m21 c5930m22;
        C5109iz c5109iz2;
        if (interfaceC4174fU instanceof C4860i21) {
            c4860i21 = (C4860i21) interfaceC4174fU;
            int i = c4860i21.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4860i21.V = i - Integer.MIN_VALUE;
            } else {
                c4860i21 = new C4860i21(this, interfaceC4174fU);
            }
        } else {
            c4860i21 = new C4860i21(this, interfaceC4174fU);
        }
        Object objE0 = c4860i21.T;
        XU xu = XU.O;
        int i2 = c4860i21.V;
        if (i2 == 0) {
            Gg3.i(objE0);
            GD0 gd0 = MayaForegroundService.T5;
            MayaForegroundService mayaForegroundService2 = this.a;
            if (!mayaForegroundService2.u2()) {
                return new C8592vz("Camera ki permission band hai, isliye camera NAHI khula (Maya app ki Settings → Advanced → Permissions → 'Camera' → Allow karo), phir dobara bolein.", "needs_permission", false);
            }
            C5109iz c5109iz3 = mayaForegroundService2.T;
            if (c5109iz3 != null && c5109iz3.g != null) {
                c4860i21.V = 1;
                objE0 = MayaForegroundService.E0(mayaForegroundService2, str, 0, c4860i21);
                if (objE0 == xu) {
                    return xu;
                }
                zBooleanValue = ((Boolean) objE0).booleanValue();
                if (zBooleanValue) {
                    str2 = "Scanner me video recording START 🎥 — REC chal raha hai, tab chhodo tab bhi chalta rahega; 'stop' bologe tab save kar dungi.";
                } else {
                    str2 = "Video start nahi hua 🥺";
                }
                return new C8592vz(str2, null, zBooleanValue);
            }
            c4860i21.R = this;
            c4860i21.S = str;
            c4860i21.V = 2;
            if (mayaForegroundService2.c2(c4860i21) == xu) {
                return xu;
            }
            c5930m21 = this;
            mayaForegroundService = c5930m21.a;
            c5109iz = mayaForegroundService.T;
            if (c5109iz == null) {
                c5109iz = new C5109iz(mayaForegroundService.getApplicationContext());
                c5930m21.a.T = c5109iz;
            }
            c4860i21.R = c5930m21;
            c4860i21.S = c5109iz;
            c4860i21.V = 3;
            AX ax = AbstractC5651l00.a;
            objE0 = AbstractC5030if3.h(AbstractC8996xU0.a, new C3236bz(c5109iz, str, null), c4860i21);
            if (objE0 == xu) {
                return xu;
            }
            c5930m22 = c5930m21;
            c5109iz2 = c5109iz;
        } else {
            if (i2 == 1) {
                Gg3.i(objE0);
                zBooleanValue = ((Boolean) objE0).booleanValue();
                if (zBooleanValue) {
                    str2 = "Scanner me video recording START 🎥 — REC chal raha hai, tab chhodo tab bhi chalta rahega; 'stop' bologe tab save kar dungi.";
                } else {
                    str2 = "Video start nahi hua 🥺";
                }
                return new C8592vz(str2, null, zBooleanValue);
            }
            if (i2 == 2) {
                str = (String) c4860i21.S;
                c5930m21 = c4860i21.R;
                Gg3.i(objE0);
                mayaForegroundService = c5930m21.a;
                c5109iz = mayaForegroundService.T;
                if (c5109iz == null) {
                    c5109iz = new C5109iz(mayaForegroundService.getApplicationContext());
                    c5930m21.a.T = c5109iz;
                }
                c4860i21.R = c5930m21;
                c4860i21.S = c5109iz;
                c4860i21.V = 3;
                AX ax2 = AbstractC5651l00.a;
                objE0 = AbstractC5030if3.h(AbstractC8996xU0.a, new C3236bz(c5109iz, str, null), c4860i21);
                if (objE0 == xu) {
                    return xu;
                }
                c5930m22 = c5930m21;
                c5109iz2 = c5109iz;
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c5109iz2 = (C5109iz) c4860i21.S;
                c5930m22 = c4860i21.R;
                Gg3.i(objE0);
            }
        }
        C1761Qy c1761Qy = (C1761Qy) objE0;
        if (c1761Qy.a) {
            SD0 sd0 = c5930m22.a.U;
            if (sd0 != null) {
                sd0.g(null);
            }
            MayaForegroundService mayaForegroundService3 = c5930m22.a;
            mayaForegroundService3.U = AbstractC5030if3.f(mayaForegroundService3.O, null, 0, new C5126j21(c5109iz2, mayaForegroundService3, null), 3);
        }
        return new C8592vz(c1761Qy.b, null, c1761Qy.a);
    }

    public String t(String str, String str2, ArrayList arrayList) {
        C2627Zg1 c2627Zg1;
        List list;
        List listQ0;
        MayaForegroundService mayaForegroundService = this.a;
        synchronized (mayaForegroundService.w1) {
            C2020Tk2 c2020Tk2 = mayaForegroundService.F1;
            if (c2020Tk2 != null && c2020Tk2.c()) {
                MayaForegroundService.F2("start REFUSED '" + str + "' — a macro replay is running");
                return "Pehle se ek task chal raha hai — pehle wo khatam hone do.";
            }
            C2736a6 c2736a6 = mayaForegroundService.G1;
            if ((c2736a6 == null || !c2736a6.m()) && ((c2627Zg1 = mayaForegroundService.H1) == null || !c2627Zg1.k())) {
                int size = 0;
                if (!mayaForegroundService.x1) {
                    C3105bU0 c3105bU0 = mayaForegroundService.E1;
                    if (c3105bU0 == null || !AbstractC8011tn2.n(c3105bU0.a, AbstractC5868ln2.s0(str).toString()) || System.currentTimeMillis() - c3105bU0.e >= 300000) {
                        c3105bU0 = null;
                    }
                    mayaForegroundService.y1 = str;
                    mayaForegroundService.z1 = str2;
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String string = AbstractC5868ln2.s0((String) it.next()).toString();
                        if (string.length() == 0) {
                            string = null;
                        }
                        if (string != null) {
                            arrayList2.add(string);
                        }
                    }
                    mayaForegroundService.A1 = arrayList2;
                    synchronized (mayaForegroundService.B1) {
                        mayaForegroundService.B1.clear();
                        if (c3105bU0 != null) {
                            mayaForegroundService.B1.addAll(c3105bU0.d);
                        }
                    }
                    mayaForegroundService.E1 = null;
                    mayaForegroundService.D1 = 0L;
                    mayaForegroundService.x1 = true;
                    MayaForegroundService.l0(mayaForegroundService);
                    mayaForegroundService.Y2();
                    if (c3105bU0 != null && (list = c3105bU0.d) != null) {
                        size = list.size();
                    }
                    MayaForegroundService.F2("start '" + str + "' (restored=" + size + ")");
                    return null;
                }
                synchronized (mayaForegroundService.B1) {
                    listQ0 = AbstractC6552oM.q0(mayaForegroundService.B1);
                }
                mayaForegroundService.Y2();
                MayaForegroundService.F2("start ignored (already recording '" + mayaForegroundService.y1 + "', " + listQ0.size() + " steps)");
                String str3 = mayaForegroundService.y1;
                int size2 = listQ0.size();
                ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(listQ0, 10));
                for (Object obj : listQ0) {
                    int i = size + 1;
                    if (size < 0) {
                        AbstractC6820pM.q();
                        throw null;
                    }
                    arrayList3.add(i + ") " + MayaForegroundService.V1((C4175fU0) obj));
                    size = i;
                }
                return "Pehle se '" + str3 + "' record kar rahi hoon — " + size2 + " step ho chuke: " + AbstractC6552oM.Q(arrayList3, "; ", null, null, null, 62) + ". Dobara shuru NAHI kiya, wahin se continue kar rahi hoon.";
                throw th;
            }
            C2736a6 c2736a7 = mayaForegroundService.G1;
            Boolean boolValueOf = c2736a7 != null ? Boolean.valueOf(c2736a7.m()) : null;
            C2627Zg1 c2627Zg2 = mayaForegroundService.H1;
            MayaForegroundService.F2("start REFUSED '" + str + "' — agent=" + boolValueOf + " mission=" + (c2627Zg2 != null ? Boolean.valueOf(c2627Zg2.k()) : null));
            return "Abhi ek agent/mission task chal raha hai — pehle usse khatam hone do.";
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0060  */
    /* JADX WARN: Code duplicated, block: B:29:0x0063  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object u(InterfaceC4174fU interfaceC4174fU) {
        C5394k21 c5394k21;
        boolean zBooleanValue;
        String str;
        if (interfaceC4174fU instanceof C5394k21) {
            c5394k21 = (C5394k21) interfaceC4174fU;
            int i = c5394k21.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5394k21.T = i - Integer.MIN_VALUE;
            } else {
                c5394k21 = new C5394k21(this, interfaceC4174fU);
            }
        } else {
            c5394k21 = new C5394k21(this, interfaceC4174fU);
        }
        Object objH = c5394k21.R;
        XU xu = XU.O;
        int i2 = c5394k21.T;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objH);
                C1761Qy c1761Qy = (C1761Qy) objH;
                return new C8592vz(c1761Qy.b, null, c1761Qy.a);
            }
            Gg3.i(objH);
            zBooleanValue = ((Boolean) objH).booleanValue();
            if (zBooleanValue) {
                str = "Recording STOP karke Movies/Maya me save kar di 🎥 done!";
            } else {
                str = "Video save fail 🥺";
            }
            return new C8592vz(str, null, zBooleanValue);
        }
        Gg3.i(objH);
        MayaForegroundService mayaForegroundService = this.a;
        SD0 sd0 = mayaForegroundService.U;
        if (sd0 != null) {
            sd0.g(null);
        }
        mayaForegroundService.U = null;
        C5109iz c5109iz = mayaForegroundService.T;
        if (c5109iz != null && c5109iz.l != null) {
            c5394k21.T = 1;
            objH = MayaForegroundService.F0(mayaForegroundService, c5394k21);
            if (objH == xu) {
                return xu;
            }
            zBooleanValue = ((Boolean) objH).booleanValue();
            if (zBooleanValue) {
                str = "Recording STOP karke Movies/Maya me save kar di 🎥 done!";
            } else {
                str = "Video save fail 🥺";
            }
            return new C8592vz(str, null, zBooleanValue);
        }
        if (c5109iz == null) {
            c5109iz = new C5109iz(mayaForegroundService.getApplicationContext());
            mayaForegroundService.T = c5109iz;
        }
        c5394k21.T = 2;
        AX ax = AbstractC5651l00.a;
        objH = AbstractC5030if3.h(AbstractC8996xU0.a, new C4039ez(c5109iz, null), c5394k21);
        if (objH == xu) {
            return xu;
        }
        C1761Qy c1761Qy2 = (C1761Qy) objH;
        return new C8592vz(c1761Qy2.b, null, c1761Qy2.a);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0076  */
    /* JADX WARN: Code duplicated, block: B:32:0x0079  */
    /* JADX WARN: Code duplicated, block: B:41:0x0093  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object v(String str, InterfaceC4174fU interfaceC4174fU) {
        C5662l21 c5662l21;
        C5930m21 c5930m21;
        boolean zBooleanValue;
        String str2;
        MayaForegroundService mayaForegroundService;
        C5109iz c5109iz;
        if (interfaceC4174fU instanceof C5662l21) {
            c5662l21 = (C5662l21) interfaceC4174fU;
            int i = c5662l21.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5662l21.V = i - Integer.MIN_VALUE;
            } else {
                c5662l21 = new C5662l21(this, interfaceC4174fU);
            }
        } else {
            c5662l21 = new C5662l21(this, interfaceC4174fU);
        }
        Object objD0 = c5662l21.T;
        XU xu = XU.O;
        int i2 = c5662l21.V;
        if (i2 == 0) {
            Gg3.i(objD0);
            GD0 gd0 = MayaForegroundService.T5;
            MayaForegroundService mayaForegroundService2 = this.a;
            if (!mayaForegroundService2.u2()) {
                return new C8592vz("Camera ki permission band hai, isliye camera NAHI khula (Maya app ki Settings → Advanced → Permissions → 'Camera' → Allow karo), phir dobara bolein.", "needs_permission", false);
            }
            C5109iz c5109iz2 = mayaForegroundService2.T;
            if (c5109iz2 != null && c5109iz2.g != null) {
                c5662l21.V = 1;
                objD0 = MayaForegroundService.D0(c5662l21, mayaForegroundService2, str);
                if (objD0 == xu) {
                    return xu;
                }
                zBooleanValue = ((Boolean) objD0).booleanValue();
                if (zBooleanValue) {
                    str2 = "Scanner se photo le li 📸 — Pictures/Maya me save ho gayi.";
                } else {
                    str2 = "Photo fail 🥺";
                }
                return new C8592vz(str2, null, zBooleanValue);
            }
            c5662l21.R = this;
            c5662l21.S = str;
            c5662l21.V = 2;
            if (mayaForegroundService2.c2(c5662l21) == xu) {
                return xu;
            }
            c5930m21 = this;
            mayaForegroundService = c5930m21.a;
            c5109iz = mayaForegroundService.T;
            if (c5109iz == null) {
                c5109iz = new C5109iz(mayaForegroundService.getApplicationContext());
                c5930m21.a.T = c5109iz;
            }
            c5662l21.R = null;
            c5662l21.S = null;
            c5662l21.V = 3;
            AX ax = AbstractC5651l00.a;
            objD0 = AbstractC5030if3.h(AbstractC8996xU0.a, new C4843hz(c5109iz, str, null), c5662l21);
            if (objD0 == xu) {
                return xu;
            }
        } else {
            if (i2 == 1) {
                Gg3.i(objD0);
                zBooleanValue = ((Boolean) objD0).booleanValue();
                if (zBooleanValue) {
                    str2 = "Scanner se photo le li 📸 — Pictures/Maya me save ho gayi.";
                } else {
                    str2 = "Photo fail 🥺";
                }
                return new C8592vz(str2, null, zBooleanValue);
            }
            if (i2 == 2) {
                str = c5662l21.S;
                c5930m21 = c5662l21.R;
                Gg3.i(objD0);
                mayaForegroundService = c5930m21.a;
                c5109iz = mayaForegroundService.T;
                if (c5109iz == null) {
                    c5109iz = new C5109iz(mayaForegroundService.getApplicationContext());
                    c5930m21.a.T = c5109iz;
                }
                c5662l21.R = null;
                c5662l21.S = null;
                c5662l21.V = 3;
                AX ax2 = AbstractC5651l00.a;
                objD0 = AbstractC5030if3.h(AbstractC8996xU0.a, new C4843hz(c5109iz, str, null), c5662l21);
                if (objD0 == xu) {
                    return xu;
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objD0);
            }
        }
        C1761Qy c1761Qy = (C1761Qy) objD0;
        return new C8592vz(c1761Qy.b, null, c1761Qy.a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object w(String str, InterfaceC4174fU interfaceC4174fU) {
        J81 j81;
        C5930m21 c5930m21;
        UG2 ug2;
        if (interfaceC4174fU instanceof J81) {
            j81 = (J81) interfaceC4174fU;
            int i = j81.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                j81.V = i - Integer.MIN_VALUE;
            } else {
                j81 = new J81(this, interfaceC4174fU);
            }
        } else {
            j81 = new J81(this, interfaceC4174fU);
        }
        Object obj = j81.T;
        XU xu = XU.O;
        int i2 = j81.V;
        if (i2 == 0) {
            Gg3.i(obj);
            j81.R = this;
            j81.S = str;
            j81.V = 1;
            GD0 gd0 = MayaForegroundService.T5;
            if (this.a.B1(6000L, j81) == xu) {
                return xu;
            }
            c5930m21 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = j81.S;
            c5930m21 = j81.R;
            Gg3.i(obj);
        }
        C3937eb1 c3937eb1 = c5930m21.a.P;
        UG2 ug3 = UG2.a;
        if (c3937eb1 != null) {
            C3937eb1.z0(c3937eb1, str, false, false, 6);
            ug2 = ug3;
        } else {
            ug2 = null;
        }
        if (ug2 != null) {
            return ug3;
        }
        throw new IllegalStateException("session gone");
    }
}
