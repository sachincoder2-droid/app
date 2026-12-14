package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class FW1 {
    public final String a;
    public final String b;
    public final List c;
    public final String d;
    public final String e;
    public final int f;
    public final List g;
    public final GW1 h;
    public final String i;
    public final String j;
    public final boolean k;
    public final Set l;
    public final Integer m;
    public final int n;
    public final CW1 o;
    public final String p;
    public final Set q;
    public final String r;
    public final String s;
    public final boolean t;
    public final Map u;
    public final Integer v;
    public final String w;
    public final Set x;
    public final C5438kB1 y;

    public FW1(String str, String str2, List list, String str3, String str4, int i, List list2, GW1 gw1, String str5, String str6, boolean z, Set set, Integer num, int i2, CW1 cw1, String str7, Set set2, String str8, String str9, boolean z2, Map map, Integer num2, String str10, Set set3, C5438kB1 c5438kB1) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = str3;
        this.e = str4;
        this.f = i;
        this.g = list2;
        this.h = gw1;
        this.i = str5;
        this.j = str6;
        this.k = z;
        this.l = set;
        this.m = num;
        this.n = i2;
        this.o = cw1;
        this.p = str7;
        this.q = set2;
        this.r = str8;
        this.s = str9;
        this.t = z2;
        this.u = map;
        this.v = num2;
        this.w = str10;
        this.x = set3;
        this.y = c5438kB1;
    }

    public static FW1 a(FW1 fw1, String str, int i, ArrayList arrayList, GW1 gw1, String str2, boolean z, Set set, Integer num, int i2, CW1 cw1, Map map, LinkedHashSet linkedHashSet, C5438kB1 c5438kB1, int i3) {
        String str3 = fw1.a;
        String str4 = fw1.b;
        List list = fw1.c;
        String str5 = fw1.d;
        String str6 = (i3 & 16) != 0 ? fw1.e : str;
        int i4 = (i3 & 32) != 0 ? fw1.f : i;
        List list2 = (i3 & 64) != 0 ? fw1.g : arrayList;
        GW1 gw2 = (i3 & 128) != 0 ? fw1.h : gw1;
        String str7 = fw1.i;
        String str8 = (i3 & 512) != 0 ? fw1.j : str2;
        boolean z2 = (i3 & 1024) != 0 ? fw1.k : z;
        Set set2 = (i3 & 2048) != 0 ? fw1.l : set;
        Integer num2 = (i3 & 4096) != 0 ? fw1.m : num;
        int i5 = (i3 & 8192) != 0 ? fw1.n : i2;
        CW1 cw2 = (i3 & 16384) != 0 ? fw1.o : cw1;
        String str9 = (i3 & 32768) != 0 ? fw1.p : null;
        Set set3 = fw1.q;
        String str10 = fw1.r;
        String str11 = fw1.s;
        boolean z3 = fw1.t;
        Map map2 = (i3 & 1048576) != 0 ? fw1.u : map;
        Integer num3 = fw1.v;
        String str12 = fw1.w;
        Set set4 = (i3 & 8388608) != 0 ? fw1.x : linkedHashSet;
        C5438kB1 c5438kB2 = (i3 & 16777216) != 0 ? fw1.y : c5438kB1;
        fw1.getClass();
        return new FW1(str3, str4, list, str5, str6, i4, list2, gw2, str7, str8, z2, set2, num2, i5, cw2, str9, set3, str10, str11, z3, map2, num3, str12, set4, c5438kB2);
    }

    public final boolean b() {
        if (this.c.size() <= 2) {
            Integer num = this.v;
            if ((num != null ? num.intValue() : 0) <= 2) {
                return false;
            }
        }
        return true;
    }

    public final boolean c() {
        Object nu1;
        try {
            nu1 = Boolean.valueOf(new JSONObject(this.d).optBoolean("random", false));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue();
    }

    public final boolean d() {
        Object nu1;
        try {
            nu1 = Boolean.valueOf(new JSONObject(this.d).optBoolean("rated", false));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return ((Boolean) nu1).booleanValue();
    }

    public final boolean e(String str) {
        String strJ = j(str);
        return strJ != null && this.x.contains(strJ);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FW1)) {
            return false;
        }
        FW1 fw1 = (FW1) obj;
        return AbstractC2894ag3.b(this.a, fw1.a) && AbstractC2894ag3.b(this.b, fw1.b) && AbstractC2894ag3.b(this.c, fw1.c) && AbstractC2894ag3.b(this.d, fw1.d) && AbstractC2894ag3.b(this.e, fw1.e) && this.f == fw1.f && AbstractC2894ag3.b(this.g, fw1.g) && this.h == fw1.h && AbstractC2894ag3.b(this.i, fw1.i) && AbstractC2894ag3.b(this.j, fw1.j) && this.k == fw1.k && AbstractC2894ag3.b(this.l, fw1.l) && AbstractC2894ag3.b(this.m, fw1.m) && this.n == fw1.n && AbstractC2894ag3.b(this.o, fw1.o) && AbstractC2894ag3.b(this.p, fw1.p) && AbstractC2894ag3.b(this.q, fw1.q) && AbstractC2894ag3.b(this.r, fw1.r) && AbstractC2894ag3.b(this.s, fw1.s) && this.t == fw1.t && AbstractC2894ag3.b(this.u, fw1.u) && AbstractC2894ag3.b(this.v, fw1.v) && AbstractC2894ag3.b(this.w, fw1.w) && AbstractC2894ag3.b(this.x, fw1.x) && AbstractC2894ag3.b(this.y, fw1.y);
    }

    public final boolean f(String str) {
        GW1 gw1 = GW1.PLAYING;
        GW1 gw2 = this.h;
        return (gw2 == gw1 || gw2 == GW1.LOBBY) && !e(str);
    }

    public final C8201uW1 g(String str) {
        Object next;
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (!AbstractC2894ag3.b(((C8201uW1) next).a, str)) {
                return (C8201uW1) next;
            }
        }
        next = null;
        return (C8201uW1) next;
    }

    public final ArrayList h(String str) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.c) {
            if (!AbstractC2894ag3.b(((C8201uW1) obj).a, str)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final int hashCode() {
        int iHashCode = (this.h.hashCode() + AbstractC9355yo2.e(this.g, AbstractC0707Gu0.q(this.f, AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.e(this.c, AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31), this.d, 31), this.e, 31), 31), 31)) * 31;
        String str = this.i;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.j;
        int iHashCode3 = (this.l.hashCode() + AbstractC7055qD2.i((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.k)) * 31;
        Integer num = this.m;
        int iJ = AbstractC0707Gu0.j(this.n, (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31, 31);
        CW1 cw1 = this.o;
        int iHashCode4 = (iJ + (cw1 == null ? 0 : cw1.hashCode())) * 31;
        String str3 = this.p;
        int iHashCode5 = (this.q.hashCode() + ((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31;
        String str4 = this.r;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.s;
        int iHashCode7 = (this.u.hashCode() + AbstractC7055qD2.i((iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.t)) * 31;
        Integer num2 = this.v;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str6 = this.w;
        int iHashCode9 = (this.x.hashCode() + ((iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31)) * 31;
        C5438kB1 c5438kB1 = this.y;
        return iHashCode9 + (c5438kB1 != null ? c5438kB1.hashCode() : 0);
    }

    public final Integer i(String str) {
        int i;
        C5438kB1 c5438kB1 = this.y;
        if (c5438kB1 != null && str != null) {
            if (this.h == GW1.PLAYING) {
                if (c5438kB1.a == this.f + 1 && AbstractC2894ag3.b(c5438kB1.b, str) && 1 <= (i = c5438kB1.c) && i < 7) {
                    return Integer.valueOf(i);
                }
            }
        }
        return null;
    }

    public final String j(String str) {
        Object next;
        Iterator it = this.c.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC2894ag3.b(((C8201uW1) next).a, str));
        C8201uW1 c8201uW1 = (C8201uW1) next;
        if (c8201uW1 != null) {
            return c8201uW1.c;
        }
        return null;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("RoomSnapshot(room=");
        sb.append(this.a);
        sb.append(", game=");
        sb.append(this.b);
        sb.append(", players=");
        sb.append(this.c);
        sb.append(", optionsJson=");
        sb.append(this.d);
        sb.append(", turn=");
        sb.append(this.e);
        sb.append(", seq=");
        sb.append(this.f);
        sb.append(", moves=");
        sb.append(this.g);
        sb.append(", status=");
        sb.append(this.h);
        sb.append(", result=");
        sb.append(this.i);
        sb.append(", reason=");
        sb.append(this.j);
        sb.append(", chatOpen=");
        sb.append(this.k);
        sb.append(", away=");
        sb.append(this.l);
        sb.append(", lastRoll=");
        sb.append(this.m);
        sb.append(", chatAsk=");
        int i = this.n;
        if (i == 1) {
            str = "NONE";
        } else if (i == 2) {
            str = "ASKED_BY_ME";
        } else if (i != 3) {
            str = i != 4 ? "null" : "DECLINED";
        } else {
            str = "ASKED_BY_THEM";
        }
        sb.append(str);
        sb.append(", outcome=");
        sb.append(this.o);
        sb.append(", drawOffer=");
        sb.append(this.p);
        sb.append(", rematch=");
        sb.append(this.q);
        sb.append(", nextRoom=");
        sb.append(this.r);
        sb.append(", chatRequestSeat=");
        sb.append(this.s);
        sb.append(", awayFromServer=");
        sb.append(this.t);
        sb.append(", claimableAt=");
        sb.append(this.u);
        sb.append(", size=");
        sb.append(this.v);
        sb.append(", host=");
        sb.append(this.w);
        sb.append(", left=");
        sb.append(this.x);
        sb.append(", pendingRoll=");
        sb.append(this.y);
        sb.append(")");
        return sb.toString();
    }
}
