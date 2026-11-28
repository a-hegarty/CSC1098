// Generated from cal.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link calParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface calVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link calParser#prog}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProg(calParser.ProgContext ctx);
	/**
	 * Visit a parse tree produced by {@link calParser#dec_list}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDec_list(calParser.Dec_listContext ctx);
	/**
	 * Visit a parse tree produced by {@link calParser#dec}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDec(calParser.DecContext ctx);
	/**
	 * Visit a parse tree produced by {@link calParser#var_dec}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVar_dec(calParser.Var_decContext ctx);
	/**
	 * Visit a parse tree produced by {@link calParser#const_dec}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConst_dec(calParser.Const_decContext ctx);
	/**
	 * Visit a parse tree produced by {@link calParser#func_list}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunc_list(calParser.Func_listContext ctx);
	/**
	 * Visit a parse tree produced by {@link calParser#func}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunc(calParser.FuncContext ctx);
	/**
	 * Visit a parse tree produced by {@link calParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType(calParser.TypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link calParser#param_list}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParam_list(calParser.Param_listContext ctx);
	/**
	 * Visit a parse tree produced by {@link calParser#nemp_param_list}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNemp_param_list(calParser.Nemp_param_listContext ctx);
	/**
	 * Visit a parse tree produced by {@link calParser#main}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMain(calParser.MainContext ctx);
	/**
	 * Visit a parse tree produced by {@link calParser#statement_block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement_block(calParser.Statement_blockContext ctx);
	/**
	 * Visit a parse tree produced by {@link calParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(calParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link calParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpr(calParser.ExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link calParser#bin_arith_op}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBin_arith_op(calParser.Bin_arith_opContext ctx);
	/**
	 * Visit a parse tree produced by {@link calParser#frag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFrag(calParser.FragContext ctx);
	/**
	 * Visit a parse tree produced by {@link calParser#condition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCondition(calParser.ConditionContext ctx);
	/**
	 * Visit a parse tree produced by {@link calParser#comp_op}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComp_op(calParser.Comp_opContext ctx);
	/**
	 * Visit a parse tree produced by {@link calParser#arg_list}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArg_list(calParser.Arg_listContext ctx);
	/**
	 * Visit a parse tree produced by {@link calParser#nemp_arg_list}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNemp_arg_list(calParser.Nemp_arg_listContext ctx);
}