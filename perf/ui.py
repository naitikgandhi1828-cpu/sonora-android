# Prints "x y" of the centre of the first UI node whose text/content-desc matches one of argv (case-insensitive).
import re, sys, xml.etree.ElementTree as ET
want = [w.lower() for w in sys.argv[2:]]
root = ET.parse(sys.argv[1]).getroot()
for w in want:
    for n in root.iter('node'):
        t = (n.get('text') or '').strip().lower(); d = (n.get('content-desc') or '').strip().lower()
        if t == w or d == w:
            x1, y1, x2, y2 = map(int, re.findall(r'\d+', n.get('bounds')))
            print((x1 + x2) // 2, (y1 + y2) // 2); sys.exit(0)
sys.exit(1)
