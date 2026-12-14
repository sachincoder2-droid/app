package defpackage;

import android.database.Cursor;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class HZ {
    public static final /* synthetic */ int a = 0;

    static {
        Ki3.U("DiagnosticsWrkr");
    }

    public static final void a(C7131qW2 c7131qW2, AW2 aw2, C6956pr2 c6956pr2, ArrayList arrayList) {
        String str;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C9006xW2 c9006xW2 = (C9006xW2) it.next();
            C6420nr2 c6420nr2E = c6956pr2.e(Mg3.d(c9006xW2));
            Integer numValueOf = c6420nr2E != null ? Integer.valueOf(c6420nr2E.c) : null;
            c7131qW2.getClass();
            DW1 dw1G = DW1.g(1, "SELECT name FROM workname WHERE work_spec_id=?");
            String str2 = c9006xW2.a;
            if (str2 == null) {
                dw1G.A(1);
            } else {
                dw1G.q(1, str2);
            }
            WorkDatabase workDatabase = (WorkDatabase) c7131qW2.P;
            workDatabase.b();
            Cursor cursorN = workDatabase.n(dw1G, null);
            try {
                ArrayList arrayList2 = new ArrayList(cursorN.getCount());
                while (cursorN.moveToNext()) {
                    arrayList2.add(cursorN.isNull(0) ? null : cursorN.getString(0));
                }
                cursorN.close();
                dw1G.m();
                String strQ = AbstractC6552oM.Q(arrayList2, ",", null, null, null, 62);
                String strQ2 = AbstractC6552oM.Q(aw2.k(str2), ",", null, null, null, 62);
                StringBuilder sbB = AbstractC2868ab2.b("\n", str2, "\t ");
                sbB.append(c9006xW2.c);
                sbB.append("\t ");
                sbB.append(numValueOf);
                sbB.append("\t ");
                switch (c9006xW2.b) {
                    case 1:
                        str = "ENQUEUED";
                        break;
                    case 2:
                        str = "RUNNING";
                        break;
                    case 3:
                        str = "SUCCEEDED";
                        break;
                    case 4:
                        str = "FAILED";
                        break;
                    case 5:
                        str = "BLOCKED";
                        break;
                    case 6:
                        str = "CANCELLED";
                        break;
                    default:
                        throw null;
                }
                sbB.append(str);
                sbB.append("\t ");
                sbB.append(strQ);
                sbB.append("\t ");
                sbB.append(strQ2);
                sbB.append('\t');
            } catch (Throwable th) {
                cursorN.close();
                dw1G.m();
                throw th;
            }
        }
    }
}
