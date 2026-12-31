package pl.iterators.baklava

import hearth.{CrossMacro, CrossMacroBundle}

// whitebox like magnolia: blackbox implicit macros fail when expanded inside another derivation's implicit search
trait SchemaDerivationCompat { this: SchemaDerivation =>
  @CrossMacro
  def derived[T]: Schema[T] = CrossMacroBundle[internal.SchemaMacrosImpl].whitebox(_.derived[T](this))

  @CrossMacro
  implicit def gen[T]: Schema[T] = CrossMacroBundle[internal.SchemaMacrosImpl].whitebox(_.autoDerived[T](this))
}
