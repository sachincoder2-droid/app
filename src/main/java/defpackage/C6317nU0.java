package defpackage;

import android.content.Context;
import com.getmaya.android.MainActivity;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: nU0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6317nU0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MainActivity T;
    public final /* synthetic */ List U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6317nU0(MainActivity mainActivity, List list, String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mainActivity;
        this.U = list;
        this.V = str;
        this.W = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6317nU0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6317nU0(this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        MainActivity mainActivity = this.T;
        if (i == 0) {
            Gg3.i(obj);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C6049mU0 c6049mU0 = new C6049mU0(mainActivity, this.U, null);
            this.S = 1;
            obj = AbstractC5030if3.h(executorC8203uX, c6049mU0, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        Context applicationContext = mainActivity.getApplicationContext();
        C1381Nh.O.h("shared_audio", new C8637w8(applicationContext, (JSONObject) obj, this.V, this.W, 21));
        return UG2.a;
    }
}
