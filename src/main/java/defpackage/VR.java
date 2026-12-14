package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class VR extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ FC0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VR() {
        super(1);
        this.P = 0;
        this.Q = FC0.Q;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004d  */
    /* JADX WARN: Code duplicated, block: B:21:0x0057  */
    /* JADX WARN: Code duplicated, block: B:29:0x0074  */
    /* JADX WARN: Code duplicated, block: B:34:0x0085  */
    /* JADX WARN: Code duplicated, block: B:38:0x008e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0098  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:63:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0051 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:? A[LOOP:2: B:27:0x006e->B:70:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:? A[LOOP:4: B:47:0x00af->B:78:?, LOOP_END, SYNTHETIC] */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        List list;
        Iterator it;
        Iterator it2;
        String str;
        List list2;
        Iterator it3;
        switch (this.P) {
            case 0:
                return Boolean.valueOf(AbstractC2894ag3.b(((UR) obj).d, this.Q.a()));
            default:
                ArrayList<String> arrayListH = AbstractC0974Jj.h((String) obj);
                boolean z = true;
                ArrayList arrayListU0 = AbstractC6552oM.u0(arrayListH, 2, 1, false);
                boolean zIsEmpty = arrayListU0.isEmpty();
                FC0 fc0 = this.Q;
                if (zIsEmpty) {
                    if (!arrayListH.isEmpty()) {
                        it2 = arrayListH.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                str = (String) it2.next();
                                list2 = AbstractC0974Jj.c;
                                if ((list2 instanceof Collection) || !list2.isEmpty()) {
                                    it3 = list2.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            continue;
                                        } else if (AbstractC8011tn2.u(str, (String) it3.next(), false)) {
                                            if (fc0 != FC0.Q) {
                                                z = false;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (!arrayListH.isEmpty()) {
                        for (String str2 : arrayListH) {
                            list = AbstractC0974Jj.d;
                            if ((list instanceof Collection) || !list.isEmpty()) {
                                it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        continue;
                                    } else if (AbstractC8011tn2.u(str2, (String) it.next(), false)) {
                                        if (fc0 == FC0.O) {
                                            z = false;
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    Iterator it4 = arrayListU0.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            List list3 = (List) it4.next();
                            if (!AbstractC2894ag3.b(list3.get(0), "heavy") || !AbstractC8011tn2.u((String) list3.get(1), "breath", false)) {
                            }
                        } else {
                            if (!arrayListH.isEmpty()) {
                                it2 = arrayListH.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        str = (String) it2.next();
                                        list2 = AbstractC0974Jj.c;
                                        if (list2 instanceof Collection) {
                                        }
                                        it3 = list2.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                continue;
                                            } else if (AbstractC8011tn2.u(str, (String) it3.next(), false)) {
                                            }
                                        }
                                    }
                                }
                            }
                            if (!arrayListH.isEmpty()) {
                                while (r8.hasNext()) {
                                    list = AbstractC0974Jj.d;
                                    if (list instanceof Collection) {
                                    }
                                    it = list.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            continue;
                                        } else if (AbstractC8011tn2.u(str2, (String) it.next(), false)) {
                                            if (fc0 == FC0.O) {
                                                z = false;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (fc0 != FC0.Q) {
                            z = false;
                        }
                    }
                }
                return Boolean.valueOf(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VR(FC0 fc0) {
        super(1);
        this.P = 1;
        this.Q = fc0;
    }
}
