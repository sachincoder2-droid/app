package defpackage;

import android.content.ContentUris;
import android.provider.MediaStore;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: xy0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9125xy0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5646kz0 S;
    public final /* synthetic */ AbstractC4644hD1 T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9125xy0(C5646kz0 c5646kz0, AbstractC4644hD1 abstractC4644hD1, int i, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5646kz0;
        this.T = abstractC4644hD1;
        this.U = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9125xy0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9125xy0(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws InterruptedException {
        Object c7250qy0;
        C6178my0 c6178my0A;
        C9036xd1 c9036xd1E;
        C1404Nm2 c1404Nm2B;
        Object nu1;
        List listQ0;
        C9036xd1 c9036xd1E2;
        Gg3.i(obj);
        C5646kz0 c5646kz0 = this.S;
        AbstractC4644hD1 abstractC4644hD1 = this.T;
        int i = this.U;
        c5646kz0.getClass();
        if (abstractC4644hD1 instanceof C4376gD1) {
            return new C7250qy0(AbstractC6079mb1.e("'", ((C4376gD1) abstractC4644hD1).e, "' Termux ke private folder me hai — wahan ki file main khol nahi sakti. Pehle termux_run se use /sdcard/Pictures/ me copy karo (cp), phir usi naye path ke saath edit_photo dobara chalao. Abhi edit NAHI hua."), "needs_input");
        }
        if (abstractC4644hD1 instanceof C3305cD1) {
            C3305cD1 c3305cD1 = (C3305cD1) abstractC4644hD1;
            C9036xd1 c9036xd1E3 = c5646kz0.c.e(c3305cD1.e);
            if (c9036xd1E3 == null) {
                return new C7250qy0(AbstractC6079mb1.e("'", c3305cD1.e, "' pe koi photo nahi mili — path galat hai, ya wo file gallery ko dikh nahi rahi. Sahi path do, ya find_files se photo ka naam dekh lo."), "not_found");
            }
            c7250qy0 = new C7517ry0(c9036xd1E3);
        } else {
            Object obj2 = null;
            Object obj3 = null;
            if (abstractC4644hD1 instanceof C3840eD1) {
                String str = ((C3840eD1) abstractC4644hD1).e;
                List listB = c5646kz0.c.b(str, EnumC8768wd1.O, i);
                C9036xd1 c9036xd1 = (C9036xd1) AbstractC6552oM.L(i - 1, listB);
                if (c9036xd1 != null) {
                    return new C7517ry0(c9036xd1);
                }
                if (true ^ listB.isEmpty()) {
                    return new C7250qy0(AbstractC3708dj.l(AbstractC1329Mu.l("'", listB.size(), str, "' jaisi sirf ", " photo mili — number "), i, " wali nahi hai."), "not_found");
                }
                List listO = AbstractC0094Ax.o("\\W+", 0, str.toLowerCase(Locale.ROOT));
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : listO) {
                    if (((String) obj4).length() > 2) {
                        arrayList.add(obj4);
                    }
                }
                synchronized (C6446ny0.a) {
                    listQ0 = AbstractC6552oM.q0(C6446ny0.b);
                }
                loop1: for (Object obj5 : listQ0) {
                    C6178my0 c6178my0 = (C6178my0) obj5;
                    if (!arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            if (AbstractC5868ln2.x(c6178my0.b.toLowerCase(Locale.ROOT), (String) it.next(), false)) {
                                obj2 = obj5;
                                break loop1;
                            }
                        }
                    }
                }
                C6178my0 c6178my1 = (C6178my0) obj2;
                if (c6178my1 == null || (c9036xd1E2 = c5646kz0.c.e(c6178my1.a)) == null) {
                    return new C7250qy0(AbstractC6079mb1.e("'", str, "' naam ki koi photo gallery me nahi mili. Kisi ki photo chahiye to person me unka naam do (apni ke liye 'me'), ya find_files se sahi naam dekh lo."), "not_found");
                }
                c7250qy0 = new C7517ry0(c9036xd1E2);
            } else if (abstractC4644hD1 instanceof C4108fD1) {
                String str2 = ((C4108fD1) abstractC4644hD1).e;
                C9561zb0 c9561zb0 = C9561zb0.a;
                C9561zb0.e(c5646kz0.a);
                List list = C9561zb0.j;
                if (list.isEmpty()) {
                    return new C7250qy0("Koi chehra save nahi hai, isliye photo chehre se nahi dhoondh sakti. User pehle 'mera chehra save karo' bole (enroll_face) — ya photo ka naam ya path de.", "needs_input");
                }
                if (AbstractC8011tn2.o(str2)) {
                    for (Object obj6 : list) {
                        if (AbstractC2894ag3.b(((C1404Nm2) obj6).c, "boss")) {
                            obj3 = obj6;
                            break;
                        }
                    }
                    c1404Nm2B = (C1404Nm2) obj3;
                } else {
                    c1404Nm2B = C9561zb0.b(str2);
                }
                if (c1404Nm2B == null) {
                    c7250qy0 = new C7250qy0(AbstractC7055qD2.k(AbstractC8011tn2.o(str2) ? "Owner ka apna chehra saved nahi hai" : AbstractC6079mb1.e("'", str2, "' naam se koi chehra saved nahi hai"), ", isliye unki photo chehre se nahi dhoondh sakti. Saved: ", AbstractC6552oM.Q(list, null, null, null, C0283Cs0.b0, 31), "."), "not_found");
                } else {
                    Iterator it2 = AbstractC2983b13.e(c5646kz0.a, c1404Nm2B.a).iterator();
                    int i2 = 0;
                    while (it2.hasNext()) {
                        C9036xd1 c9036xd1F = c5646kz0.c.f(ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, ((Number) it2.next()).longValue()));
                        if (c9036xd1F != null && (i2 = i2 + 1) == i) {
                            return new C7517ry0(c9036xd1F);
                        }
                    }
                    if (i2 > 0) {
                        return new C7250qy0(c1404Nm2B.b + " ki sirf " + i2 + " photo mili hain — number " + i + " wali nahi hai.", "not_found");
                    }
                    try {
                        C5582kj0 c5582kj0 = C5582kj0.a;
                        nu1 = Integer.valueOf(C5582kj0.d(c5646kz0.a));
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    boolean z = nu1 instanceof NU1;
                    Object obj7 = nu1;
                    if (z) {
                        obj7 = 0;
                    }
                    int iIntValue = ((Number) obj7).intValue();
                    c7250qy0 = iIntValue > 0 ? new C7250qy0(AbstractC0707Gu0.l(iIntValue, c1404Nm2B.b, " ki photo abhi tak nahi mili — gallery ki ", " photos chehre ke liye check hona baaki hain. Pehle photos_of_person chalao (usse scan shuru hota hai aur wo khud batata hai kab poora hua), phir edit_photo dobara chalao. Abhi edit NAHI hua."), "needs_input") : new C7250qy0(AbstractC6079mb1.e("Gallery ki nayi 1500 photos me ", c1404Nm2B.b, " ki koi photo nahi mili. Photo ka naam ya path do to wahi edit kar dungi."), "not_found");
                }
            } else {
                if (!AbstractC2894ag3.b(abstractC4644hD1, C3573dD1.e)) {
                    throw new C6288nN();
                }
                C9304yd1 c9304yd1 = c5646kz0.c;
                if (i == 1 && (c6178my0A = C6446ny0.a.a()) != null) {
                    C6178my0 c6178my2 = System.currentTimeMillis() - c6178my0A.d < 900000 ? c6178my0A : null;
                    if (c6178my2 != null && (c9036xd1E = c9304yd1.e(c6178my2.a)) != null) {
                        return new C7517ry0(c9036xd1E);
                    }
                }
                List listB2 = c9304yd1.b("", EnumC8768wd1.O, i);
                C9036xd1 c9036xd2 = (C9036xd1) AbstractC6552oM.L(i - 1, listB2);
                if (c9036xd2 != null) {
                    return new C7517ry0(c9036xd2);
                }
                c7250qy0 = new C7250qy0(listB2.isEmpty() ? "Gallery me koi photo nahi mili." : AbstractC1329Mu.g("Gallery me itni photos nahi hain — number ", i, " wali nahi mili."), "not_found");
            }
        }
        return c7250qy0;
    }
}
