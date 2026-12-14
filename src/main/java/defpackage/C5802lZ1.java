package defpackage;

import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: lZ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5802lZ1 {
    public final List a;
    public final List b;
    public final AbstractC5575kh3 c;
    public final boolean d;
    public final boolean e;
    public final long f;
    public final ZoneId g;

    public C5802lZ1(List list, List list2, AbstractC5575kh3 abstractC5575kh3, boolean z, boolean z2, long j, ZoneId zoneId) {
        this.a = list;
        this.b = list2;
        this.c = abstractC5575kh3;
        this.d = z;
        this.e = z2;
        this.f = j;
        this.g = zoneId;
    }

    public final ArrayList a() {
        ArrayList arrayListC0 = AbstractC6552oM.c0(this.b, this.a);
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListC0) {
            if (((UY1) obj).d != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00e7  */
    public final String b() {
        String strJ;
        String strE;
        ArrayList arrayListA = a();
        QY1 qy1 = QY1.a;
        AbstractC5575kh3 abstractC5575kh3 = this.c;
        if (abstractC5575kh3.equals(qy1)) {
            return "Status bar ka alarm icon: phone pe abhi koi alarm set nahi hai (na mera, na Clock app ka, na kisi aur app ka). Alarm jaisa koi icon dikhe to wo alarm nahi, kisi app ki notification ya setting ka icon hai.";
        }
        if (abstractC5575kh3.equals(QY1.b)) {
            return "Status bar ka alarm icon: phone ka agla alarm padh nahi paayi, isliye NAHI bata sakti ki wo kiska hai. Andaza mat lagao, 'mera nahi hai' bhi mat kaho.";
        }
        boolean z = abstractC5575kh3 instanceof SY1;
        long j = this.f;
        ZoneId zoneId = this.g;
        if (!z) {
            if (abstractC5575kh3 instanceof TY1) {
                Map map = AbstractC5534kZ1.a;
                return AbstractC6079mb1.e("Status bar ka alarm icon MERA hai (agla alarm ", AbstractC5534kZ1.g(((TY1) abstractC5575kh3).a, j, zoneId), "), par mere reminders aur scheduled kaam me us time ka kuch nahi mila: ye mera koi purana bacha hua alarm hai. Phone restart karne se hat jayega (restart ke baad main sirf list wale alarm dobara lagati hoon). Boss ko yahi sach batao, 'mera nahi hai' mat kehna.");
            }
            if (!(abstractC5575kh3 instanceof RY1)) {
                throw new C6288nN();
            }
            RY1 ry1 = (RY1) abstractC5575kh3;
            String str = ry1.a;
            if (str == null) {
                str = "kisi aur app (phone ne naam nahi bataya)";
            } else {
                if (!(true ^ AbstractC8011tn2.o(str))) {
                    str = null;
                }
                if (str == null) {
                    str = "kisi aur app (phone ne naam nahi bataya)";
                }
            }
            Map map2 = AbstractC5534kZ1.a;
            String strG = AbstractC5534kZ1.g(ry1.b, j, zoneId);
            String str2 = arrayListA.isEmpty() ? "Meri list me koi alarm wala kaam ya reminder nahi hai." : "Par mere apne alarm bhi lage hain (list me): wo bhi yahi icon dikhate hain, isliye wo alarm hatne ke baad bhi icon reh sakta hai.";
            StringBuilder sbN = AbstractC0094Ax.n("Status bar ka alarm icon: phone ka agla alarm (", strG, ") MERA NAHI hai, wo ", str, " ne lagaya hai. ");
            sbN.append(str2);
            return sbN.toString();
        }
        Map map3 = AbstractC5534kZ1.a;
        SY1 sy1 = (SY1) abstractC5575kh3;
        String strG2 = AbstractC5534kZ1.g(sy1.b, j, zoneId);
        UY1 uy1 = sy1.a;
        int iC = AbstractC0094Ax.C(uy1.b);
        String str3 = uy1.c;
        if (iC == 0) {
            strJ = AbstractC1258Mc0.j("mera reminder hai: \"", str3, "\"", AbstractC6111mh3.e(uy1));
        } else if (iC == 1) {
            strJ = AbstractC1258Mc0.j("mera scheduled kaam hai: \"", str3, "\"", AbstractC6111mh3.e(uy1));
        } else {
            if (iC != 2) {
                throw new C6288nN();
            }
            strJ = AbstractC6079mb1.e("mera wake-up call hai", AbstractC8011tn2.o(str3) ^ true ? AbstractC6079mb1.e(" (\"", str3, "\")") : "", AbstractC6111mh3.e(uy1));
        }
        int iC2 = AbstractC0094Ax.C(uy1.b);
        if (iC2 == 0) {
            strE = "Boss se poochh ke complete_reminder se hatao";
        } else {
            if (iC2 != 1 && iC2 != 2) {
                throw new C6288nN();
            }
            strE = AbstractC6079mb1.e("Boss se poochh ke cancel_scheduled_task (id ", AbstractC5868ln2.U(String.valueOf(uy1.a % 10000), 4, '0'), ") se hatao");
        }
        return NK.h(AbstractC0094Ax.n("Status bar ka alarm icon MERA hai: phone ka agla alarm ", strG2, " pe hai, aur wo ", strJ, ". Boss ne hi ye kaha tha; jab tak ye laga hai, icon dikhega. Hatana ho to "), strE, ", phir icon chala jayega (agar koi aur alarm na laga ho). Boss ko seedha sach batao, 'mera koi alarm nahi hai' kabhi mat kehna.");
    }

    public final String c() {
        if (!this.e) {
            return "Scheduled kaam ki list padh nahi paayi, isliye 'koi kaam schedule nahi hai' mat kehna.";
        }
        List list = this.b;
        if (list.isEmpty()) {
            return null;
        }
        return AbstractC6079mb1.e("Iske alawa ye kaam main khud time pe karti hoon (schedule_task), aur inka bhi alarm laga hai:\n", AbstractC6552oM.Q(list, "\n", null, null, new C0814Hv(this.f, this.g, 2), 30), "\nInhe cancel_scheduled_task hatata hai (id ke saath), complete_reminder nahi.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5802lZ1)) {
            return false;
        }
        C5802lZ1 c5802lZ1 = (C5802lZ1) obj;
        return AbstractC2894ag3.b(this.a, c5802lZ1.a) && AbstractC2894ag3.b(this.b, c5802lZ1.b) && AbstractC2894ag3.b(this.c, c5802lZ1.c) && this.d == c5802lZ1.d && this.e == c5802lZ1.e && this.f == c5802lZ1.f && AbstractC2894ag3.b(this.g, c5802lZ1.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + PU1.b(this.f, AbstractC7055qD2.i(AbstractC7055qD2.i((this.c.hashCode() + AbstractC9355yo2.e(this.b, this.a.hashCode() * 31, 31)) * 31, 31, this.d), 31, this.e), 31);
    }

    public final String toString() {
        return "Snapshot(reminders=" + this.a + ", tasks=" + this.b + ", owner=" + this.c + ", remindersReadable=" + this.d + ", tasksReadable=" + this.e + ", now=" + this.f + ", zone=" + this.g + ")";
    }
}
