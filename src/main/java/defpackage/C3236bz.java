package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.os.Build;
import android.provider.MediaStore;

/* JADX INFO: renamed from: bz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3236bz extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C5109iz T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3236bz(C5109iz c5109iz, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5109iz;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3236bz) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3236bz(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String str = this.U;
        XU xu = XU.O;
        int i = this.S;
        C5109iz c5109iz = this.T;
        if (i == 0) {
            Gg3.i(obj);
            if (c5109iz.b != null) {
                return new C1761Qy("Recording pehle se chal rahi hai — 'stop' bolo to save kar dun.", null, false);
            }
            this.S = 1;
            obj = C5109iz.a(c5109iz, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        C6014mL1 c6014mL1 = (C6014mL1) obj;
        if (c6014mL1 == null) {
            c5109iz.getClass();
            return new C1761Qy("Camera service nahi mil paayi — is phone pe camera abhi available nahi hai.", null, false);
        }
        C1865Ry c1865Ry = new C1865Ry(0);
        c1865Ry.P.g(EnumC3344cN0.S);
        C2485Xx c2485Xx = VO1.f0;
        C7398rW2 c7398rW2A = C2645Zl.a();
        AW2 aw2H = AW2.h(C6129mm.d);
        C1194Lm c1194Lm = (C1194Lm) c7398rW2A.P;
        if (c1194Lm == null) {
            throw new IllegalStateException("Property \"videoSpec\" has not been set");
        }
        C6956pr2 c6956pr2 = new C6956pr2(4);
        c6956pr2.P = c1194Lm.a;
        c6956pr2.Q = c1194Lm.b;
        c6956pr2.R = c1194Lm.c;
        c6956pr2.S = Integer.valueOf(c1194Lm.d);
        c6956pr2.P = aw2H;
        c7398rW2A.P = c6956pr2.d();
        VO1 vo1 = new VO1(c7398rW2A.d(), c2485Xx, c2485Xx);
        C3338cL2 c3338cL2K = C3338cL2.K(vo1);
        try {
            c6014mL1.e();
            c6014mL1.a(c1865Ry, C5109iz.b(c5109iz, str), c3338cL2K);
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", AbstractC6079mb1.f("Maya_", C5109iz.c(c5109iz), "_", C5109iz.d(str), ".mp4"));
            contentValues.put("mime_type", "video/mp4");
            if (Build.VERSION.SDK_INT >= 29) {
                contentValues.put("relative_path", "Movies/Maya");
            }
            Context context = c5109iz.a;
            LS1 ls1 = new LS1(context.getContentResolver(), MediaStore.Video.Media.EXTERNAL_CONTENT_URI);
            ((C8890x5) ls1.O).f = contentValues;
            C9572zd1 c9572zd1C = ls1.c();
            c5109iz.e = null;
            c5109iz.f = false;
            c5109iz.c = c1865Ry;
            c5109iz.d = c6014mL1;
            c5109iz.b = new C8890x5(context, vo1, c9572zd1C).J(AbstractC4986iW.i(context), new C2969az(c5109iz, 0));
            return new C1761Qy(C5109iz.d(str).concat(" camera se video recording START 🎥 — 'recording stop karo' bologe tab save kar dungi."), null, true);
        } catch (Exception e) {
            c1865Ry.c();
            c5109iz.getClass();
            String strD = C5109iz.d(str);
            String message = e.getMessage();
            if (message == null) {
                message = "unknown";
            }
            return new C1761Qy(AbstractC7055qD2.k(strD, " camera khul nahi paya (", message, ")."), null, false);
        }
    }
}
