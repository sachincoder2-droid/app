package defpackage;

import android.content.Context;
import android.net.Uri;
import com.getmaya.android.R;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: renamed from: Go, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0682Go extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ Uri U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ WU Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0682Go(Context context, Uri uri, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = uri;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
        this.X = interfaceC6123mk3;
        this.Y = c3639dU;
        this.Z = interfaceC6123mk4;
        this.a0 = interfaceC6123mk5;
        this.b0 = interfaceC6123mk6;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0682Go) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1 = this.Z;
        return new C0682Go(this.T, this.U, this.V, this.W, this.X, (C3639dU) this.Y, interfaceC6123mk1, this.a0, this.b0, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String strH;
        XU xu = XU.O;
        int i = this.S;
        InterfaceC6123mk1 interfaceC6123mk1 = this.V;
        Context context = this.T;
        try {
            if (i == 0) {
                Gg3.i(obj);
                ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                C1303Mn1 c1303Mn1 = C1303Mn1.P;
                executorC8203uX.getClass();
                PU puB = AbstractC1743Qt1.b(executorC8203uX, c1303Mn1);
                C0578Fo c0578Fo = new C0578Fo(context, this.U, null);
                this.S = 1;
                obj = AbstractC5030if3.h(puB, c0578Fo, this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            Object obj2 = ((OU1) obj).O;
            interfaceC6123mk1.setValue(null);
            if (obj2 instanceof NU1) {
                obj2 = null;
            }
            AbstractC9352yo abstractC9352yo = (AbstractC9352yo) obj2;
            boolean z = abstractC9352yo instanceof C9084xo;
            InterfaceC6123mk1 interfaceC6123mk2 = this.X;
            InterfaceC6123mk1 interfaceC6123mk3 = this.W;
            if (z) {
                AbstractC9301yc3.d(interfaceC6123mk3, false);
                C9620zo c9620zo = ((C9084xo) abstractC9352yo).a;
                String str = c9620zo.d > 0 ? new SimpleDateFormat("d MMM yyyy", Locale.getDefault()).format(new Date(c9620zo.d)) : null;
                int i2 = c9620zo.a;
                String strValueOf = String.valueOf(i2);
                int i3 = c9620zo.b;
                String strValueOf2 = String.valueOf(i3);
                int i4 = c9620zo.c;
                String strValueOf3 = String.valueOf(i4);
                if (i2 + i3 + i4 == 0 && str != null) {
                    strH = AbstractC8765wc3.h(context, R.string.settings_safety_backup_nothing_new_from, str);
                } else if (i2 + i3 + i4 == 0) {
                    strH = AbstractC8765wc3.h(context, R.string.settings_safety_backup_nothing_new, new Object[0]);
                } else {
                    strH = str != null ? AbstractC8765wc3.h(context, R.string.settings_safety_backup_restored_from, str, strValueOf, strValueOf2, strValueOf3) : AbstractC8765wc3.h(context, R.string.settings_safety_backup_restored, strValueOf, strValueOf2, strValueOf3);
                }
                interfaceC6123mk2.setValue(strH);
                AbstractC5030if3.f(this.Y, null, 0, new C0890Io(null, this.Z, this.a0, this.b0, context), 3);
            } else if (abstractC9352yo instanceof C8816wo) {
                AbstractC9301yc3.d(interfaceC6123mk3, true);
                interfaceC6123mk2.setValue(((C8816wo) abstractC9352yo).a);
            } else if (abstractC9352yo == null) {
                AbstractC9301yc3.d(interfaceC6123mk3, true);
                interfaceC6123mk2.setValue(AbstractC8765wc3.h(context, R.string.settings_safety_backup_restore_failed, new Object[0]));
            }
            return UG2.a;
        } catch (Throwable th) {
            interfaceC6123mk1.setValue(null);
            throw th;
        }
    }
}
