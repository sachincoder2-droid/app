package defpackage;

import android.content.Context;
import android.net.Uri;
import android.widget.Toast;
import com.getmaya.android.R;

/* JADX INFO: loaded from: classes.dex */
public final class TA1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ C5434kA1 V;
    public final /* synthetic */ Uri W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TA1(Context context, C5434kA1 c5434kA1, Uri uri, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = c5434kA1;
        this.W = uri;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((TA1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        TA1 ta1 = new TA1(this.U, this.V, this.W, interfaceC4174fU);
        ta1.T = obj;
        return ta1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Uri uri = this.W;
        XU xu = XU.O;
        int i = this.S;
        C5434kA1 c5434kA1 = this.V;
        Context context = this.U;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            return UG2.a;
        }
        Gg3.i(obj);
        try {
            context.getContentResolver().takePersistableUriPermission(uri, 1);
        } catch (Throwable unused) {
        }
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        SA1 sa1 = new SA1(c5434kA1, uri, null);
        this.S = 1;
        obj = AbstractC5030if3.h(executorC8203uX, sa1, this);
        if (obj == xu) {
            return xu;
        }
        C0104Az1 c0104Az1 = (C0104Az1) obj;
        if (c0104Az1 == null) {
            Toast.makeText(context, AbstractC8765wc3.h(context, R.string.system_pcwork_share_unreadable, new Object[0]), 0).show();
        } else {
            this.S = 2;
            if (c5434kA1.C(c0104Az1, "", this) == xu) {
                return xu;
            }
        }
        return UG2.a;
    }
}
