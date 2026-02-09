package techmahindra.access;

import techmahindra.access.pack1.sub.*;


/**
 * Java does not auto-import subpackages because that would create:
 *
 * Namespace ambiguity
      Same class name in different subpackages
 * Slower compilation
     Compiler would scan huge trees

 * Unreadable code
     Impossible to tell where types come from

 * Java favors explicitness over convenience.

 */
public class TestImports {



    DeclareSpecifiers test = new DeclareSpecifiers();


}
