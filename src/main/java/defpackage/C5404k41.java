package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import com.getmaya.android.core.MayaForegroundService;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: k41, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5404k41 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public ContentResolver S;
    public String T;
    public String U;
    public int V;
    public int W;
    public int X;
    public final /* synthetic */ MayaForegroundService Y;
    public final /* synthetic */ Uri Z;
    public final /* synthetic */ String a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5404k41(MayaForegroundService mayaForegroundService, Uri uri, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.Y = mayaForegroundService;
        this.Z = uri;
        this.a0 = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5404k41) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5404k41(this.Y, this.Z, this.a0, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:106:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:108:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:109:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:112:0x0225 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:115:0x0236  */
    /* JADX WARN: Code duplicated, block: B:116:0x0243  */
    /* JADX WARN: Code duplicated, block: B:118:0x0247  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        ContentResolver contentResolver;
        Object objH;
        MayaForegroundService mayaForegroundService;
        int i;
        int i2;
        boolean z;
        Object objD;
        ContentResolver contentResolver2;
        int i3;
        String str;
        String str2;
        Object objH2;
        boolean z2;
        boolean z3;
        Object objH3;
        AbstractC2402Xc0 abstractC2402Xc0;
        XU xu = XU.O;
        int i4 = this.X;
        UG2 ug2 = UG2.a;
        Uri uri = this.Z;
        String str3 = this.a0;
        MayaForegroundService mayaForegroundService2 = this.Y;
        if (i4 == 0) {
            Gg3.i(obj);
            contentResolver = mayaForegroundService2.getContentResolver();
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C4602h41 c4602h41 = new C4602h41(contentResolver, uri, null);
            this.S = contentResolver;
            this.X = 1;
            objH = AbstractC5030if3.h(executorC8203uX, c4602h41, this);
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i4 != 1) {
                if (i4 == 2) {
                    Gg3.i(obj);
                    objH2 = obj;
                    String string = ((JSONObject) objH2).toString();
                    GD0 gd0 = MayaForegroundService.T5;
                    mayaForegroundService2.getClass();
                    AbstractC5030if3.f(mayaForegroundService2.O, null, 0, new C5672l41(mayaForegroundService2, str3, null, string, null), 3);
                    return ug2;
                }
                if (i4 == 3) {
                    Gg3.i(obj);
                }
                if (i4 == 4) {
                    i3 = this.W;
                    int i5 = this.V;
                    String str4 = this.U;
                    String str5 = this.T;
                    ContentResolver contentResolver3 = this.S;
                    Gg3.i(obj);
                    str2 = str4;
                    str = str5;
                    contentResolver2 = contentResolver3;
                    mayaForegroundService = mayaForegroundService2;
                    i = i5;
                    objD = obj;
                    C3679dd0 c3679dd0 = new C3679dd0(((C4205fb1) objD).a);
                    C2544Yl2 c2544Yl2 = MayaForegroundService.t6;
                    Boolean bool = Boolean.TRUE;
                    c2544Yl2.getClass();
                    c2544Yl2.j(null, bool);
                    ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
                    if (i != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i3 != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    C4870i41 c4870i41 = new C4870i41(z2, z3, contentResolver2, this.Z, str2, c3679dd0, str, this.a0, this.Y, null);
                    this.S = null;
                    this.T = null;
                    this.U = null;
                    this.X = 5;
                    objH3 = AbstractC5030if3.h(executorC8203uX2, c4870i41, this);
                    if (objH3 == xu) {
                        return xu;
                    }
                } else {
                    if (i4 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                    objH3 = obj;
                    mayaForegroundService = mayaForegroundService2;
                }
                abstractC2402Xc0 = (AbstractC2402Xc0) objH3;
                C2544Yl2 c2544Yl3 = MayaForegroundService.t6;
                Boolean bool2 = Boolean.FALSE;
                c2544Yl3.getClass();
                c2544Yl3.j(null, bool2);
                if (abstractC2402Xc0 instanceof C2298Wc0) {
                    mayaForegroundService.X2(new C3307cE(((C2298Wc0) abstractC2402Xc0).a, true, false));
                } else if (abstractC2402Xc0 instanceof C2194Vc0) {
                    mayaForegroundService.X2(new C3307cE(AbstractC1329Mu.h("[file] ", ((C2194Vc0) abstractC2402Xc0).a), true, false));
                }
                return ug2;
            }
            contentResolver = this.S;
            Gg3.i(obj);
            objH = obj;
        }
        String str6 = (String) objH;
        if (str6 == null) {
            str6 = "file";
        }
        String type = contentResolver.getType(uri);
        if (type == null) {
            type = "";
        }
        if (!AbstractC8011tn2.u(type, "video/", false)) {
            if (!AbstractC8011tn2.u(type, "audio/", false)) {
                List list = MayaForegroundService.X5;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (AbstractC8011tn2.l(str6, (String) it.next(), true)) {
                            }
                        }
                    }
                }
            }
            ExecutorC8203uX executorC8203uX3 = AbstractC5651l00.b;
            C5136j41 c5136j41 = new C5136j41(mayaForegroundService2, uri, null);
            this.S = null;
            this.X = 2;
            objH2 = AbstractC5030if3.h(executorC8203uX3, c5136j41, this);
            if (objH2 == xu) {
                return xu;
            }
            String string2 = ((JSONObject) objH2).toString();
            GD0 gd1 = MayaForegroundService.T5;
            mayaForegroundService2.getClass();
            AbstractC5030if3.f(mayaForegroundService2.O, null, 0, new C5672l41(mayaForegroundService2, str3, null, string2, null), 3);
            return ug2;
        }
        mayaForegroundService = mayaForegroundService2;
        C3307cE c3307cE = new C3307cE(AbstractC6079mb1.e("📎 ", str6, AbstractC8011tn2.o(str3) ^ true ? " — ".concat(str3) : ""), false, false);
        GD0 gd2 = MayaForegroundService.T5;
        mayaForegroundService.X2(c3307cE);
        i = (type.equals("application/pdf") || AbstractC8011tn2.l(str6, ".pdf", true)) ? 1 : 0;
        if (AbstractC8011tn2.u(type, "image/", false)) {
            i2 = 1;
        } else {
            List list2 = MayaForegroundService.W5;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it2 = list2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (AbstractC8011tn2.l(str6, (String) it2.next(), true)) {
                            i2 = 1;
                        }
                    }
                }
            }
            i2 = 0;
        }
        if (AbstractC8011tn2.u(type, "text/", false) || type.equals("application/json")) {
            z = true;
        } else {
            List list3 = MayaForegroundService.V5;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                Iterator it3 = list3.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        if (AbstractC8011tn2.l(str6, (String) it3.next(), true)) {
                            z = true;
                        }
                    }
                }
            }
            z = false;
        }
        if (i == 0 && i2 == 0 && !z) {
            mayaForegroundService.X2(new C3307cE("Ye file type abhi nahi padh paati 🥺 — image, PDF, text file (.md / .txt / .csv / code) ya koi voice note / audio bhejo, wo turant samajh jaungi.", true, false));
            return ug2;
        }
        if (AbstractC8705wO1.f.a(str3)) {
            this.S = null;
            this.X = 3;
            return MayaForegroundService.Y(this.Y, this.Z, str6, type, i, i2, this) == xu ? xu : ug2;
        }
        S72 s72D = S72.g.d(mayaForegroundService.getApplicationContext());
        this.S = contentResolver;
        this.T = str6;
        this.U = type;
        this.V = i;
        this.W = i2;
        this.X = 4;
        objD = AbstractC7301r83.d(s72D.f, this);
        if (objD == xu) {
            return xu;
        }
        contentResolver2 = contentResolver;
        i3 = i2;
        str = str6;
        str2 = type;
        C3679dd0 c3679dd1 = new C3679dd0(((C4205fb1) objD).a);
        C2544Yl2 c2544Yl4 = MayaForegroundService.t6;
        Boolean bool3 = Boolean.TRUE;
        c2544Yl4.getClass();
        c2544Yl4.j(null, bool3);
        ExecutorC8203uX executorC8203uX4 = AbstractC5651l00.b;
        if (i != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i3 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        C4870i41 c4870i42 = new C4870i41(z2, z3, contentResolver2, this.Z, str2, c3679dd1, str, this.a0, this.Y, null);
        this.S = null;
        this.T = null;
        this.U = null;
        this.X = 5;
        objH3 = AbstractC5030if3.h(executorC8203uX4, c4870i42, this);
        if (objH3 == xu) {
            return xu;
        }
        abstractC2402Xc0 = (AbstractC2402Xc0) objH3;
        C2544Yl2 c2544Yl5 = MayaForegroundService.t6;
        Boolean bool4 = Boolean.FALSE;
        c2544Yl5.getClass();
        c2544Yl5.j(null, bool4);
        if (abstractC2402Xc0 instanceof C2298Wc0) {
            mayaForegroundService.X2(new C3307cE(((C2298Wc0) abstractC2402Xc0).a, true, false));
        } else if (abstractC2402Xc0 instanceof C2194Vc0) {
            mayaForegroundService.X2(new C3307cE(AbstractC1329Mu.h("[file] ", ((C2194Vc0) abstractC2402Xc0).a), true, false));
        }
        return ug2;
    }
}
