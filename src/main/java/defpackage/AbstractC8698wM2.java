package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: wM2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8698wM2 {
    public static final ArrayList a;

    static {
        List<C5911ly1> listI = AbstractC6820pM.i(new C5911ly1("unsupported_image", AbstractC6820pM.i("image", "unsupported")), new C5911ly1("image_not_supported", AbstractC6820pM.i("image", "not", "supported")), new C5911ly1("image_omitted", AbstractC6820pM.i("image", "omitted")));
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listI, 10));
        for (C5911ly1 c5911ly1 : listI) {
            arrayList.add(new C5911ly1((String) c5911ly1.O, AbstractC6552oM.j0((List) c5911ly1.P)));
        }
        a = arrayList;
    }

    public static String a(String str) {
        Object next;
        int iK = AbstractC5868ln2.K(str, '[', 0, false, 6);
        while (true) {
            String str2 = null;
            if (iK < 0) {
                return null;
            }
            int iMin = Math.min(str.length(), iK + 42);
            int i = iK + 1;
            int i2 = i;
            while (true) {
                if (i2 >= iMin) {
                    i2 = -1;
                    break;
                }
                if (str.charAt(i2) == ']') {
                    break;
                }
                i2++;
            }
            if (i2 > iK) {
                ArrayList arrayList = new ArrayList(4);
                StringBuilder sb = new StringBuilder();
                if (i <= i2) {
                    int i3 = i;
                    while (true) {
                        char cCharAt = i3 < i2 ? str.charAt(i3) : ' ';
                        if (!Character.isLetter(cCharAt)) {
                            if (sb.length() > 0) {
                                String string = sb.toString();
                                if (string.equals("images")) {
                                    string = "image";
                                }
                                arrayList.add(string);
                                sb.setLength(0);
                                if (arrayList.size() <= 3) {
                                    break;
                                }
                                break;
                            }
                        } else {
                            sb.append(Character.toLowerCase(cCharAt));
                        }
                        if (i3 == i2) {
                            break;
                        }
                        i3++;
                    }
                }
                if (arrayList.size() >= 2 && arrayList.size() <= 3) {
                    List listJ0 = AbstractC6552oM.j0(arrayList);
                    Iterator it = a.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!AbstractC2894ag3.b(((C5911ly1) next).P, listJ0));
                    C5911ly1 c5911ly1 = (C5911ly1) next;
                    if (c5911ly1 != null) {
                        str2 = (String) c5911ly1.O;
                    }
                }
                if (str2 != null) {
                    return str2;
                }
            }
            iK = AbstractC5868ln2.K(str, '[', i, false, 4);
        }
    }
}
