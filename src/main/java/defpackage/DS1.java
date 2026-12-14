package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.getmaya.android.core.ReminderReceiver;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class DS1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;
    public final /* synthetic */ C4994iY T;
    public final /* synthetic */ JSONObject U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DS1(String str, C4994iY c4994iY, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = str;
        this.T = c4994iY;
        this.U = jSONObject;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((DS1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new DS1(this.S, this.T, this.U, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0230  */
    /* JADX WARN: Code duplicated, block: B:113:0x023a  */
    /* JADX WARN: Code duplicated, block: B:223:0x01fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x0246 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:? A[LOOP:4: B:111:0x0234->B:225:?, LOOP_END, SYNTHETIC] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        Object bs1;
        boolean z;
        List list;
        Iterator it;
        Object c9257yS1;
        C9525zS1 c9525zS1;
        String strA;
        int i;
        boolean z2;
        long j;
        C8453vS1 c8453vS1;
        long j2;
        String str;
        C8453vS1 c8453vS1A;
        String strConcat;
        Gg3.i(obj);
        String str2 = this.S;
        int iHashCode = str2.hashCode();
        if (iHashCode != -222344224) {
            if (iHashCode != 1725013584) {
                if (iHashCode == 2060980408 && str2.equals("complete_reminder")) {
                    C4994iY c4994iY = this.T;
                    String strOptString = this.U.optString("text");
                    c4994iY.getClass();
                    if (AbstractC8011tn2.o(strOptString)) {
                        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Kaunsa reminder band karun? Kuch band NAHI kiya. Pehle list_reminders se dekho, phir us reminder ka ek word complete_reminder me bhejo.", false);
                        if (AbstractC8011tn2.o("needs_input")) {
                            return jSONObjectR;
                        }
                        jSONObjectR.put("_reason", "needs_input");
                        return jSONObjectR;
                    }
                    MH1 mh1 = (MH1) c4994iY.d;
                    synchronized (mh1.c) {
                        if (!AbstractC8011tn2.o(strOptString)) {
                            List listF = mh1.f();
                            Iterator it2 = listF.iterator();
                            int i2 = 0;
                            while (true) {
                                if (!it2.hasNext()) {
                                    i2 = -1;
                                    break;
                                }
                                C8453vS1 c8453vS2 = (C8453vS1) it2.next();
                                if (!c8453vS2.d && AbstractC5868ln2.x(c8453vS2.b, AbstractC5868ln2.s0(strOptString).toString(), true)) {
                                    break;
                                }
                                i2++;
                            }
                            if (i2 >= 0) {
                                c8453vS1A = C8453vS1.a((C8453vS1) listF.get(i2), 0L, 0L, true, 23);
                                listF.set(i2, c8453vS1A);
                                mh1.j(listF);
                            }
                        }
                        c8453vS1A = null;
                    }
                    if (c8453vS1A != null && c8453vS1A.c > 0) {
                        Context context = (Context) c4994iY.c;
                        long j3 = c8453vS1A.a;
                        try {
                            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
                            Intent intent = new Intent(context, (Class<?>) ReminderReceiver.class);
                            intent.putExtra("reminder_text", "");
                            intent.putExtra("reminder_id", j3);
                            intent.putExtra("reminder_repeat_minutes", 0L);
                            alarmManager.cancel(PendingIntent.getBroadcast(context, (int) (j3 % ((long) Reader.READ_DONE)), intent, 201326592));
                        } catch (Throwable unused) {
                        }
                    }
                    if (c8453vS1A != null) {
                        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Done mark kar diya: \"", c8453vS1A.b, "\" ✅"), true);
                    }
                    String strC = AbstractC7183qh3.d((Context) c4994iY.c, "complete_reminder").c();
                    if (strC == null || (strConcat = "\n\n".concat(strC)) == null) {
                        strConcat = "";
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("\"", strOptString, "\" jaisa koi pending reminder nahi mila.", strConcat), false);
                }
            } else if (str2.equals("add_reminder")) {
                C4994iY c4994iY2 = this.T;
                String string = this.U.getString("text");
                double dOptDouble = this.U.optDouble("in_minutes", 0.0d);
                String strOptString2 = this.U.optString("repeat", "");
                c4994iY2.getClass();
                AbstractC6647oh3 abstractC6647oh3D = AbstractC5534kZ1.d(strOptString2);
                if (abstractC6647oh3D instanceof C3661dZ1) {
                    bs1 = new AS1(((C3661dZ1) abstractC6647oh3D).a);
                } else if (abstractC6647oh3D instanceof C4196fZ1) {
                    bs1 = new AS1(((C4196fZ1) abstractC6647oh3D).a);
                } else if (abstractC6647oh3D.equals(C3928eZ1.a)) {
                    bs1 = new AS1(0L);
                } else {
                    if (!(abstractC6647oh3D instanceof C4464gZ1)) {
                        throw new C6288nN();
                    }
                    bs1 = new BS1(((C4464gZ1) abstractC6647oh3D).a);
                }
                if (!(bs1 instanceof AS1)) {
                    if (!(bs1 instanceof BS1)) {
                        throw new C6288nN();
                    }
                    JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Repeat '", AbstractC5868ln2.p0(160, ((BS1) bs1).a), "' samajh nahi aaya, isliye reminder set NAHI kiya. repeat me sirf kitni der me dobara bhejo ('daily', 'hourly', 'weekly' ya minutes, jaise 120); din ka time in_minutes me jata hai. Ek baar ka reminder ho to repeat chhod do. Phir add_reminder dobara bulao."), false);
                    if (AbstractC8011tn2.o("needs_input")) {
                        return jSONObjectR2;
                    }
                    jSONObjectR2.put("_reason", "needs_input");
                    return jSONObjectR2;
                }
                long j4 = ((AS1) bs1).a;
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strD = UH0.d(UH0.a, 0L, 3);
                ArrayList arrayListB = UH0.b(3, 0L);
                long jRound = (Double.isNaN(dOptDouble) || Double.isInfinite(dOptDouble) || dOptDouble <= 0.0d) ? 0L : Math.round(dOptDouble * 60.0d);
                if (jRound > 0) {
                    c9257yS1 = new C9257yS1((jRound * 1000) + jCurrentTimeMillis);
                } else {
                    List list2 = AbstractC8721wS1.a;
                    String string2 = strD != null ? AbstractC5868ln2.s0(strD.toLowerCase(Locale.ROOT)).toString() : null;
                    if (string2 == null) {
                        string2 = "";
                    }
                    if (string2.length() == 0) {
                        z = false;
                    } else {
                        List list3 = AbstractC8721wS1.a;
                        if ((list3 instanceof Collection) && list3.isEmpty()) {
                            list = AbstractC8721wS1.b;
                            if (list instanceof Collection) {
                                it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (AbstractC5868ln2.x(string2, (String) it.next(), false)) {
                                            z = true;
                                        }
                                    }
                                }
                            } else {
                                it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (AbstractC5868ln2.x(string2, (String) it.next(), false)) {
                                            z = true;
                                        }
                                    }
                                }
                            }
                            z = false;
                        } else {
                            Iterator it3 = list3.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    list = AbstractC8721wS1.b;
                                    if ((list instanceof Collection) || !list.isEmpty()) {
                                        it = list.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                if (AbstractC5868ln2.x(string2, (String) it.next(), false)) {
                                                }
                                            }
                                        }
                                    }
                                    z = false;
                                } else if (AbstractC5868ln2.x(string2, (String) it3.next(), false)) {
                                }
                                z = true;
                            }
                        }
                    }
                    ArrayList arrayListC0 = AbstractC6552oM.c0(new C6333nY0(arrayListB), Collections.singletonList(strD));
                    if (j4 > 0) {
                        if (!z || (strA = AbstractC9339yk2.a(arrayListC0, true)) == null) {
                            c9257yS1 = new C9257yS1((60000 * j4) + jCurrentTimeMillis);
                        } else {
                            c9525zS1 = new C9525zS1(strA);
                            c9257yS1 = c9525zS1;
                        }
                    } else if (z) {
                        String strA2 = AbstractC9339yk2.a(arrayListC0, false);
                        if (strA2 != null) {
                            c9525zS1 = new C9525zS1(strA2);
                            c9257yS1 = c9525zS1;
                        } else {
                            c9257yS1 = C8989xS1.a;
                        }
                    } else {
                        c9257yS1 = C8989xS1.b;
                    }
                }
                if (c9257yS1 instanceof C9257yS1) {
                    j = ((C9257yS1) c9257yS1).a;
                } else {
                    if (!c9257yS1.equals(C8989xS1.b)) {
                        if (!(c9257yS1 instanceof C9525zS1)) {
                            if (c9257yS1.equals(C8989xS1.a)) {
                                return AbstractC0094Ax.r("success", "message", "Reminder abhi set NAHI hua — time nahi mila. Boss se poochho kab yaad dilana hai (jaise '10 minute baad' ya 'shaam 6 baje'), phir in_minutes ke saath dobara add_reminder bulao.", false);
                            }
                            throw new C6288nN();
                        }
                        AbstractC3806e6.c("REMINDER no in_minutes, time in his words: told the model");
                        String strE = NK.e(jCurrentTimeMillis, new SimpleDateFormat("HH:mm, EEE dd MMM", Locale.ENGLISH));
                        String str3 = ((C9525zS1) c9257yS1).a;
                        if (j4 > 0) {
                            i = 160;
                            z2 = true;
                        } else {
                            i = 160;
                            z2 = false;
                        }
                        JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", NK.h(AbstractC0094Ax.n("Reminder abhi set NAHI hua: in_minutes nahi aaya, par user ne time bola tha: \"", AbstractC0094Ax.g(str3, i), "\". Abhi ka time ", strE, " hai. Isi se in_minutes khud nikaalo"), z2 ? " (pehli baar tak ke minute; repeat wahi rehne do)" : "", " aur add_reminder turant dobara bulao. User se time dobara MAT poochho; sirf tab poochho jab ye time is reminder ka na lage."), false);
                        if (AbstractC8011tn2.o("needs_input")) {
                            return jSONObjectR3;
                        }
                        jSONObjectR3.put("_reason", "needs_input");
                        return jSONObjectR3;
                    }
                    j = 0;
                }
                MH1 mh2 = (MH1) c4994iY2.d;
                synchronized (mh2.c) {
                    try {
                        List listF2 = mh2.f();
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        HashSet hashSet = new HashSet();
                        Iterator it4 = listF2.iterator();
                        while (it4.hasNext()) {
                            hashSet.add(Long.valueOf(((C8453vS1) it4.next()).a));
                            jCurrentTimeMillis = jCurrentTimeMillis;
                        }
                        j2 = jCurrentTimeMillis;
                        while (hashSet.contains(Long.valueOf(jCurrentTimeMillis2))) {
                            jCurrentTimeMillis2++;
                        }
                        c8453vS1 = new C8453vS1(jCurrentTimeMillis2, AbstractC5868ln2.s0(string).toString(), j, false, j4);
                        listF2.add(c8453vS1);
                        while (listF2.size() > 300) {
                            listF2.remove(0);
                        }
                        mh2.j(listF2);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (j <= 0) {
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Note save kar liya: \"", string, "\" 📝"), true);
                }
                AbstractC7981tg3.o((Context) c4994iY2.c, c8453vS1, j);
                long j5 = j - j2;
                if (j5 > 72000000) {
                    str = "dd MMM, hh:mm a";
                } else {
                    str = j5 < 120000 ? "hh:mm:ss a" : "hh:mm a";
                }
                return AbstractC0094Ax.r("success", "message", NK.h(AbstractC0094Ax.n("Yaad rakhungi: \"", string, "\" — ", NK.e(j, new SimpleDateFormat(str, Locale.getDefault())), " pe yaad dila dungi"), j4 <= 0 ? "" : AbstractC6079mb1.e(" (", AbstractC5534kZ1.e(j4), ")"), " ⏰"), true);
            }
        } else if (str2.equals("list_reminders")) {
            C4994iY c4994iY3 = this.T;
            List listH = ((MH1) c4994iY3.d).h();
            String strConcat2 = listH.isEmpty() ? "Koi pending reminder nahi hai 💕" : "Pending reminders:\n".concat(AbstractC6552oM.Q(listH, "\n", null, null, new C2225Vk(new SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault()), 4), 30));
            C5802lZ1 c5802lZ1D = AbstractC7183qh3.d((Context) c4994iY3.c, "list_reminders");
            return AbstractC0094Ax.r("success", "message", AbstractC6552oM.Q(AbstractC0450Ei.A(new String[]{strConcat2, c5802lZ1D.c(), c5802lZ1D.b()}), "\n\n", null, null, null, 62), true);
        }
        return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Unknown tool: ", this.S), false);
    }
}
