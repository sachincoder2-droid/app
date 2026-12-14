package defpackage;

import android.content.Context;
import com.getmaya.android.automation.MayaNotificationListener;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: cp1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3466cp1 implements InterfaceC3035bC2 {
    public final Context a;
    public final long b = 2000;
    public final List c = AbstractC6820pM.i("read_notifications", "set_message_alerts");

    public C3466cp1(Context context) {
        this.a = context;
    }

    public static final F8 e(UH0 uh0, G8 g8, boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        uh0.getClass();
        String strF = UH0.f(60000L, jCurrentTimeMillis);
        if (strF != null && UH0.f >= UH0.c) {
            List listSingletonList = Collections.singletonList(strF);
            g8.getClass();
            return G8.a(listSingletonList, z);
        }
        ArrayList arrayListC0 = AbstractC6552oM.c0(AbstractC6820pM.j(UH0.c(60000L, jCurrentTimeMillis)), UH0.a(60000L, jCurrentTimeMillis));
        g8.getClass();
        return G8.a(arrayListC0, z);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C3199bp1 c3199bp1;
        List listM0;
        List list;
        List listM1;
        C3466cp1 c3466cp1;
        if (interfaceC4174fU instanceof C3199bp1) {
            c3199bp1 = (C3199bp1) interfaceC4174fU;
            int i = c3199bp1.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3199bp1.V = i - Integer.MIN_VALUE;
            } else {
                c3199bp1 = new C3199bp1(this, interfaceC4174fU);
            }
        } else {
            c3199bp1 = new C3199bp1(this, interfaceC4174fU);
        }
        Object objD = c3199bp1.T;
        XU xu = XU.O;
        int i2 = c3199bp1.V;
        if (i2 == 0) {
            Gg3.i(objD);
            if (!AbstractC2894ag3.b(str, "set_message_alerts")) {
                InterfaceC0139Bi0 interfaceC0139Bi0 = MayaNotificationListener.O;
                C7324rE0.t(this.a);
                if (!C7324rE0.z(this.a)) {
                    JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Notification access OFF hai, isliye notifications nahi padh paayi (phone ki Settings → Notification access → 'Maya' ON karo).", false);
                    if (!AbstractC8011tn2.o("needs_permission")) {
                        jSONObjectR.put("_reason", "needs_permission");
                    }
                    return jSONObjectR;
                }
                String strOptString = jSONObject.optString("app");
                if (AbstractC8011tn2.o(strOptString)) {
                    C8791wi c8791wi = MayaNotificationListener.V;
                    synchronized (c8791wi) {
                        listM1 = AbstractC6552oM.m0(12, c8791wi);
                    }
                    list = listM1;
                } else {
                    C8791wi c8791wi2 = MayaNotificationListener.V;
                    synchronized (c8791wi2) {
                        try {
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : c8791wi2) {
                                if (AbstractC5868ln2.x(((C2900ai) obj).a, strOptString, true)) {
                                    arrayList.add(obj);
                                }
                            }
                            listM0 = AbstractC6552oM.m0(12, arrayList);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    list = listM0;
                }
                InterfaceC0139Bi0 interfaceC0139Bi1 = MayaNotificationListener.O;
                return AbstractC0094Ax.r("success", "message", list.isEmpty() ? "No recent notifications captured." : AbstractC6552oM.Q(list, "\n", null, null, new C2225Vk(new SimpleDateFormat("HH:mm", Locale.getDefault()), 2), 30), true);
            }
            boolean z = jSONObject.has("on") && jSONObject.optBoolean("on");
            c3199bp1.R = this;
            c3199bp1.S = jSONObject;
            c3199bp1.V = 1;
            objD = d(z, c3199bp1);
            if (objD == xu) {
                return xu;
            }
            c3466cp1 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jSONObject = c3199bp1.S;
            c3466cp1 = c3199bp1.R;
            Gg3.i(objD);
        }
        if (((F8) objD).a) {
            c3466cp1.getClass();
            boolean zOptBoolean = jSONObject.has("on") ? jSONObject.optBoolean("on") : false;
            c3466cp1.a.getApplicationContext().getSharedPreferences("maya_message_alerts", 0).edit().putBoolean("announce_whatsapp", zOptBoolean).apply();
            return AbstractC0094Ax.r("success", "message", zOptBoolean ? "Theek hai — ab har naya WhatsApp message bataungi: baat chal rahi ho to agle chhote se pause me, aur so rahi hoon to speaker pe padh ke (phone silent / do-not-disturb pe ho to chup rahungi)." : "Samajh gayi — ab se main khud se WhatsApp message ke baare me nahi bolungi. Ye yaad rakh liya hai (phone restart hone par bhi). Jab poochhoge tabhi message padh ke sunaungi.", true);
        }
        JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Setting NAHI badli: user ne message batane ya na batane ke baare me kuch nahi kaha. Is setting ya tool ka zikr mat karo - 'alert on/off kar diya' ya 'message batati rahungi' jaisa kuch nahi. User ki baat ka jawab do jaise ye tool chala hi nahi; agar usne naye ya unread message dekhne ko kaha tha to read_notifications chalao ya us app ki screen padho.", false);
        if (!AbstractC8011tn2.o("needs_input")) {
            jSONObjectR2.put("_reason", "needs_input");
        }
        return jSONObjectR2.put("_quiet", true);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("read_notifications"), C7854tC2.a("set_message_alerts"));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0066  */
    /* JADX WARN: Code duplicated, block: B:21:0x0074  */
    /* JADX WARN: Code duplicated, block: B:22:0x0077  */
    /* JADX WARN: Code duplicated, block: B:25:0x008e  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00a6 -> B:29:0x00a8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object d(boolean r24, defpackage.InterfaceC4174fU r25) {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C3466cp1.d(boolean, fU):java.lang.Object");
    }
}
