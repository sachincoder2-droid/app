package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.provider.ContactsContract;
import android.provider.MediaStore;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: kg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5566kg extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C6102mg T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5566kg(C6102mg c6102mg, InterfaceC4174fU interfaceC4174fU, String str) {
        super(2, interfaceC4174fU);
        this.T = c6102mg;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5566kg) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5566kg(this.T, interfaceC4174fU, this.U);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0214  */
    /* JADX WARN: Code duplicated, block: B:176:0x046f  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e0  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object objB;
        LinkedHashMap linkedHashMap;
        AbstractC1901Sh c1797Rh;
        EnumC3703di enumC3703di;
        EnumC3703di enumC3703di2;
        Set set;
        List listI;
        C0854If c0854If;
        List<ResolveInfo> listQueryIntentActivities;
        C0854If c0854If2;
        Set set2;
        Iterable iterableA;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C6102mg c6102mg = this.T;
            this.S = 1;
            objB = c6102mg.b(this);
            if (objB == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            objB = obj;
        }
        List list = (List) objB;
        C6102mg c6102mg2 = this.T;
        synchronized (c6102mg2.c) {
            LinkedHashMap linkedHashMap2 = c6102mg2.f;
            linkedHashMap = new LinkedHashMap(PU0.f(linkedHashMap2.size()));
            for (Object obj2 : linkedHashMap2.entrySet()) {
                linkedHashMap.put(((Map.Entry) obj2).getKey(), ((C2621Zf) ((Map.Entry) obj2).getValue()).b);
            }
        }
        Map map = AbstractC2213Vh.a;
        String str = this.U;
        if (AbstractC8011tn2.o(str) || list.isEmpty()) {
            c1797Rh = new C1797Rh(Q50.O);
        } else {
            c1797Rh = AbstractC2213Vh.c(str, list, linkedHashMap);
            if (c1797Rh instanceof C1797Rh) {
                String strA = AbstractC2213Vh.a(str);
                List listD0 = AbstractC5868ln2.d0(strA, new char[]{' '}, 0, 6);
                ArrayList arrayList = new ArrayList();
                Iterator it = listD0.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    set2 = AbstractC2213Vh.d;
                    if (!zHasNext) {
                        break;
                    }
                    Object next = it.next();
                    if (!set2.contains((String) next)) {
                        arrayList.add(next);
                    }
                }
                String strQ = AbstractC6552oM.Q(arrayList, " ", null, null, null, 62);
                AbstractC1901Sh abstractC1901ShC = (AbstractC8011tn2.o(strQ) || strQ.equals(strA)) ? c1797Rh : AbstractC2213Vh.c(strQ, list, linkedHashMap);
                if (abstractC1901ShC instanceof C1797Rh) {
                    String strD = AbstractC2213Vh.d(str);
                    if (strD != null) {
                        List listD1 = AbstractC5868ln2.d0(strD, new char[]{' '}, 0, 6);
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj3 : listD1) {
                            String str2 = (String) obj3;
                            if (!set2.contains(str2) && !AbstractC2213Vh.f.contains(str2)) {
                                arrayList2.add(obj3);
                            }
                        }
                        String strQ2 = AbstractC6552oM.Q(arrayList2, " ", null, null, null, 62);
                        FU0 fu0 = AbstractC2213Vh.b;
                        EnumC3703di enumC3703di3 = (EnumC3703di) fu0.get(strD);
                        if (enumC3703di3 == null) {
                            enumC3703di3 = (EnumC3703di) fu0.get(strQ2);
                        }
                        String str3 = enumC3703di3 != null ? (String) AbstractC2213Vh.g.get(enumC3703di3) : null;
                        if (str3 != null) {
                            iterableA = Collections.singletonList(str3);
                        } else {
                            String[] strArr = new String[4];
                            Map map2 = AbstractC2213Vh.c;
                            strArr[0] = map2.get(strD);
                            strArr[1] = map2.get(strQ2);
                            strArr[2] = strD;
                            if (!(!AbstractC8011tn2.o(strQ2))) {
                                strQ2 = null;
                            }
                            strArr[3] = strQ2;
                            iterableA = AbstractC0450Ei.A(strArr);
                        }
                        Iterator it2 = AbstractC6552oM.C(iterableA).iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                AbstractC1901Sh abstractC1901ShC2 = AbstractC2213Vh.c((String) it2.next(), list, linkedHashMap);
                                if (!(abstractC1901ShC2 instanceof C1797Rh)) {
                                    c1797Rh = abstractC1901ShC2;
                                }
                            } else if (((C1797Rh) abstractC1901ShC).a.size() > ((C1797Rh) c1797Rh).a.size()) {
                                c1797Rh = abstractC1901ShC;
                            }
                        }
                    } else if (((C1797Rh) abstractC1901ShC).a.size() > ((C1797Rh) c1797Rh).a.size()) {
                        c1797Rh = abstractC1901ShC;
                    }
                } else {
                    c1797Rh = abstractC1901ShC;
                }
            }
        }
        if ((c1797Rh instanceof C1589Ph) && ((C1589Ph) c1797Rh).b == EnumC1693Qh.O) {
            C6102mg c6102mg3 = this.T;
            String str4 = this.U;
            c6102mg3.getClass();
            String strA2 = AbstractC2213Vh.a(str4);
            synchronized (c6102mg3.c) {
                C2621Zf c2621Zf = (C2621Zf) c6102mg3.f.get(strA2);
                if (c2621Zf == null) {
                    enumC3703di = null;
                } else {
                    c6102mg3.f.put(strA2, new C2621Zf(c2621Zf.e + 1, c2621Zf.d, c2621Zf.a, c2621Zf.b, c2621Zf.c));
                    enumC3703di = null;
                    AbstractC5030if3.f(c6102mg3.d, null, 0, new C2890ag(c6102mg3, null), 3);
                }
            }
        } else {
            enumC3703di = null;
        }
        if (c1797Rh instanceof C1797Rh) {
            Map map3 = AbstractC2213Vh.a;
            String str5 = this.U;
            String strA3 = AbstractC2213Vh.a(str5);
            if (strA3.length() == 0) {
                enumC3703di2 = enumC3703di;
            } else {
                FU0 fu1 = AbstractC2213Vh.b;
                enumC3703di2 = (EnumC3703di) fu1.get(strA3);
                if (enumC3703di2 == null) {
                    List listD2 = AbstractC5868ln2.d0(strA3, new char[]{' '}, 0, 6);
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it3 = listD2.iterator();
                    while (true) {
                        boolean zHasNext2 = it3.hasNext();
                        set = AbstractC2213Vh.d;
                        if (!zHasNext2) {
                            break;
                        }
                        Object next2 = it3.next();
                        if (!set.contains((String) next2)) {
                            arrayList3.add(next2);
                        }
                    }
                    String strQ3 = AbstractC6552oM.Q(arrayList3, " ", null, null, null, 62);
                    if (strQ3.equals(strA3) || (enumC3703di2 = (EnumC3703di) fu1.get(strQ3)) == null) {
                        String strD2 = AbstractC2213Vh.d(str5);
                        if (strD2 == null) {
                            enumC3703di2 = enumC3703di;
                        } else {
                            enumC3703di2 = (EnumC3703di) fu1.get(strD2);
                            if (enumC3703di2 == null) {
                                List listD3 = AbstractC5868ln2.d0(strD2, new char[]{' '}, 0, 6);
                                ArrayList arrayList4 = new ArrayList();
                                for (Object obj4 : listD3) {
                                    String str6 = (String) obj4;
                                    if (!set.contains(str6) && !AbstractC2213Vh.f.contains(str6)) {
                                        arrayList4.add(obj4);
                                    }
                                }
                                enumC3703di2 = (EnumC3703di) fu1.get(AbstractC6552oM.Q(arrayList4, " ", null, null, null, 62));
                            }
                        }
                    }
                }
            }
            if (enumC3703di2 != null) {
                Context context = this.T.a;
                PackageManager packageManager = context.getPackageManager();
                int iF = PU0.f(AbstractC7088qM.r(list, 10));
                if (iF < 16) {
                    iF = 16;
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(iF);
                for (Object obj5 : list) {
                    linkedHashMap3.put(((C0854If) obj5).a, obj5);
                }
                switch (enumC3703di2.ordinal()) {
                    case 0:
                        listI = AbstractC6820pM.i(new Intent("android.intent.action.VIEW").setType("image/*"), new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI));
                        break;
                    case 1:
                        listI = AbstractC6820pM.i(new Intent("android.media.action.STILL_IMAGE_CAMERA"), new Intent("android.media.action.IMAGE_CAPTURE"));
                        break;
                    case 2:
                        listI = Collections.singletonList(new Intent("android.settings.SETTINGS"));
                        break;
                    case 3:
                        listI = AbstractC6820pM.i(new Intent("android.intent.action.DIAL"), new Intent("android.intent.action.VIEW", Uri.parse("tel:")));
                        break;
                    case 4:
                        Uri uri = ContactsContract.Contacts.CONTENT_URI;
                        listI = AbstractC6820pM.i(new Intent("android.intent.action.VIEW", uri), new Intent("android.intent.action.PICK", uri));
                        break;
                    case 5:
                        listI = AbstractC6820pM.i(new Intent("android.intent.action.VIEW", Uri.parse("sms:")), new Intent("android.intent.action.SENDTO", Uri.parse("smsto:")));
                        break;
                    case 6:
                        listI = Collections.singletonList(new Intent("android.intent.action.VIEW", Uri.parse("https://www.google.com")).addCategory("android.intent.category.BROWSABLE"));
                        break;
                    case 7:
                        listI = AbstractC6820pM.i(new Intent("android.intent.action.SHOW_ALARMS"), new Intent("android.intent.action.SET_ALARM"));
                        break;
                    case 8:
                        listI = Collections.singletonList(new Intent("android.intent.action.SENDTO", Uri.parse("mailto:")));
                        break;
                    case 9:
                        listI = Collections.singletonList(new Intent("android.intent.action.VIEW", Uri.parse("content://com.android.calendar/time")));
                        break;
                    default:
                        throw new C6288nN();
                }
                Iterator it4 = listI.iterator();
                while (it4.hasNext()) {
                    try {
                        listQueryIntentActivities = packageManager.queryIntentActivities((Intent) it4.next(), 0);
                    } catch (Exception e) {
                        File file = AbstractC3806e6.a;
                        AbstractC7896tN0.l("APPS role ", enumC3703di2.name(), " query failed: ", e.getMessage());
                        listQueryIntentActivities = Q50.O;
                    }
                    Iterator<ResolveInfo> it5 = listQueryIntentActivities.iterator();
                    while (it5.hasNext()) {
                        ActivityInfo activityInfo = it5.next().activityInfo;
                        String str7 = activityInfo != null ? activityInfo.packageName : enumC3703di;
                        if (str7 != 0 && !str7.equals(context.getPackageName()) && (c0854If2 = (C0854If) linkedHashMap3.get(str7)) != null) {
                            File file2 = AbstractC3806e6.a;
                            StringBuilder sbB = AbstractC2868ab2.b("APPS role ", enumC3703di2.name(), " -> ");
                            sbB.append(c0854If2.b);
                            sbB.append(" (");
                            sbB.append(str7);
                            sbB.append(")");
                            AbstractC3806e6.c(sbB.toString());
                            c0854If = c0854If2;
                            if (c0854If != 0) {
                                return new C1589Ph(c0854If, EnumC1693Qh.U);
                            }
                        }
                    }
                }
                c0854If = enumC3703di;
                if (c0854If != 0) {
                    return new C1589Ph(c0854If, EnumC1693Qh.U);
                }
            }
        }
        return c1797Rh;
    }
}
