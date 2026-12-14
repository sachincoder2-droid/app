package defpackage;

import android.content.Context;
import android.net.Uri;
import androidx.core.content.FileProvider;
import com.getmaya.android.tapsend.TapSendActivity;
import java.io.File;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Cu2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0293Cu2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ List T;
    public final /* synthetic */ TapSendActivity U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0293Cu2(InterfaceC4174fU interfaceC4174fU, Context context, TapSendActivity tapSendActivity, List list) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = list;
        this.U = tapSendActivity;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0293Cu2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        List list = this.T;
        return new C0293Cu2(interfaceC4174fU, this.S, this.U, list);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        List list = this.T;
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            Context context = this.S;
            if (!zHasNext) {
                return Ki3.D(context, arrayList, (List) this.U.k0.getValue());
            }
            Uri uriD = (Uri) it.next();
            SecureRandom secureRandom = C0713Gv2.a;
            if (C0713Gv2.a(context, uriD)) {
                uriD = FileProvider.d(context, AbstractC3708dj.j(context.getPackageName(), ".fileprovider"), new File(uriD.getPath()));
            }
            arrayList.add(uriD);
        }
    }
}
