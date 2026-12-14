package defpackage;

import android.content.Intent;
import android.widget.Toast;
import com.getmaya.android.R;
import com.getmaya.android.tapsend.TapReceiveActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Jt2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1017Jt2 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ TapReceiveActivity Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1017Jt2(TapReceiveActivity tapReceiveActivity, int i) {
        super(0);
        this.P = i;
        this.Q = tapReceiveActivity;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00eb  */
    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        Object nu1;
        boolean z;
        Object nu2;
        Object nu3;
        switch (this.P) {
            case 0:
                return C3487cu2.m.q(this.Q);
            case 1:
                int i = TapReceiveActivity.l0;
                this.Q.l().c();
                return UG2.a;
            case 2:
                int i2 = TapReceiveActivity.l0;
                TapReceiveActivity tapReceiveActivity = this.Q;
                C3487cu2 c3487cu2L = tapReceiveActivity.l();
                AbstractC8575vu2 abstractC8575vu2 = (AbstractC8575vu2) c3487cu2L.b.getValue();
                if (abstractC8575vu2.c()) {
                    C6968pu2 c6968pu2 = abstractC8575vu2 instanceof C6968pu2 ? (C6968pu2) abstractC8575vu2 : null;
                    if ((c6968pu2 != null ? c6968pu2.d : null) == null) {
                        c3487cu2L.d(C6164mu2.a);
                    }
                }
                tapReceiveActivity.finish();
                return UG2.a;
            default:
                TapReceiveActivity tapReceiveActivity2 = this.Q;
                int i3 = TapReceiveActivity.l0;
                List list = tapReceiveActivity2.l().l;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (true ^ ((OX1) obj).c) {
                        arrayList.add(obj);
                    }
                }
                OX1 ox1 = (OX1) AbstractC6552oM.i0(list);
                Object obj2 = UG2.a;
                if (ox1 != null && !ox1.c) {
                    try {
                        tapReceiveActivity2.startActivity(new Intent("android.intent.action.VIEW").setDataAndType(ox1.a, ox1.b).addFlags(1));
                        nu3 = obj2;
                    } catch (Throwable th) {
                        nu3 = new NU1(th);
                    }
                    z = !(nu3 instanceof NU1);
                } else if (!list.isEmpty()) {
                    try {
                        tapReceiveActivity2.startActivity(new Intent("android.intent.action.VIEW_DOWNLOADS"));
                        nu1 = obj2;
                    } catch (Throwable th2) {
                        nu1 = new NU1(th2);
                    }
                    if (!(!(nu1 instanceof NU1))) {
                        if (!arrayList.isEmpty()) {
                            try {
                                OX1 ox2 = (OX1) AbstractC6552oM.I(arrayList);
                                tapReceiveActivity2.startActivity(new Intent("android.intent.action.VIEW").setDataAndType(ox2.a, ox2.b).addFlags(1));
                                nu2 = obj2;
                            } catch (Throwable th3) {
                                nu2 = new NU1(th3);
                            }
                            if (!(nu2 instanceof NU1)) {
                            }
                        }
                        z = false;
                    }
                    z = true;
                } else {
                    z = false;
                }
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (((OX1) it.next()).c) {
                            AbstractC9172y73.d("recv open app_file_not_viewed");
                            Toast.makeText(tapReceiveActivity2.getApplicationContext(), AbstractC8765wc3.h(tapReceiveActivity2.getApplicationContext(), R.string.system_tapsend_app_file_not_opened, new Object[0]), 1).show();
                        }
                    }
                    if (!z) {
                        Toast.makeText(tapReceiveActivity2.getApplicationContext(), AbstractC8765wc3.h(tapReceiveActivity2.getApplicationContext(), R.string.system_tapsend_open_failed, new Object[0]), 1).show();
                    }
                } else if (!z) {
                    Toast.makeText(tapReceiveActivity2.getApplicationContext(), AbstractC8765wc3.h(tapReceiveActivity2.getApplicationContext(), R.string.system_tapsend_open_failed, new Object[0]), 1).show();
                }
                return obj2;
        }
    }
}
