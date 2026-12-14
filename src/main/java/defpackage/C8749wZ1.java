package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.getmaya.android.scheduled.TaskAlarmReceiver;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.File;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: wZ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8749wZ1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ String T;
    public final /* synthetic */ C9553zZ1 U;
    public final /* synthetic */ JSONObject V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8749wZ1(String str, C9553zZ1 c9553zZ1, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = str;
        this.U = c9553zZ1;
        this.V = jSONObject;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8749wZ1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8749wZ1(this.T, this.U, this.V, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ad  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v6, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r3v16, types: [Q50] */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.List] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        String strE;
        Object objD;
        C7945tZ1 c7945tZ1;
        C5911ly1 c5911ly1;
        Object next;
        JSONObject jSONObjectR;
        ?? r4;
        String strE2;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            String str = this.T;
            int iHashCode = str.hashCode();
            C9553zZ1 c9553zZ1 = this.U;
            if (iHashCode != -240536613) {
                JSONObject jSONObject = this.V;
                if (iHashCode != 1677812269) {
                    if (iHashCode == 2141703740 && str.equals("cancel_scheduled_task")) {
                        C7945tZ1 c7945tZ2 = (C7945tZ1) c9553zZ1.d;
                        List listA = c7945tZ2.a();
                        if (listA.isEmpty()) {
                            jSONObjectR = AbstractC0094Ax.r("success", "message", "Koi kaam schedule hi nahi hai.", false);
                            if (!AbstractC8011tn2.o("nothing_to_do")) {
                                jSONObjectR.put("_reason", "nothing_to_do");
                            }
                        } else {
                            if (jSONObject.optBoolean("all", false)) {
                                c7945tZ1 = c7945tZ2;
                                r4 = listA;
                            } else {
                                String strX0 = AbstractC5868ln2.x0(AbstractC0094Ax.j("id", jSONObject), '#');
                                String strJ = AbstractC0094Ax.j("words", jSONObject);
                                if (strX0.length() > 0) {
                                    ArrayList arrayList = new ArrayList();
                                    for (Object obj2 : listA) {
                                        C7409rZ1 c7409rZ1 = (C7409rZ1) obj2;
                                        C7945tZ1 c7945tZ3 = c7945tZ2;
                                        if (AbstractC2894ag3.b(String.valueOf(c7409rZ1.a), strX0) || AbstractC8011tn2.l(String.valueOf(c7409rZ1.a), strX0, false)) {
                                            arrayList.add(obj2);
                                        }
                                        c7945tZ2 = c7945tZ3;
                                    }
                                    c7945tZ1 = c7945tZ2;
                                    r4 = arrayList;
                                } else {
                                    c7945tZ1 = c7945tZ2;
                                    int length = strJ.length();
                                    ?? arrayList2 = Q50.O;
                                    if (length > 0) {
                                        String strM = AbstractC6392nk2.m(AbstractC6392nk2.i(strJ));
                                        if (strM.length() == 0) {
                                            r4 = arrayList2;
                                        } else {
                                            ArrayList arrayList3 = new ArrayList();
                                            for (Object obj3 : listA) {
                                                Map map = AbstractC6392nk2.a;
                                                if (AbstractC5868ln2.x(AbstractC6392nk2.m(AbstractC6392nk2.i(((C7409rZ1) obj3).c)), strM, false)) {
                                                    arrayList3.add(obj3);
                                                }
                                            }
                                            if (!arrayList3.isEmpty()) {
                                                r4 = arrayList3;
                                            } else {
                                                List listD0 = AbstractC5868ln2.d0(strM, new char[]{' '}, 0, 6);
                                                ArrayList arrayList4 = new ArrayList();
                                                for (Object obj4 : listD0) {
                                                    if (((String) obj4).length() >= 3) {
                                                        arrayList4.add(obj4);
                                                    }
                                                }
                                                if (arrayList4.isEmpty()) {
                                                    r4 = arrayList2;
                                                } else {
                                                    ArrayList arrayList5 = new ArrayList();
                                                    for (Object obj5 : listA) {
                                                        Map map2 = AbstractC6392nk2.a;
                                                        String strM2 = AbstractC6392nk2.m(AbstractC6392nk2.i(((C7409rZ1) obj5).c));
                                                        if (!arrayList4.isEmpty()) {
                                                            Iterator it = arrayList4.iterator();
                                                            do {
                                                                if (it.hasNext()) {
                                                                }
                                                            } while (AbstractC5868ln2.x(strM2, (String) it.next(), false));
                                                        }
                                                        arrayList5.add(obj5);
                                                    }
                                                    r4 = arrayList5;
                                                }
                                            }
                                        }
                                    } else {
                                        boolean z = PY1.b;
                                        C5911ly1 c5911ly1B = PY1.b(C4133fJ2.b.get());
                                        if (c5911ly1B == null) {
                                            c5911ly1 = c5911ly1B;
                                        } else {
                                            long jLongValue = ((Number) c5911ly1B.O).longValue();
                                            boolean zBooleanValue = ((Boolean) c5911ly1B.P).booleanValue();
                                            if (jLongValue <= 0 || !zBooleanValue) {
                                                c5911ly1 = c5911ly1B;
                                            } else {
                                                Iterator it2 = listA.iterator();
                                                while (true) {
                                                    if (!it2.hasNext()) {
                                                        c5911ly1 = c5911ly1B;
                                                        next = null;
                                                        break;
                                                    }
                                                    next = it2.next();
                                                    c5911ly1 = c5911ly1B;
                                                    if (((C7409rZ1) next).a == jLongValue) {
                                                        break;
                                                    }
                                                    c5911ly1B = c5911ly1;
                                                }
                                                C7409rZ1 c7409rZ2 = (C7409rZ1) next;
                                                if (c7409rZ2 != null) {
                                                    arrayList2 = new ArrayList();
                                                    Iterator it3 = listA.iterator();
                                                    while (it3.hasNext()) {
                                                        Object next2 = it3.next();
                                                        C7409rZ1 c7409rZ3 = (C7409rZ1) next2;
                                                        Iterator it4 = it3;
                                                        if (c7409rZ3.a == c7409rZ2.a || B83.d(AbstractC6820pM.i(c7409rZ2, c7409rZ3))) {
                                                            arrayList2.add(next2);
                                                        }
                                                        it3 = it4;
                                                    }
                                                }
                                            }
                                        }
                                        ?? r5 = arrayList2;
                                        if (r5.isEmpty()) {
                                            jSONObjectR = AbstractC0094Ax.r("success", "message", "Kaunsa kaam hatana hai? id ya uske kuch shabd bhejo.", false);
                                            if (!AbstractC8011tn2.o("needs_input")) {
                                                jSONObjectR.put("_reason", "needs_input");
                                            }
                                        } else {
                                            File file = AbstractC3806e6.a;
                                            Long l = c5911ly1 != null ? (Long) c5911ly1.O : null;
                                            AbstractC3806e6.c("TASK cancel target=running id=" + l + " n=" + r5.size());
                                            r4 = r5;
                                        }
                                    }
                                }
                            }
                            if (r4.isEmpty()) {
                                jSONObjectR = AbstractC0094Ax.r("success", "message", "Aisa koi scheduled kaam nahi mila. list_scheduled_tasks se dekh lo.", false);
                                if (!AbstractC8011tn2.o("not_found")) {
                                    jSONObjectR.put("_reason", "not_found");
                                }
                            } else {
                                boolean zD = B83.d(r4);
                                if (r4.size() <= 1 || jSONObject.optBoolean("all", false) || zD) {
                                    for (C7409rZ1 c7409rZ4 : r4) {
                                        C7945tZ1 c7945tZ4 = c7945tZ1;
                                        c7945tZ4.h(c7409rZ4.a, C7677sZ1.R);
                                        Context context = (Context) c9553zZ1.c;
                                        long j = c7409rZ4.a;
                                        try {
                                            ((AlarmManager) context.getSystemService("alarm")).cancel(PendingIntent.getBroadcast(context, (int) (j % ((long) Reader.READ_DONE)), new Intent(context, (Class<?>) TaskAlarmReceiver.class).putExtra("scheduled_task_id", j), 201326592));
                                        } catch (Throwable unused) {
                                        }
                                        c7945tZ1 = c7945tZ4;
                                    }
                                    File file2 = AbstractC3806e6.a;
                                    AbstractC3806e6.c("TASK cancelled n=" + r4.size() + (zD ? " copies=true" : ""));
                                    if (r4.size() == 1) {
                                        String str2 = ((C7409rZ1) r4.get(0)).c;
                                        strE2 = "Hata diya: \"" + ((Object) (AbstractC8011tn2.o(str2) ? "wake-up call" : str2)) + "\". Ab ye nahi hoga.";
                                    } else if (zD) {
                                        int size = r4.size();
                                        String str3 = ((C7409rZ1) r4.get(0)).c;
                                        strE2 = "Ye kaam " + size + " baar laga hua tha, sab hata diye: \"" + ((Object) (AbstractC8011tn2.o(str3) ? "wake-up call" : str3)) + "\". Ab ye nahi hoga.";
                                    } else {
                                        strE2 = AbstractC0094Ax.e(r4.size(), " scheduled kaam hata diye.");
                                    }
                                    jSONObjectR = AbstractC0094Ax.r("success", "message", strE2, true);
                                } else {
                                    jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Ek se zyada mile: ", AbstractC6552oM.Q(r4, "; ", null, null, new C8213uZ1(c9553zZ1, System.currentTimeMillis(), ZoneId.systemDefault(), 0), 30), ". Boss se poochho kaunsa, phir id ke saath bulao."), false);
                                    if (!AbstractC8011tn2.o("ambiguous")) {
                                        jSONObjectR.put("_reason", "ambiguous");
                                    }
                                }
                            }
                        }
                        return jSONObjectR;
                    }
                } else if (str.equals("schedule_task")) {
                    this.S = 1;
                    objD = C9553zZ1.d(c9553zZ1, jSONObject, this);
                    if (objD == xu) {
                        return xu;
                    }
                }
            } else if (str.equals("list_scheduled_tasks")) {
                C5802lZ1 c5802lZ1D = AbstractC7183qh3.d((Context) c9553zZ1.c, "list_scheduled_tasks");
                long jCurrentTimeMillis = System.currentTimeMillis();
                ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
                List listA2 = ((C7945tZ1) c9553zZ1.d).a();
                String strConcat = listA2.isEmpty() ? "Koi kaam schedule nahi hai." : "Scheduled:\n".concat(AbstractC6552oM.Q(listA2, "\n", null, null, new C8213uZ1(c9553zZ1, jCurrentTimeMillis, zoneIdSystemDefault, 1), 30));
                if (c5802lZ1D.d) {
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj6 : c5802lZ1D.a) {
                        if (((UY1) obj6).d != null) {
                            arrayList6.add(obj6);
                        }
                    }
                    strE = arrayList6.isEmpty() ? null : AbstractC6079mb1.e("Iske alawa ye timed reminders hain (add_reminder), inka bhi alarm laga hai:\n", AbstractC6552oM.Q(arrayList6, "\n", null, null, new C0814Hv(c5802lZ1D.f, c5802lZ1D.g, 1), 30), "\nInhe complete_reminder hatata hai.");
                } else {
                    strE = "Reminders ki list padh nahi paayi, isliye 'koi reminder nahi hai' mat kehna.";
                }
                return AbstractC0094Ax.r("success", "message", AbstractC6552oM.Q(AbstractC0450Ei.A(new String[]{strConcat, strE, c5802lZ1D.b()}), "\n\n", null, null, null, 62), true);
            }
            return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Gg3.i(obj);
        objD = obj;
        return (JSONObject) objD;
    }
}
