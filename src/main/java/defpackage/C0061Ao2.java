package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: Ao2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0061Ao2 extends MenuInflater {
    public static final Class[] e;
    public static final Class[] f;
    public final Object[] a;
    public final Object[] b;
    public final Context c;
    public Object d;

    static {
        Class[] clsArr = {Context.class};
        e = clsArr;
        f = clsArr;
    }

    public C0061Ao2(Context context) {
        super(context);
        this.c = context;
        Object[] objArr = {context};
        this.a = objArr;
        this.b = objArr;
    }

    public static Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [Ao2] */
    /* JADX WARN: Type inference failed for: r3v15, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v57 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v8 */
    public final void b(XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        ?? r4;
        int i;
        ?? r6;
        ColorStateList colorStateList;
        int resourceId;
        C9623zo2 c9623zo2 = new C9623zo2(this, menu);
        int eventType = xmlResourceParser.getEventType();
        do {
            r4 = 1;
            i = 2;
            if (eventType == 2) {
                String name = xmlResourceParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlResourceParser.next();
                break;
            }
            eventType = xmlResourceParser.next();
        } while (eventType != 1);
        boolean z = false;
        boolean z2 = false;
        String str = null;
        while (!z) {
            if (eventType == r4) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType == i) {
                if (!z2) {
                    String name2 = xmlResourceParser.getName();
                    boolean zEquals = name2.equals("group");
                    C0061Ao2 c0061Ao2 = c9623zo2.D;
                    if (zEquals) {
                        ?? ObtainStyledAttributes = c0061Ao2.c.obtainStyledAttributes(attributeSet, JN1.l);
                        c9623zo2.b = ObtainStyledAttributes.getResourceId(r4, 0);
                        c9623zo2.c = ObtainStyledAttributes.getInt(3, 0);
                        c9623zo2.d = ObtainStyledAttributes.getInt(4, 0);
                        c9623zo2.e = ObtainStyledAttributes.getInt(5, 0);
                        c9623zo2.f = ObtainStyledAttributes.getBoolean(2, r4);
                        c9623zo2.g = ObtainStyledAttributes.getBoolean(0, r4);
                        ObtainStyledAttributes.recycle();
                    } else if (name2.equals("item")) {
                        Context context = c0061Ao2.c;
                        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, JN1.m);
                        c9623zo2.i = typedArrayObtainStyledAttributes.getResourceId(2, 0);
                        c9623zo2.j = (typedArrayObtainStyledAttributes.getInt(5, c9623zo2.c) & (-65536)) | (typedArrayObtainStyledAttributes.getInt(6, c9623zo2.d) & 65535);
                        c9623zo2.k = typedArrayObtainStyledAttributes.getText(7);
                        c9623zo2.l = typedArrayObtainStyledAttributes.getText(8);
                        c9623zo2.m = typedArrayObtainStyledAttributes.getResourceId(0, 0);
                        String string = typedArrayObtainStyledAttributes.getString(9);
                        c9623zo2.n = string == null ? (char) 0 : string.charAt(0);
                        c9623zo2.o = typedArrayObtainStyledAttributes.getInt(16, 4096);
                        String string2 = typedArrayObtainStyledAttributes.getString(10);
                        c9623zo2.p = string2 == null ? (char) 0 : string2.charAt(0);
                        c9623zo2.q = typedArrayObtainStyledAttributes.getInt(20, 4096);
                        if (typedArrayObtainStyledAttributes.hasValue(11)) {
                            c9623zo2.r = typedArrayObtainStyledAttributes.getBoolean(11, false) ? 1 : 0;
                        } else {
                            c9623zo2.r = c9623zo2.e;
                        }
                        c9623zo2.s = typedArrayObtainStyledAttributes.getBoolean(3, false);
                        c9623zo2.t = typedArrayObtainStyledAttributes.getBoolean(4, c9623zo2.f);
                        c9623zo2.u = typedArrayObtainStyledAttributes.getBoolean(1, c9623zo2.g);
                        c9623zo2.v = typedArrayObtainStyledAttributes.getInt(21, -1);
                        c9623zo2.y = typedArrayObtainStyledAttributes.getString(12);
                        c9623zo2.w = typedArrayObtainStyledAttributes.getResourceId(13, 0);
                        c9623zo2.x = typedArrayObtainStyledAttributes.getString(15);
                        String string3 = typedArrayObtainStyledAttributes.getString(14);
                        if (string3 != null && c9623zo2.w == 0 && c9623zo2.x == null) {
                            AbstractC9355yo2.m(c9623zo2.a(string3, f, c0061Ao2.b));
                        }
                        c9623zo2.z = typedArrayObtainStyledAttributes.getText(17);
                        c9623zo2.A = typedArrayObtainStyledAttributes.getText(22);
                        if (typedArrayObtainStyledAttributes.hasValue(19)) {
                            c9623zo2.C = AbstractC4596h30.b(typedArrayObtainStyledAttributes.getInt(19, -1), c9623zo2.C);
                        } else {
                            c9623zo2.C = null;
                        }
                        if (typedArrayObtainStyledAttributes.hasValue(18)) {
                            if (!typedArrayObtainStyledAttributes.hasValue(18) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(18, 0)) == 0 || (colorStateList = Va3.b(context, resourceId)) == null) {
                                colorStateList = typedArrayObtainStyledAttributes.getColorStateList(18);
                            }
                            c9623zo2.B = colorStateList;
                        } else {
                            c9623zo2.B = null;
                        }
                        typedArrayObtainStyledAttributes.recycle();
                        c9623zo2.h = false;
                        r6 = 1;
                    } else if (name2.equals("menu")) {
                        r6 = 1;
                        c9623zo2.h = true;
                        SubMenu subMenuAddSubMenu = c9623zo2.a.addSubMenu(c9623zo2.b, c9623zo2.i, c9623zo2.j, c9623zo2.k);
                        c9623zo2.b(subMenuAddSubMenu.getItem());
                        b(xmlResourceParser, attributeSet, subMenuAddSubMenu);
                    } else {
                        r6 = 1;
                        str = name2;
                        z2 = true;
                    }
                }
                r6 = r4;
                z = z;
            } else if (eventType != 3) {
                r6 = r4;
                z = z;
            } else {
                String name3 = xmlResourceParser.getName();
                if (z2 && name3.equals(str)) {
                    r6 = r4;
                    z2 = false;
                    str = null;
                } else {
                    if (name3.equals("group")) {
                        c9623zo2.b = 0;
                        c9623zo2.c = 0;
                        c9623zo2.d = 0;
                        c9623zo2.e = 0;
                        c9623zo2.f = r4;
                        c9623zo2.g = r4;
                    } else if (name3.equals("item")) {
                        if (!c9623zo2.h) {
                            c9623zo2.h = r4;
                            c9623zo2.b(c9623zo2.a.add(c9623zo2.b, c9623zo2.i, c9623zo2.j, c9623zo2.k));
                        }
                    } else if (name3.equals("menu")) {
                        ?? r7 = r4;
                        z = r7 == true ? 1 : 0;
                        r6 = r7;
                    }
                    r6 = r4;
                    z = z;
                }
            }
            eventType = xmlResourceParser.next();
            r4 = r6;
            i = 2;
            z = z;
            z2 = z2;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i, Menu menu) {
        if (!(menu instanceof MenuC3957ef1)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                try {
                    layout = this.c.getResources().getLayout(i);
                    b(layout, Xml.asAttributeSet(layout), menu);
                    layout.close();
                } catch (XmlPullParserException e2) {
                    throw new InflateException("Error inflating menu XML", e2);
                }
            } catch (IOException e3) {
                throw new InflateException("Error inflating menu XML", e3);
            }
        } catch (Throwable th) {
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
