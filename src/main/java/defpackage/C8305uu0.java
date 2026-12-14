package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import java.util.List;

/* JADX INFO: renamed from: uu0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8305uu0 {
    public final Context a;
    public volatile Messenger c;
    public volatile C4682hN d;
    public volatile InterfaceC4414gN e;
    public volatile C4682hN f;
    public final Messenger b = new Messenger(new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: hu0
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            C8305uu0 c8305uu0 = this.a;
            Bundle data = message.getData();
            if (data == null) {
                data = new Bundle();
            }
            switch (message.what) {
                case 101:
                    String string = data.getString("text");
                    String str = string == null ? "" : string;
                    String string2 = data.getString("summary");
                    c8305uu0.e(new C5090iu0(str, string2 == null ? "" : string2, data.getString("url"), null, true));
                    break;
                case 102:
                    String string3 = data.getString("text");
                    if (string3 == null) {
                        string3 = "";
                    }
                    String string4 = data.getString("message");
                    if (string4 == null) {
                        string4 = "unknown error";
                    }
                    c8305uu0.e(new C5090iu0(string3, "", null, string4, false));
                    break;
                case 103:
                    C4682hN c4682hN = c8305uu0.f;
                    if (c4682hN != null) {
                        String[] stringArray = data.getStringArray("projects");
                        c4682hN.j0(stringArray != null ? AbstractC0450Ei.Q(stringArray) : Q50.O);
                    }
                    c8305uu0.f = null;
                    break;
            }
            return true;
        }
    }));
    public volatile String g = "";
    public final Object h = new Object();
    public final ServiceConnectionC5358ju0 i = new ServiceConnectionC5358ju0(this);

    public C8305uu0(Context context) {
        this.a = context;
    }

    public final C5090iu0 a() {
        String str = this.g;
        if (AbstractC8011tn2.o(str)) {
            str = "pehle wala";
        }
        return new C5090iu0("", "", null, "HunterCode pe ek kaam (" + ((Object) str) + ") abhi chal raha hai, aur wo ek baar me ek hi cheez karta hai. Usse poora hone do — main bata dungi — phir ye bolo.", false);
    }

    public final boolean b(String str, C4682hN c4682hN) {
        boolean z;
        synchronized (this.h) {
            PU pu = this.e;
            z = true;
            if (pu == null || !((C5181jE0) pu).c()) {
                this.e = c4682hN;
                this.g = str;
            } else {
                z = false;
            }
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00b9 A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:13:0x002c, B:43:0x00b5, B:45:0x00b9), top: B:50:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C5626ku0 c5626ku0;
        C8305uu0 c8305uu0;
        C8305uu0 c8305uu1;
        Throwable th;
        InterfaceC4414gN interfaceC4414gN;
        C5090iu0 c5090iu0;
        if (interfaceC4174fU instanceof C5626ku0) {
            c5626ku0 = (C5626ku0) interfaceC4174fU;
            int i = c5626ku0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5626ku0.V = i - Integer.MIN_VALUE;
            } else {
                c5626ku0 = new C5626ku0(this, interfaceC4174fU);
            }
        } else {
            c5626ku0 = new C5626ku0(this, interfaceC4174fU);
        }
        Object objD = c5626ku0.T;
        XU xu = XU.O;
        int i2 = c5626ku0.V;
        if (i2 == 0) {
            Gg3.i(objD);
            c5626ku0.R = this;
            c5626ku0.S = str;
            c5626ku0.V = 1;
            objD = d(c5626ku0);
            if (objD == xu) {
                return xu;
            }
            c8305uu0 = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4414gN = (InterfaceC4414gN) c5626ku0.S;
                c8305uu1 = c5626ku0.R;
                try {
                    Gg3.i(objD);
                    c5090iu0 = (C5090iu0) objD;
                    if (c5090iu0 == null) {
                        c5090iu0 = new C5090iu0("", "", null, "Deploy ka jawab time pe nahi aaya.", false);
                    }
                    c8305uu1.j(interfaceC4414gN);
                    return c5090iu0;
                } catch (Throwable th2) {
                    th = th2;
                    c8305uu1.j(interfaceC4414gN);
                    throw th;
                }
            }
            str = (String) c5626ku0.S;
            c8305uu0 = c5626ku0.R;
            Gg3.i(objD);
        }
        if (!((Boolean) objD).booleanValue()) {
            return c8305uu0.h();
        }
        C4682hN c4682hNA = Th3.a();
        if (!c8305uu0.b("Vercel deploy", c4682hNA)) {
            return c8305uu0.a();
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("secret", "maya-huntercode-bridge-v1");
            bundle.putString("name", str);
            if (!c8305uu0.l(4, bundle)) {
                C5090iu0 c5090iu0H = c8305uu0.h();
                c8305uu0.j(c4682hNA);
                return c5090iu0H;
            }
            C5894lu0 c5894lu0 = new C5894lu0(c4682hNA, null);
            c5626ku0.R = c8305uu0;
            c5626ku0.S = c4682hNA;
            c5626ku0.V = 2;
            Object objQ = AbstractC6885pb3.q(360000L, c5894lu0, c5626ku0);
            if (objQ == xu) {
                return xu;
            }
            c8305uu1 = c8305uu0;
            objD = objQ;
            interfaceC4414gN = c4682hNA;
            c5090iu0 = (C5090iu0) objD;
            if (c5090iu0 == null) {
                c5090iu0 = new C5090iu0("", "", null, "Deploy ka jawab time pe nahi aaya.", false);
            }
            c8305uu1.j(interfaceC4414gN);
            return c5090iu0;
        } catch (Throwable th3) {
            c8305uu1 = c8305uu0;
            th = th3;
            interfaceC4414gN = c4682hNA;
            c8305uu1.j(interfaceC4414gN);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(InterfaceC4174fU interfaceC4174fU) {
        C6162mu0 c6162mu0;
        boolean zBindService;
        if (interfaceC4174fU instanceof C6162mu0) {
            c6162mu0 = (C6162mu0) interfaceC4174fU;
            int i = c6162mu0.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6162mu0.T = i - Integer.MIN_VALUE;
            } else {
                c6162mu0 = new C6162mu0(this, interfaceC4174fU);
            }
        } else {
            c6162mu0 = new C6162mu0(this, interfaceC4174fU);
        }
        Object objQ = c6162mu0.R;
        XU xu = XU.O;
        int i2 = c6162mu0.T;
        if (i2 == 0) {
            Gg3.i(objQ);
            if (this.c != null) {
                return Boolean.TRUE;
            }
            if (!f()) {
                return Boolean.FALSE;
            }
            C4682hN c4682hNA = Th3.a();
            this.d = c4682hNA;
            try {
                zBindService = this.a.bindService(new Intent("com.huntercode.mobile.action.MAYA_BRIDGE").setPackage("com.huntercode.mobile"), this.i, 1);
            } catch (Exception unused) {
                zBindService = false;
            }
            if (!zBindService) {
                return Boolean.FALSE;
            }
            C6430nu0 c6430nu0 = new C6430nu0(c4682hNA, null);
            c6162mu0.T = 1;
            objQ = AbstractC6885pb3.q(8000L, c6430nu0, c6162mu0);
            if (objQ == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objQ);
        }
        Boolean bool = (Boolean) objQ;
        return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
    }

    public final void e(C5090iu0 c5090iu0) {
        synchronized (this.h) {
            InterfaceC4414gN interfaceC4414gN = this.e;
            if (interfaceC4414gN != null) {
                ((C4682hN) interfaceC4414gN).j0(c5090iu0);
            }
            this.e = null;
            this.g = "";
        }
    }

    public final boolean f() {
        Object nu1;
        try {
            nu1 = this.a.getPackageManager().getPackageInfo("com.huntercode.mobile", 0);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return !(nu1 instanceof NU1);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C6698ou0 c6698ou0;
        C8305uu0 c8305uu0;
        C4682hN c4682hN;
        Throwable th;
        C8305uu0 c8305uu1;
        List list;
        if (interfaceC4174fU instanceof C6698ou0) {
            c6698ou0 = (C6698ou0) interfaceC4174fU;
            int i = c6698ou0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6698ou0.V = i - Integer.MIN_VALUE;
            } else {
                c6698ou0 = new C6698ou0(this, interfaceC4174fU);
            }
        } else {
            c6698ou0 = new C6698ou0(this, interfaceC4174fU);
        }
        Object objD = c6698ou0.T;
        XU xu = XU.O;
        int i2 = c6698ou0.V;
        List list2 = Q50.O;
        if (i2 == 0) {
            Gg3.i(objD);
            c6698ou0.R = this;
            c6698ou0.V = 1;
            objD = d(c6698ou0);
            if (objD == xu) {
                return xu;
            }
            c8305uu0 = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c4682hN = c6698ou0.S;
                c8305uu1 = c6698ou0.R;
                try {
                    Gg3.i(objD);
                    list = (List) objD;
                    if (list != null) {
                        list2 = list;
                    }
                    if (c8305uu1.f == c4682hN) {
                        c8305uu1.f = null;
                    }
                    return list2;
                } catch (Throwable th2) {
                    th = th2;
                    if (c8305uu1.f == c4682hN) {
                        c8305uu1.f = null;
                    }
                    throw th;
                }
            }
            c8305uu0 = c6698ou0.R;
            Gg3.i(objD);
        }
        if (!((Boolean) objD).booleanValue()) {
            return list2;
        }
        C4682hN c4682hN2 = c8305uu0.f;
        if (c4682hN2 != null && c4682hN2.c()) {
            return list2;
        }
        C4682hN c4682hNA = Th3.a();
        c8305uu0.f = c4682hNA;
        try {
            Bundle bundle = new Bundle();
            bundle.putString("secret", "maya-huntercode-bridge-v1");
            if (!c8305uu0.l(2, bundle)) {
                if (c8305uu0.f == c4682hNA) {
                    c8305uu0.f = null;
                }
                return list2;
            }
            C6966pu0 c6966pu0 = new C6966pu0(c4682hNA, null);
            c6698ou0.R = c8305uu0;
            c6698ou0.S = c4682hNA;
            c6698ou0.V = 2;
            Object objQ = AbstractC6885pb3.q(10000L, c6966pu0, c6698ou0);
            if (objQ == xu) {
                return xu;
            }
            c4682hN = c4682hNA;
            objD = objQ;
            c8305uu1 = c8305uu0;
            list = (List) objD;
            if (list != null) {
                list2 = list;
            }
            if (c8305uu1.f == c4682hN) {
                c8305uu1.f = null;
            }
            return list2;
        } catch (Throwable th3) {
            c4682hN = c4682hNA;
            th = th3;
            c8305uu1 = c8305uu0;
            if (c8305uu1.f == c4682hN) {
                c8305uu1.f = null;
            }
            throw th;
        }
    }

    public final C5090iu0 h() {
        return new C5090iu0("", "", null, f() ? "HunterCode app se connect nahi ho payi. Koi baat nahi - `create_website` / `create_code_project` se main khud bana deti hoon, wo yahin phone par chalta hai." : "HunterCode ek OPTIONAL extra app hai aur wo install nahi hai - par iski zaroorat nahi. Coding main khud karti hoon: website ke liye `create_website`, baaki kisi bhi language ke liye `create_code_project`, aur badalne ke liye `update_website`. Wahi use karo.", false);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00eb A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:13:0x002c, B:43:0x00e7, B:45:0x00eb), top: B:50:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(InterfaceC4174fU interfaceC4174fU, String str, String str2, String str3, String str4, boolean z) throws Throwable {
        C7234qu0 c7234qu0;
        boolean z2;
        String str5;
        String str6;
        String str7;
        C8305uu0 c8305uu0;
        InterfaceC4414gN interfaceC4414gN;
        Throwable th;
        C5090iu0 c5090iu0;
        if (interfaceC4174fU instanceof C7234qu0) {
            c7234qu0 = (C7234qu0) interfaceC4174fU;
            int i = c7234qu0.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7234qu0.Z = i - Integer.MIN_VALUE;
            } else {
                c7234qu0 = new C7234qu0(this, interfaceC4174fU);
            }
        } else {
            c7234qu0 = new C7234qu0(this, interfaceC4174fU);
        }
        Object objD = c7234qu0.X;
        XU xu = XU.O;
        int i2 = c7234qu0.Z;
        if (i2 == 0) {
            Gg3.i(objD);
            c7234qu0.R = this;
            c7234qu0.S = str;
            c7234qu0.T = str2;
            c7234qu0.U = str3;
            c7234qu0.V = str4;
            c7234qu0.W = z;
            c7234qu0.Z = 1;
            objD = d(c7234qu0);
            if (objD == xu) {
                return xu;
            }
            z2 = z;
            str5 = str4;
            str6 = str3;
            str7 = str2;
            c8305uu0 = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4414gN = (InterfaceC4414gN) c7234qu0.S;
                c8305uu0 = c7234qu0.R;
                try {
                    Gg3.i(objD);
                    c5090iu0 = (C5090iu0) objD;
                    if (c5090iu0 == null) {
                        c5090iu0 = new C5090iu0("", "", null, "Push ka jawab time pe nahi aaya.", false);
                    }
                    c8305uu0.j(interfaceC4414gN);
                    return c5090iu0;
                } catch (Throwable th2) {
                    th = th2;
                    c8305uu0.j(interfaceC4414gN);
                    throw th;
                }
            }
            boolean z3 = c7234qu0.W;
            String str8 = c7234qu0.V;
            String str9 = c7234qu0.U;
            String str10 = c7234qu0.T;
            str = (String) c7234qu0.S;
            C8305uu0 c8305uu1 = c7234qu0.R;
            Gg3.i(objD);
            str7 = str10;
            c8305uu0 = c8305uu1;
            z2 = z3;
            str5 = str8;
            str6 = str9;
        }
        if (!((Boolean) objD).booleanValue()) {
            return c8305uu0.h();
        }
        C4682hN c4682hNA = Th3.a();
        if (!c8305uu0.b("GitHub push", c4682hNA)) {
            return c8305uu0.a();
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("secret", "maya-huntercode-bridge-v1");
            bundle.putString("owner", str);
            bundle.putString("repo", str7);
            bundle.putString("branch", str6);
            bundle.putString("message", str5);
            bundle.putBoolean("createIfMissing", z2);
            if (!c8305uu0.l(3, bundle)) {
                C5090iu0 c5090iu0H = c8305uu0.h();
                c8305uu0.j(c4682hNA);
                return c5090iu0H;
            }
            C7501ru0 c7501ru0 = new C7501ru0(c4682hNA, null);
            c7234qu0.R = c8305uu0;
            c7234qu0.S = c4682hNA;
            c7234qu0.T = null;
            c7234qu0.U = null;
            c7234qu0.V = null;
            c7234qu0.Z = 2;
            Object objQ = AbstractC6885pb3.q(360000L, c7501ru0, c7234qu0);
            if (objQ == xu) {
                return xu;
            }
            interfaceC4414gN = c4682hNA;
            objD = objQ;
            c5090iu0 = (C5090iu0) objD;
            if (c5090iu0 == null) {
                c5090iu0 = new C5090iu0("", "", null, "Push ka jawab time pe nahi aaya.", false);
            }
            c8305uu0.j(interfaceC4414gN);
            return c5090iu0;
        } catch (Throwable th3) {
            interfaceC4414gN = c4682hNA;
            th = th3;
            c8305uu0.j(interfaceC4414gN);
            throw th;
        }
    }

    public final void j(InterfaceC4414gN interfaceC4414gN) {
        synchronized (this.h) {
            if (this.e == interfaceC4414gN) {
                this.e = null;
                this.g = "";
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00e3 A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:13:0x002c, B:51:0x00df, B:53:0x00e3), top: B:58:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(String str, String str2, String str3, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C7769su0 c7769su0;
        Object obj;
        String str4;
        String str5;
        C8305uu0 c8305uu0;
        InterfaceC4414gN interfaceC4414gN;
        C5090iu0 c5090iu0;
        if (interfaceC4174fU instanceof C7769su0) {
            c7769su0 = (C7769su0) interfaceC4174fU;
            int i = c7769su0.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7769su0.X = i - Integer.MIN_VALUE;
            } else {
                c7769su0 = new C7769su0(this, interfaceC4174fU);
            }
        } else {
            c7769su0 = new C7769su0(this, interfaceC4174fU);
        }
        Object objQ = c7769su0.V;
        XU xu = XU.O;
        int i2 = c7769su0.X;
        if (i2 == 0) {
            Gg3.i(objQ);
            c7769su0.R = this;
            c7769su0.S = str;
            c7769su0.T = str2;
            c7769su0.U = str3;
            c7769su0.X = 1;
            Object objD = d(c7769su0);
            if (objD == xu) {
                return xu;
            }
            obj = objD;
            str4 = str3;
            str5 = str2;
            c8305uu0 = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4414gN = (InterfaceC4414gN) c7769su0.S;
                c8305uu0 = c7769su0.R;
                try {
                    Gg3.i(objQ);
                    c5090iu0 = (C5090iu0) objQ;
                    if (c5090iu0 == null) {
                        c5090iu0 = new C5090iu0("", "", null, "HunterCode ne time pe jawab nahi diya (kaam abhi bhi chal raha ho sakta hai).", false);
                    }
                    c8305uu0.j(interfaceC4414gN);
                    return c5090iu0;
                } catch (Throwable th) {
                    th = th;
                    c8305uu0.j(interfaceC4414gN);
                    throw th;
                }
            }
            String str6 = c7769su0.U;
            String str7 = c7769su0.T;
            str = (String) c7769su0.S;
            C8305uu0 c8305uu1 = c7769su0.R;
            Gg3.i(objQ);
            str5 = str7;
            c8305uu0 = c8305uu1;
            obj = objQ;
            str4 = str6;
        }
        if (!((Boolean) obj).booleanValue()) {
            return c8305uu0.h();
        }
        C4682hN c4682hNA = Th3.a();
        if (!c8305uu0.b("coding task", c4682hNA)) {
            return c8305uu0.a();
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("secret", "maya-huntercode-bridge-v1");
            bundle.putString("prompt", str);
            if (str5 != null) {
                if (!(!AbstractC8011tn2.o(str5))) {
                    str5 = null;
                }
                if (str5 != null) {
                    bundle.putString("project", str5);
                }
            }
            bundle.putString("mode", str4);
            bundle.putBoolean("autoRun", true);
            if (!c8305uu0.l(1, bundle)) {
                C5090iu0 c5090iu0H = c8305uu0.h();
                c8305uu0.j(c4682hNA);
                return c5090iu0H;
            }
            C8037tu0 c8037tu0 = new C8037tu0(c4682hNA, null);
            c7769su0.R = c8305uu0;
            c7769su0.S = c4682hNA;
            c7769su0.T = null;
            c7769su0.U = null;
            c7769su0.X = 2;
            objQ = AbstractC6885pb3.q(360000L, c8037tu0, c7769su0);
            if (objQ == xu) {
                return xu;
            }
            interfaceC4414gN = c4682hNA;
            c5090iu0 = (C5090iu0) objQ;
            if (c5090iu0 == null) {
                c5090iu0 = new C5090iu0("", "", null, "HunterCode ne time pe jawab nahi diya (kaam abhi bhi chal raha ho sakta hai).", false);
            }
            c8305uu0.j(interfaceC4414gN);
            return c5090iu0;
        } catch (Throwable th2) {
            th = th2;
            interfaceC4414gN = c4682hNA;
            c8305uu0.j(interfaceC4414gN);
            throw th;
        }
    }

    public final boolean l(int i, Bundle bundle) {
        Messenger messenger = this.c;
        if (messenger == null) {
            return false;
        }
        try {
            Message messageObtain = Message.obtain((Handler) null, i);
            messageObtain.setData(bundle);
            messageObtain.replyTo = this.b;
            messenger.send(messageObtain);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
