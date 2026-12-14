package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.util.List;

/* JADX INFO: renamed from: av0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2954av0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ CG2 T;
    public final /* synthetic */ C8030ts1 U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2954av0(CG2 cg2, C8030ts1 c8030ts1, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = cg2;
        this.U = c8030ts1;
        this.V = context;
        this.W = interfaceC6123mk1;
        this.X = interfaceC6123mk2;
        this.Y = interfaceC6123mk3;
        this.Z = interfaceC6123mk4;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2954av0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2954av0(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C5911ly1 c5911ly1;
        String strA;
        XU xu = XU.O;
        int i = this.S;
        C8030ts1 c8030ts1 = this.U;
        if (i == 0) {
            Gg3.i(obj);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C2682Zu0 c2682Zu0 = new C2682Zu0(this.V, c8030ts1, null);
            this.S = 1;
            obj = AbstractC5030if3.h(executorC8203uX, c2682Zu0, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        C5911ly1 c5911ly2 = (C5911ly1) obj;
        InterfaceC0804Hs1 interfaceC0804Hs1 = (InterfaceC0804Hs1) c5911ly2.O;
        this.W.setValue((List) c5911ly2.P);
        boolean z = interfaceC0804Hs1 instanceof C0596Fs1;
        CG2 cg2 = this.T;
        if (z) {
            c5911ly1 = new C5911ly1(Boolean.TRUE, cg2.a(new Object[]{((C0596Fs1) interfaceC0804Hs1).a.a.b}, R.string.settings_voice_hunter_imported));
        } else if (interfaceC0804Hs1 instanceof C0700Gs1) {
            Boolean bool = Boolean.FALSE;
            int iC = AbstractC0094Ax.C(((C0700Gs1) interfaceC0804Hs1).a);
            if (iC == 0) {
                strA = cg2.a(new Object[]{c8030ts1.a}, R.string.settings_voice_hunter_import_not_whole);
            } else if (iC == 1) {
                strA = cg2.a(new Object[0], R.string.settings_voice_hunter_import_no_space);
            } else if (iC == 2) {
                strA = cg2.a(new Object[]{c8030ts1.a}, R.string.settings_voice_hunter_import_unreadable);
            } else if (iC == 3) {
                strA = cg2.a(new Object[]{c8030ts1.a}, R.string.settings_voice_hunter_import_changed);
            } else {
                if (iC != 4) {
                    throw new C6288nN();
                }
                strA = cg2.a(new Object[0], R.string.settings_voice_hunter_import_failed);
            }
            c5911ly1 = new C5911ly1(bool, strA);
        } else {
            if (interfaceC0804Hs1 != null) {
                throw new C6288nN();
            }
            c5911ly1 = new C5911ly1(Boolean.FALSE, cg2.a(new Object[0], R.string.settings_voice_hunter_import_failed));
        }
        this.X.setValue(c5911ly1);
        this.Y.setValue(Boolean.FALSE);
        InterfaceC6123mk1 interfaceC6123mk1 = this.Z;
        interfaceC6123mk1.setValue(Integer.valueOf(Ve3.b(interfaceC6123mk1) + 1));
        return UG2.a;
    }
}
